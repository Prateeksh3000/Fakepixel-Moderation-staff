package com.prateek.chatmod.replay;

import net.minecraft.client.Minecraft;
import net.minecraft.client.shader.Framebuffer;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

import java.io.BufferedReader;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Client-side screen recorder for moderation.
 * Captures the game framebuffer and encodes to .mp4 via FFmpeg.
 */
public class ReplayManager {

    private static final ReplayManager INSTANCE = new ReplayManager();
    private int recordFps;
    private long frameIntervalNs;

    public static ReplayManager getInstance() {
        return INSTANCE;
    }

    private volatile boolean recording = false;
    private volatile boolean cancelling = false;

    private Process ffmpegProcess;
    private OutputStream ffmpegStdin;
    private Thread writerThread;
    private Thread ffmpegLogThread;
    private volatile String ffmpegRecentLog = "";

    private String currentFilename;
    private File currentFile;

    private int captureWidth;
    private int captureHeight;
    private int recordWidth;
    private int recordHeight;
    private long lastCaptureTimeNs;

    private ByteBuffer readBuffer;
    private byte[] bufferA;
    private byte[] bufferB;
    private volatile byte[] pendingFrame;
    private volatile byte[] writingFrame;
    private final Object frameLock = new Object();

    private int frameCount;

    private ReplayManager() {}

    public boolean isRecording() {
        return recording;
    }

    public static int getRecordFps() {
        return com.prateek.chatmod.config.FakepixelConfig.replayRecordFps;
    }

    /** Toggle between 30 and 60 FPS. */
    public static int toggleRecordFps() {
        int next = com.prateek.chatmod.config.FakepixelConfig.replayRecordFps == 60 ? 30 : 60;
        setRecordFps(next);
        return next;
    }

    public static void setRecordFps(int fps) {
        com.prateek.chatmod.config.FakepixelConfig.replayRecordFps =
                com.prateek.chatmod.config.FakepixelConfig.clampReplayFps(fps);
        com.prateek.chatmod.config.FakepixelConfig.saveConfig();
    }

    public void startRecording() {
        if (recording) {
            sendMessage("&cAlready recording!");
            return;
        }

        if (!FfmpegLocator.isAvailable()) {
            sendMessage("&cFFmpeg not found. Install it, then restart Minecraft.");
            sendMessage("&7Download: &fhttps://www.gyan.dev/ffmpeg/builds/ &7(essentials zip)");
            sendMessage("&7Or set in &fconfig/chatmod.cfg&7: &fffmpegPath=C:\\path\\to\\ffmpeg.exe");
            return;
        }

        Minecraft mc = Minecraft.getMinecraft();
        if (mc.theWorld == null) {
            sendMessage("&cYou must be in a world to record.");
            return;
        }

        Framebuffer fb = mc.getFramebuffer();
        captureWidth = toEven(fb.framebufferWidth);
        captureHeight = toEven(fb.framebufferHeight);
        float scale = com.prateek.chatmod.config.FakepixelConfig.clampReplayScale(
                com.prateek.chatmod.config.FakepixelConfig.replayScale);
        recordWidth = toEven(Math.max(2, (int) (captureWidth * scale)));
        recordHeight = toEven(Math.max(2, (int) (captureHeight * scale)));
        if (captureWidth < 2 || captureHeight < 2) {
            sendMessage("&cFramebuffer too small to record.");
            return;
        }

        String dateStr = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        currentFilename = "replay_" + dateStr + ".mp4";

        File replaysDir = new File(new File(mc.mcDataDir, "config"), "chatmod_replays");
        if (!replaysDir.exists()) {
            replaysDir.mkdirs();
        }
        currentFile = new File(replaysDir, currentFilename);

        int frameBytes = recordWidth * recordHeight * 3;
        readBuffer = BufferUtils.createByteBuffer(captureWidth * captureHeight * 4);
        bufferA = new byte[frameBytes];
        bufferB = new byte[frameBytes];
        pendingFrame = null;
        frameCount = 0;
        lastCaptureTimeNs = 0;
        cancelling = false;

        recordFps = com.prateek.chatmod.config.FakepixelConfig.replayRecordFps;
        frameIntervalNs = 1_000_000_000L / recordFps;

        try {
            ffmpegProcess = startFfmpegProcess(currentFile, recordWidth, recordHeight, recordFps);
            ffmpegStdin = ffmpegProcess.getOutputStream();
            startFfmpegLogDrainer(ffmpegProcess);
        } catch (IOException e) {
            sendMessage("&cFailed to start FFmpeg: " + e.getMessage());
            cleanupFfmpeg();
            return;
        }

        final OutputStream stdin = ffmpegStdin;
        writerThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    while (recording || pendingFrame != null) {
                        byte[] frame = takePendingFrame();
                        if (frame == null) {
                            Thread.sleep(2);
                            continue;
                        }
                        writingFrame = frame;
                        stdin.write(frame);
                        writingFrame = null;
                        frameCount++;
                    }
                } catch (IOException e) {
                    if (!cancelling) {
                        sendMessage("&cFFmpeg write error: " + e.getMessage());
                        String log = ffmpegRecentLog;
                        if (log != null && !log.isEmpty()) {
                            String lastLine = log.trim();
                            int nl = lastLine.lastIndexOf('\n');
                            if (nl >= 0) {
                                lastLine = lastLine.substring(nl + 1);
                            }
                            if (lastLine.length() > 120) {
                                lastLine = lastLine.substring(0, 120) + "...";
                            }
                            sendMessage("&7" + lastLine);
                        }
                    }
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "ReplayFfmpegWriter");
        writerThread.setDaemon(true);
        writerThread.start();

