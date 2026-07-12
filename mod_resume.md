# Fakepixel Moderation Mod – Feature Resume

## Core Mod Initialization
- **Event Registration** – Registers HUD, key input, and notification handlers on startup.
- **Keybinds** – `Open Config GUI` (key **L**) and `Screenshot` (key **M**) for quick access.
- **Configuration Loading** – Loads `config.cfg` via `Config.loadConfig()`.
- **Data Loading** – Initializes punishments and flagged‑players storage on launch.

## Commands (Utility & Staff)
| Command | Brief Description |
|---|---|
| `SendQuery` | Sends a custom query to the server console.
| `Docs` | Opens online documentation link.
| `SendText` | Sends raw text to chat (staff shortcut).
| `Brb` | Sets an automatic "Be Right Back" status.
| `Ignore` | Toggles ignore on a player.
| `Msg` | Private message utility.
| `Tpa` | Teleport‑request handling.
| `Report` | Reports a player for abuse.
| `StaffList` | Lists online staff members.
| `ML` / `BL` / `Sct` / `MI` / `BI` / `MH` / `MII` / `BH` / `BII` | Various informational commands (e.g., mod list, server status, help pages).
| `Increment` / `Decrement` | Adjusts numeric counters (e.g., warning points).
| `Punishments` | Displays current bans, mutes, and strikes.
| `FM` | Opens the main Fakepixel Moderation GUI.
| `Copy` | Copies selected chat text to clipboard.
| `ViewStats` | Shows moderation statistics.
| `Test` | Debug command for developers.
| `Rfc` | Sends a request‑for‑comment message.
| `Goal` | Sets or displays moderation goals.
| `Badwords` | Adds/removes words from the bad‑words list with optional duration.

## Badwords Management (`BadwordsCommand`)
- **Add** – Inserts a word with expiration time, shows success notification.
- **Remove** – Deletes a word, notifies if not present.
- **User Feedback** – Uses on‑screen notifications (bottom‑right, 5‑second display).

## Storage Systems
- **PunishmentsDataManager** – Persists ban/mute/strike data across sessions.
- **FlaggedPlayersManager** – Tracks players flagged for repeated abuse or infractions.

## Chat Processing (`ChatListener`)
- **Flood Detection** – Limits repetitive message spamming, auto‑kicks after thresholds.
- **Bad‑Word Filtering** – Replaces or blocks messages containing prohibited words.
- **Repetition Tracking** – Caps character repetition to a configurable limit (default 10).
- **Automatic Cleanup** – Purges old messages after 100‑message cycles.

## HUD Rendering (`HudRenderer`)
- Displays active moderation stats (e.g., current warnings, active bans) on the player’s screen.

## Notification System (`NotificationManager`)
- Centralized manager for transient UI messages (e.g., command outcomes, alerts).

## Key Input Listener (`KeyInputListener`)
- Listens for the configured keybinds to open the config GUI or trigger a screenshot.

## Configuration (`Config`)
- Holds customizable thresholds (max repeat chars, flood limits, bad‑word durations) loaded from a config file.

## Overall Design Philosophy
- **Modularity** – Separate packages for commands, storage, listeners, and HUD.
- **User‑Centric Feedback** – Immediate visual notifications for all actions.
- **Automation** – Optional **Auto‑Moderator** mode to automatically execute punishment commands upon violation detection.
- **Extensibility** – Easy addition of new commands or moderation rules via the existing registration system.

*This resume provides a concise overview of each feature implemented in the Fakepixel Moderation mod.*
