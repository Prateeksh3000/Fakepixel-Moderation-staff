# Fakepixel-Moderation / ChatMod — Feature Test Checklist

Manual QA checklist for **Minecraft Forge 1.8.9** (client-only mod).  
Use checkboxes as you go: `- [ ]` = not tested, `- [x]` = pass.

See also: [README.md](README.md) for feature overview.

---

## Test session info

| Field | Value |
|-------|--------|
| **Date** | |
| **Tester** | |
| **Build** | `gradlew build` → `build/libs/Fakepixel-Moderation-1.0.jar` |
| **Minecraft** | 1.8.9 Forge |
| **Server** | (singleplayer / multiplayer name) |
| **Overall result** | Pass / Fail |

---

## 1. Prerequisites and safe setup

Complete this section **before** running detection or punishment tests.

### Environment

- [ ] Forge **1.8.9** (11.15.1.2318) installed
- [ ] Mod JAR copied to `.minecraft/mods/` (or PolyMC instance `mods/`)
- [ ] Game launches without crash; mod appears in mod list as **Fakepixel-Moderation**
- [ ] Joined a **multiplayer** world with public chat (or use a second account on the same server)

### FFmpeg (screen recording only)

- [ ] FFmpeg available: terminal `ffmpeg -version` **or** bundled at `D:\Fm1.0\tools\ffmpeg\...\bin\ffmpeg.exe` **or** `ffmpegPath=` set in `config/chatmod.cfg`
- [ ] After install, **restart Minecraft** if PATH was changed

### Safe defaults (important)

- [ ] Notifications ON (recommended): `/fm notification true`
- [ ] HUDs ON for visibility:
  - `/fm punishmentshud true`
  - `/fm flaggedlisthud true`

### Config file locations

| File | Path (under instance `.minecraft/`) | Purpose |
|------|-------------------------------------|---------|
| `chatmod.cfg` | `config/chatmod.cfg` | Toggles, bad words, replay FPS/scale, FFmpeg path |
| `chatmod_buttons.json` | `config/chatmod_buttons.json` | Custom chat buttons (Mute/Ban/Copy) |
| `punishments.json` | `chatmod/punishments.json` | Mute/ban counters and goals |
| Replays | `config/chatmod_replays/*.mp4` | Screen recordings |

---

## 2. Chat pipeline

Processors run in order: Punishment tracking → Abuse → Flood → Timestamp → Compact → Custom buttons.

### 2.1 Timestamps

- [ ] Run `/chatmod timestamp` (or `/chatmod t`) — confirm enabled/disabled message
- [ ] With timestamps **ON**, receive any chat line → line starts with `[HH:mm:ss]` (or `[HH:mm:ss AM/PM]`)

### 2.2 Compact chat

- [ ] Run `/chatmod compact` — confirm toggle message
- [ ] With compact **ON**, have someone (or alt) send the **same message 3+ times**
- [ ] Chat shows **one line** with counter e.g. `(x3)` (color may change at higher counts)
- [ ] Hover over counter shows repeat count (if hover enabled in config)

### 2.3 Spam detection (compact-triggered)

- [ ] `/fm spamdetection true`
- [ ] `/fm spamdetectionthreshold 3` (triggers alert on 3rd duplicate)
- [ ] Repeat same chat message 3 times → **notification toast** (bottom-right) + suggested `/mute` command
- [ ] **No** `/mute` sent to server automatically

### 2.4 Flood detection

- [ ] `/fm chatfloodingdetection true`
- [ ] `/chatmod flood` — flood detection toggle (ModConfig) aligned
- [ ] Alt sends character flood: `aaaaaaa` (length > default threshold 15) → flood alert
- [ ] Alt sends word flood: `hi hi hi hi hi hi` → flood alert
- [ ] Optional: `/fm chatfloodingdetectionthreshold 5` for easier triggering

### 2.5 Abuse / bad word detection

- [ ] Add a safe test word: `/badwords add testword99 1h Minor Chat Infraction`
- [ ] Alt types `testword99` in public chat → abuse notification + suggested command like `/mute AltName 1h Minor Chat Infraction`
- [ ] Suggested reason is **Minor Chat Infraction** or **Major Chat Infraction** (not "Inappropriate Language")
- [ ] Remove test word: `/badwords remove testword99`

### 2.6 Context skip