        recording = true;
        sendMessage("&aRecording started! &7(" + recordWidth + "x" + recordHeight + " @ " + recordFps + "fps)");
        sendMessage("&eSaving to &f" + currentFilename);
    }

    public void stopRecording() {
        if (!recording) {
            sendMessage("&cNo recording active.");
            return;
        }

        recording = false;
        sendMessage("&eFinalizing video (" + frameCount + " frames)...");

        waitForWriterThread();

        try {
            if (ffmpegStdin != null) {
                ffmpegStdin.close();
            }
        } catch (IOException ignored) {}

        boolean success = waitForFfmpegExit(120);
        cleanupFfmpeg();

        if (success && currentFile != null && currentFile.exists() && currentFile.length() > 0) {
            sendMessage("&aRecording saved: &e" + currentFilename);
        } else if (!cancelling) {
            sendMessage("&cFailed to finalize video. Is FFmpeg installed correctly?");
        }
    }

    public void cancelRecording() {
        if (!recording) {
            sendMessage("&cNo recording active.");
            return;
        }

        cancelling = true;
        recording = false;
        pendingFrame = null;

        waitForWriterThread();

        if (ffmpegProcess != null) {
            ffmpegProcess.destroy();
        }
        cleanupFfmpeg();

        final File fileToDelete = currentFile;
        if (fileToDelete != null && fileToDelete.exists()) {
            fileToDelete.delete();
        }

        cancelling = false;
        sendMessage("&cRecording cancelled.");
    }

    @SubscribeEvent
    public void onRenderTick(TickEvent.RenderTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        if (!recording) {
            return;
        }

        Minecraft mc = Minecraft.getMinecraft();
        if (mc.theWorld == null || mc.thePlayer == null) {
            stopRecording();
            return;
        }

        long now = System.nanoTime();
        if (lastCaptureTimeNs != 0 && (now - lastCaptureTimeNs) < frameIntervalNs) {
            return;
        }
        lastCaptureTimeNs = now;

        captureFrame(mc);
    }

    private void captureFrame(Minecraft mc) {
        try {
            Framebuffer fb = mc.getFramebuffer();
            int width = fb.framebufferWidth;
            int height = fb.framebufferHeight;

            if (width < captureWidth || height < captureHeight) {
                return;
            }

            synchronized (frameLock) {
                if (pendingFrame != null || writingFrame != null) {
                    return;
                }
            }

            readBuffer.clear();
            GL11.glReadPixels(0, 0, captureWidth, captureHeight, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, readBuffer);

            byte[] target = pickCaptureBuffer();
            if (recordWidth == captureWidth && recordHeight == captureHeight) {
                fillRgb24(readBuffer, target, recordWidth, recordHeight);
            } else {
                fillRgb24Downsample(readBuffer, target, captureWidth, captureHeight, recordWidth, recordHeight);
            }

            synchronized (frameLock) {
                pendingFrame = target;
                frameLock.notifyAll();
            }
        } catch (Exception ignored) {
        }
    }

    private byte[] pickCaptureBuffer() {
        synchronized (frameLock) {
            if (bufferA != pendingFrame && bufferA != writingFrame) {
                return bufferA;
            }
            return bufferB;
        }
    }

    private static void fillRgb24(ByteBuffer rgba, byte[] rgb24, int width, int height) {
        for (int y = 0; y < height; y++) {
            int destY = height - 1 - y;
            for (int x = 0; x < width; x++) {
                int srcIdx = (x + width * y) * 4;
                int destIdx = (x + width * destY) * 3;
                rgb24[destIdx] = rgba.get(srcIdx);
                rgb24[destIdx + 1] = rgba.get(srcIdx + 1);
                rgb24[destIdx + 2] = rgba.get(srcIdx + 2);
            }
        }
    }

    private static void fillRgb24Downsample(ByteBuffer rgba, byte[] rgb24,
            int srcW, int srcH, int dstW, int dstH) {
        for (int y = 0; y < dstH; y++) {
            int destY = dstH - 1 - y;
            int srcY = y * srcH / dstH;
            for (int x = 0; x < dstW; x++) {
                int srcX = x * srcW / dstW;
                int srcIdx = (srcX + srcW * srcY) * 4;
                int destIdx = (x + dstW * destY) * 3;
                rgb24[destIdx] = rgba.get(srcIdx);
                rgb24[destIdx + 1] = rgba.get(srcIdx + 1);
                rgb24[destIdx + 2] = rgba.get(srcIdx + 2);
            }
        }
    }

    private byte[] takePendingFrame() {
        synchronized (frameLock) {
            byte[] frame = pendingFrame;
            pendingFrame = null;
            return frame;
        }
    }

    private void waitForWriterThread() {
        if (writerThread == null) {
            return;
        }
        try {
            writerThread.join(30_000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        writerThread = null;
    }

    private static int toEven(int value) {
        return value & ~1;
    }

    private void startFfmpegLogDrainer(final Process process) {
        ffmpegRecentLog = "";
        ffmpegLogThread = new Thread(new Runnable() {
            @Override
            public void run() {
                BufferedReader reader = null;
                try {
                    reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                    String line;
                    StringBuilder buf = new StringBuilder();
                    while ((line = reader.readLine()) != null) {
                        buf.append(line).append('\n');
                        if (buf.length() > 4000) {
                            buf.delete(0, buf.length() - 4000);
                        }
                        ffmpegRecentLog = buf.toString();
                    }
                } catch (IOException ignored) {
                } finally {
                    if (reader != null) {
                        try {
                            reader.close();
                        } catch (IOException ignored) {}
                    }
                }
            }
        }, "ReplayFfmpegLog");
        ffmpegLogThread.setDaemon(true);
        ffmpegLogThread.start();
    }

    private static Process startFfmpegProcess(File output, int width, int height, int fps) throws IOException {
        String ffmpeg = FfmpegLocator.resolve();
        if (ffmpeg == null) {
            throw new IOException("FFmpeg executable not found");
        }
        String size = width + "x" + height;
        ProcessBuilder builder = new ProcessBuilder(
                ffmpeg,
                "-y",
                "-f", "rawvideo",
                "-pix_fmt", "rgb24",
                "-s", size,
                "-r", String.valueOf(fps),
                "-i", "-",
                "-c:v", "libx264",
                "-preset", "ultrafast",
                "-pix_fmt", "yuv420p",
                output.getAbsolutePath()
        );
        builder.redirectErrorStream(true);
        return builder.start();
    }

    private boolean waitForFfmpegExit(int timeoutSeconds) {
        if (ffmpegProcess == null) {
            return false;
        }
        try {
            return ffmpegProcess.waitFor(timeoutSeconds, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    private void cleanupFfmpeg() {
        ffmpegStdin = null;
        ffmpegProcess = null;
        ffmpegLogThread = null;
        readBuffer = null;
        bufferA = null;
        bufferB = null;
        pendingFrame = null;
    }

    public static List<String> listReplays() {
        List<String> list = new ArrayList<String>();
        File replaysDir = new File(new File(Minecraft.getMinecraft().mcDataDir, "config"), "chatmod_replays");
        if (replaysDir.exists() && replaysDir.isDirectory()) {
            File[] files = replaysDir.listFiles(new FilenameFilter() {
                @Override
                public boolean accept(File dir, String name) {
                    return name.toLowerCase().endsWith(".mp4");
                }
            });
            if (files != null) {
                for (File f : files) {
                    list.add(f.getName());
                }
            }
        }
        return list;
    }

    public static void openReplay(String filename) {
        File replaysDir = new File(new File(Minecraft.getMinecraft().mcDataDir, "config"), "chatmod_replays");
        File file = new File(replaysDir, filename);

        if (!file.exists()) {
            sendMessage("&cFile not found: &7" + filename);
            return;
        }

        try {
            if (java.awt.Desktop.isDesktopSupported()) {
                java.awt.Desktop.getDesktop().open(file);
                sendMessage("&aOpening &e" + filename + "&a...");
            } else {
                sendMessage("&cDesktop integration not available on this system.");
            }
        } catch (Exception e) {
            sendMessage("&cFailed to open file: " + e.getMessage());
        }
    }

    private static void sendMessage(String message) {
        com.prateek.chatmod.util.ModUtils.sendMessageToPlayer("&b[Replay] " + message);
    }
}
