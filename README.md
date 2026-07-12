# Chat Enhancement Mod

> **Version:** 1.0 · **Platform:** Minecraft Forge 1.8.9 · **Side:** Client-only

A high-performance moderation and chat utility suite designed for Minecraft server staff. Automates violation detection, streamlines punishment workflows, and provides real-time visual feedback — all from the client side.

---

## 🚀 Key Features

### 🛡️ 6-Stage Chat Processing Pipeline
Every incoming chat message flows through an ordered processor chain:

1. **Punishment Tracking** — Auto-detects your mutes/bans/unmutes/unbans from the server staff log and updates daily/weekly/monthly/lifetime counters.
2. **Abuse Detection** — Scans messages against a 120+ word dictionary with tiered punishments (3h mild, 6h moderate, 40d severe). Fires audio + visual alerts with pre-filled mute commands.
3. **Flood Detection** — Catches character-level spam (e.g., "aaaaaa") and word-level spam (e.g., "hi hi hi hi hi hi"). Configurable: alert-only, block, or sanitize.
4. **Custom Buttons** — Injects user-defined clickable buttons (e.g., `[Mute]`, `[Copy]`) into every player message with `{player}` and `{message}` placeholders.
5. **Timestamps** — Prepends `[HH:mm:ss]` to every message.
6. **Chat Compaction** — Merges duplicate messages into a single line with a color-coded counter: `(x2)` green → `(x3)` purple → `(x4+)` red. Triggers spam alerts at 3 repeats.

### 🖱️ Interactive Chat UI
- **[Mute] Button** — One-click muting with auto evidence screenshot capture.
- **[Copy] Button** — Copies message text to clipboard silently.
- **Custom Buttons** — Add unlimited buttons via the in-game Button Manager GUI.
- **Hover Tooltips** — Compact counters show repeat count on hover.

### 📊 Real-Time HUD Overlays
- **Stats HUD** — Persistent top-right overlay showing daily mutes/bans and progress toward goals.
- **Violation HUD** — Displays the last 3 flagged players with color-coded reason icons (red `!` = abuse, yellow `#` = flood).
- **Notification Toasts** — Rounded, color-coded alert cards that stack in the bottom-right corner with 8-second expiry.

### 🎯 Goal Tracking System
- Set moderation goals for **daily**, **weekly**, and **monthly** periods.
- Mutes and bans cascade upward: a daily mute also increments weekly and monthly.
- Reset any period counter independently while preserving higher-period totals.
- Celebration message when goals are reached.

### 🔒 Security & Safety
- Staff-ranked messages are whitelisted from all detection.
- Private channels (Party, Guild, Officer, Co-op, DMs) are ignored.
- Username sanitization prevents command injection.
- 2.5s command cooldowns and 5s alert cooldowns prevent spam.
- 5-second GUI suppression after server join prevents conflicts with other mods.

---

## 🛠️ Commands

| Command | Description |
|---|---|
| `/chatmodmute <player> [duration] [reason...]` | Screenshot + mute a player. Default: `1h`, `Minor Chat Infraction` |
| `/chatmodcopy <text...>` | Copy text to system clipboard |
| `/modbuttons` | Open the Button Manager GUI |
| `/modstats` | Display full moderation statistics with progress bars |
| `/modgoal set <daily\|weekly\|monthly> <mutes\|bans> <count>` | Set a period goal |
| `/modgoal reset <daily\|weekly\|monthly> <mutes\|bans>` | Reset a period counter |
| `/chatmodtesthud [player] [flood]` | Simulate a violation for HUD testing |

---

## ⚙️ Configuration

All settings are persisted to `config/chatmod.cfg` and toggleable via the in-game Config GUI.

| Setting | Default | Description |
|---|---|---|
| Compact Chat | ON | Merge duplicate messages with counter |
| Mute Button | ON | Show [Mute] on messages |
| Copy | ON | Show [Copy] on messages |
| Timestamps | ON | Prepend timestamps |
| Flood Detection | ON | Enable flood alerts |
| Block Flood | OFF | Hide flood messages entirely |
| Sanitize Flood | OFF | Truncate flood chars to 3 + "..." |
| Custom Buttons | ON | Enable button injection |
| Hover Text | ON | Show hover on compact counters |
| Stats HUD | ON | Show mute/ban counter overlay |
| Violation HUD | ON | Show flagged player overlay |
| Flood Threshold | 15 | Character repetition trigger |
| Highlight Color | Red | Cycle: Red / Yellow / Gold / Aqua |

**Server-specific:** Staff ranks and channel prefixes are fully customizable in the config file.

---

## 📁 Data Files

| File | Location | Purpose |
|---|---|---|
| `chatmod.cfg` | `config/` | All toggles, thresholds, staff ranks, bad words |
| `chatmod_buttons.json` | `config/` | Custom button definitions (JSON) |
| `punishments.json` | `chatmod/` | Mute/ban counters and goals (JSON) |

---

## 📦 Installation

1. Install **Minecraft Forge 1.8.9** (11.15.1.2318).
2. Place the built `chatmod-1.0.jar` in your `.minecraft/mods/` folder.
3. Launch the game. Settings are at `config/chatmod.cfg` or via the in-game GUI.

---

## 📐 Architecture

- **30 Java source files** across **12 packages**
- **Pipeline pattern** for ordered, composable chat processing
- **Observer pattern** via Forge Event Bus for chat events and HUD rendering
- **JSON persistence** for goals/counters and custom buttons
- **CFG persistence** for feature toggles and configuration

---

*Built for efficiency and clean chat moderation UX.*