- [ ] Alt says lone `fuck` in clearly non-targeted context → **alert only** (context words: fuck, ass, shit, dick, pussy)

### 2.7 Copy button

- [ ] `/fm copybutton true` and copy enabled in config
- [ ] **Player chat** shows `[Copy]` button → click copies message (silent; uses `/chatmodcopy`)
- [ ] **Server / system message** (no player prefix) also shows `[Copy]`
- [ ] Run `/chatmodcopy hello test` → text on clipboard

### 2.8 Mute / Ban buttons

- [ ] Player chat shows `[Mute]` and `[Ban]` (when buttons enabled)
- [ ] `[Mute]` suggests `/chatmodmute {player} 1h` in chat bar
- [ ] `[Ban]` suggests `/chatmodban {player} 30d` in chat bar
- [ ] **Staff-ranked** message (e.g. `[MOD] Name:`) — no false mute/ban on staff lines

### 2.9 Staff whitelist

- [ ] Message containing a rank from `staffRanks` in `chatmod.cfg` → skipped by abuse/flood/spam detection

---

## 3. ChatMod commands

- [ ] `/chatmod` — shows help and available features (timestamp, compact, flood)
- [ ] `/chatmodmute TestPlayer 1h Minor Chat Infraction` — chat feedback; screenshot taken; after ~1.5s sends `/mute` (server may reject on SP)
- [ ] `/chatmodban TestPlayer 7d Minor Chat Infraction` — same pattern with `/tempban`
- [ ] `/modbuttons` — opens Button Manager GUI
  - [ ] Add a custom button → appears on next player message
  - [ ] Restore defaults → Mute, Ban, Copy return
- [ ] `/modstats` — shows moderation statistics in chat
- [ ] `/modgoal set daily mutes 5` — goal saved
- [ ] `/modgoal reset daily mutes` — daily mute counter reset
- [ ] `/chatmodtesthud TestPlayer abuse` — flags player for violation HUD
- [ ] `/chatmodtesthud TestPlayer flood` — flood reason icon
- [ ] `/chatmodtesthud TestPlayer spam` — spam reason icon

---

## 4. Fakepixel-Moderation config (`/fm`)

Run `/fm help` once to confirm help text displays.

Toggle each (use `true` / `false`); confirm green confirmation in chat:

- [ ] `/fm compactchat true`
- [ ] `/fm spamdetection true`
- [ ] `/fm spamdetectionthreshold 3`
- [ ] `/fm notification true`
- [ ] `/fm punishmentshud true`
- [ ] `/fm flaggedlisthud true`
- [ ] `/fm playerinfohud true`
- [ ] `/fm chatfloodingdetection true`
- [ ] `/fm chatfloodingdetectionthreshold 15`
- [ ] `/fm slurdetection true` (abuse processor; synced with bad word list)
- [ ] `/fm copybutton true`

### Config GUI (keybind)

- [ ] **Options → Controls → Fakepixel Moderation → Open Config GUI** (default key often `.` / period)
- [ ] GUI opens; toggles (e.g. Copy Button) save and persist after restart

### Screenshot keybind

- [ ] **Screenshot Key** keybind (default often `;`) — captures screenshot per mod behavior

---

## 5. HUD and notifications

- [ ] **Stats HUD** (top-right): daily/weekly/monthly mutes and bans visible when `/fm punishmentshud true`
- [ ] **Violation HUD**: after `/chatmodtesthud SomePlayer abuse` — player listed with reason
- [ ] **Notification toast**: abuse/flood/spam triggers bottom-right card (~8 seconds)
- [ ] Perform a real mute on server (if staff) → punishment counter in stats/HUD increments

---

## 6. Screen recorder (`/replayrec`)

- [ ] `/replayrec start` — message shows resolution (even height, e.g. `1920x990`) and FPS (e.g. `60fps`)
- [ ] Play **15+ seconds** — no `FFmpeg write error` in chat
- [ ] `/replayrec stop` — `Finalizing video (N frames)` with **N > 0**
- [ ] File in `config/chatmod_replays/` is **much larger than 1 KB** (typically MB)
- [ ] Video plays at **normal speed** (not fast-forward)
- [ ] `/replayrec list` — lists the `.mp4` file
- [ ] `/replayrec open <filename>` — opens in default media player
- [ ] `/replayrec start` then `/replayrec cancel` — partial file deleted; cancel message shown
- [ ] `/replayrec fps` — toggles 30 ↔ 60; message confirms new FPS
- [ ] `/replayrec fps 30` — sets 30 FPS explicitly (next recording only; stop recording first)
- [ ] Edit `config/chatmod.cfg`: `replayScale=0.75` → restart MC → recording uses smaller resolution / smaller file

