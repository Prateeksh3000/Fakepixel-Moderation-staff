package com.prateek.chatmod.replay;

import com.prateek.chatmod.config.FakepixelConfig;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Resolves the ffmpeg executable (PATH, config override, common Windows install dirs).
 */
public final class FfmpegLocator {

    private static volatile String cachedExecutable;

    private FfmpegLocator() {}

    public static String resolve() {
        if (cachedExecutable != null) {
            return cachedExecutable;
        }
        synchronized (FfmpegLocator.class) {
            if (cachedExecutable != null) {
                return cachedExecutable;
            }
            cachedExecutable = findExecutable();
            return cachedExecutable;
        }
    }

    public static boolean isAvailable() {
        return resolve() != null;
    }

    public static void invalidateCache() {
        cachedExecutable = null;
    }

    private static String findExecutable() {
        if (FakepixelConfig.ffmpegPath != null && !FakepixelConfig.ffmpegPath.trim().isEmpty()) {
            String configured = FakepixelConfig.ffmpegPath.trim();
            if (verify(configured)) {
                return configured;
            }
        }

        if (verify("ffmpeg")) {
            return "ffmpeg";
        }

        String os = System.getProperty("os.name", "").toLowerCase();
        if (os.contains("win")) {
            String fromWhere = findViaWhereCommand();
            if (fromWhere != null) {
                return fromWhere;
            }
            for (String candidate : windowsCandidates()) {
                if (verify(candidate)) {
                    return candidate;
                }
            }
        }

        return null;
    }

    private static List<String> windowsCandidates() {
        List<String> paths = new ArrayList<String>();
        String localAppData = System.getenv("LOCALAPPDATA");
        String programFiles = System.getenv("ProgramFiles");
        String programFilesX86 = System.getenv("ProgramFiles(x86)");
        String userProfile = System.getenv("USERPROFILE");

        paths.add("D:\\Fm1.0\\tools\\ffmpeg\\ffmpeg.exe");
        paths.add("C:\\ffmpeg\\bin\\ffmpeg.exe");
        addFromToolsFfmpegDir(paths, new File("D:\\Fm1.0\\tools\\ffmpeg"));
        paths.add("C:\\Program Files\\ffmpeg\\bin\\ffmpeg.exe");
        if (programFiles != null) {
            paths.add(programFiles + "\\ffmpeg\\bin\\ffmpeg.exe");
        }
        if (programFilesX86 != null) {
            paths.add(programFilesX86 + "\\ffmpeg\\bin\\ffmpeg.exe");
        }
        if (localAppData != null) {
            paths.add(localAppData + "\\Microsoft\\WinGet\\Links\\ffmpeg.exe");
            File wingetPackages = new File(localAppData, "Microsoft\\WinGet\\Packages");
            addWingetFfmpeg(paths, wingetPackages);
        }
        if (userProfile != null) {
            paths.add(userProfile + "\\scoop\\shims\\ffmpeg.exe");
            paths.add(userProfile + "\\scoop\\apps\\ffmpeg\\current\\bin\\ffmpeg.exe");
        }
        paths.add("C:\\ProgramData\\chocolatey\\bin\\ffmpeg.exe");

        return paths;
    }

    private static void addFromToolsFfmpegDir(List<String> paths, File toolsDir) {
        if (toolsDir == null || !toolsDir.isDirectory()) {
            return;
        }
        File[] children = toolsDir.listFiles();
        if (children == null) {
            return;
        }
        for (File child : children) {
            if (child.isDirectory() && child.getName().toLowerCase().contains("ffmpeg")) {
                File bin = new File(child, "bin\\ffmpeg.exe");
                if (bin.isFile()) {
                    paths.add(bin.getAbsolutePath());
                }
            }
        }
    }

    private static void addWingetFfmpeg(List<String> paths, File wingetPackages) {
        if (wingetPackages == null || !wingetPackages.isDirectory()) {
            return;
        }
        File[] children = wingetPackages.listFiles();
        if (children == null) {
            return;
        }
        for (File pkg : children) {
            if (pkg.getName().toLowerCase().contains("ffmpeg")) {
                File bin = new File(pkg, "bin\\ffmpeg.exe");
                if (bin.isFile()) {
                    paths.add(bin.getAbsolutePath());
                }
                File nested = new File(pkg, "ffmpeg.exe");
                if (nested.isFile()) {
                    paths.add(nested.getAbsolutePath());
                }
            }
        }
    }

    private static String findViaWhereCommand() {
        Process process = null;
        try {
            process = new ProcessBuilder("where", "ffmpeg")
                    .redirectErrorStream(true)
                    .start();
            if (!process.waitFor(3, TimeUnit.SECONDS)) {
                return null;
            }
            if (process.exitValue() != 0) {
                return null;
            }
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && verify(line)) {
                    return line;
                }
            }
        } catch (Exception ignored) {
        } finally {
            if (process != null) {
                process.destroy();
            }
        }
        return null;
    }

    private static boolean verify(String executable) {
        if (executable == null || executable.trim().isEmpty()) {
            return false;
        }
        File file = new File(executable);
        if (file.isFile() && !file.canExecute()) {
            // .exe on Windows may still run
            if (!executable.toLowerCase().endsWith(".exe")) {
                return false;
            }
        }
        Process process = null;
        try {
            process = new ProcessBuilder(executable, "-version")
                    .redirectErrorStream(true)
                    .start();
            if (!process.waitFor(5, TimeUnit.SECONDS)) {
                return false;
            }
            return process.exitValue() == 0;
        } catch (Exception e) {
            return false;
        } finally {
            if (process != null) {
                process.destroy();
            }
        }
    }
}