---

## 7. Punishments, goals, and bad words

### Bad words

- [ ] `/badwords add mytestword 3h Minor Chat Infraction` — success notification
- [ ] Alt says `mytestword` — detection fires
- [ ] `/badwords remove mytestword` — removed

### Punishment stats (`/myps`)

- [ ] `/myps daily` — shows daily stats
- [ ] `/myps weekly`
- [ ] `/myps monthly`
- [ ] `/myps lifetime`

### Goals — two command families

**ChatMod:**

- [ ] `/modgoal set weekly mutes 10`
- [ ] `/modgoal reset weekly mutes`

**Fakepixel-Moderation:**

- [ ] `/mygoal check`
- [ ] `/mygoal daily` (and optional clear subcommands per usage)

### View stats

- [ ] `/view stats` — displays stats (ViewStatsCommand)

### Increment / decrement (if used)

- [ ] `/increment` — runs without error (see in-game usage)
- [ ] `/decrement` — runs without error

---

## 8. Staff and utility commands (smoke test)

Confirm each command runs **without crash** (full behavior may need server context).

### Utility

- [ ] `/fm help`
- [ ] `/copy` (classy copy command)
- [ ] `/docs`
- [ ] `/test`
- [ ] `/rfc`
- [ ] `/sct`
- [ ] `/brb`
- [ ] `/sendquery` (may need args)

### Information

- [ ] `/ml`
- [ ] `/bl`
- [ ] `/mi`
- [ ] `/bi`
- [ ] `/mh`
- [ ] `/mii`
- [ ] `/bh`
- [ ] `/bii`

### Staff

- [ ] `/msg`
- [ ] `/ignore`
- [ ] `/tpa`
- [ ] `/report`
- [ ] `/stafflist`
- [ ] `/sendtext`

---

## 9. Regression quick pass

Run after any code change:

- [ ] Chat still renders; no duplicate ghost lines from compact
- [ ] No crash on world join (5s GUI suppression window)
- [ ] `config/chatmod.cfg` saves toggles after `/chatmod` and `/fm` changes
- [ ] Recording: start → 10s → stop → playable MP4

---

## 10. Test log

| # | Section | Test | Pass | Fail | Notes |
|---|---------|------|------|------|-------|
| 1 | Setup | Prerequisites | | | |
| 2 | Pipeline | Timestamps | | | |
| 3 | Pipeline | Compact + spam | | | |
| 4 | Pipeline | Flood | | | |
| 5 | Pipeline | Abuse / badwords | | | |
| 6 | Pipeline | Copy / Mute / Ban | | | |
| 7 | Commands | ChatMod + modbuttons | | | |
| 8 | Config | /fm + GUI keybind | | | |
| 9 | HUD | Stats + violations + toasts | | | |
| 10 | Replay | Full replayrec flow | | | |
| 11 | Stats | myps / modgoal / mygoal | | | |
| 12 | Smoke | Staff/utility commands | | | |

---

## Appendix A — `chatmod.cfg` keys (reference)

| Key | Default | Notes |
|-----|---------|--------|
| `compactChat` | true | Merge duplicate messages |
| `timestampEnabled` | true | `[HH:mm:ss]` prefix |
| `floodDetectionEnabled` | true | Flood alerts |
| `copyEnabled` | true | Copy button in chat |
| `buttonsEnabled` | true | Mute/Ban/Copy injection |
| `replayRecordFps` | 60 | 30 or 60 recommended |
| `replayScale` | 0.75 | 1.0 = full window resolution |
| `ffmpegPath` | (empty) | Full path to `ffmpeg.exe` if not on PATH |
| `badWords` | (map) | Also editable via `/badwords` |

## Appendix B — ChatMod vs `/fm` overlap

Some settings exist in both places; they should stay in sync for:

- Compact chat (`/chatmod compact` ↔ `/fm compactchat`)
- Flood (`/chatmod flood` ↔ `/fm chatfloodingdetection`)

If behavior differs, note it in the test log.

---

*End of checklist.*
