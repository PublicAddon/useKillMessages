# useKillMessages

A Spigot plugin that replaces vanilla death messages with custom kill messages from **PxCosmetics** (via PhoenixAPI).

## Requirements

- **Spigot/Paper 1.8.8+**
- **Phoenix** plugin installed on the server
- **PxCosmetics** (bundled with Phoenix) for the kill message cosmetics

### Optional Dependencies

- PlaceholderAPI
- Vault
- PhoenixAPI
- PXCosmetics / pxCosmetics

## How It Works

When a player kills another player:

1. The vanilla death message is suppressed
2. The killer's selected **KillMessageType** is fetched from PxCosmetics
3. A random kill message from that type is broadcast to the configured audience
4. The killer's selected kill effect is played at the death location
5. Non-player deaths (fall damage, mobs, drowning, etc.) keep their vanilla messages

## Configuration

```yaml
custom-kill-messages:
  enabled: true
  suppress-vanilla-death-messages: true
  show-non-player-death-messages: true
  broadcast-mode: ALL
  play-kill-effects: true
  formats:
    victim-first: "&c{victim} &7{message} &c{killer}"
    killer-first: "&c{killer} &7{message} &c{victim}"
  default-kill-message:
    enabled: true
    message: "&c{killer} &7killed &c{victim}"
```

The plugin auto-detects the message format — messages ending in `by`, `from`, `for`, or `with` are treated as victim-first; all others as killer-first.

### `broadcast-mode` options:

| Mode | Who sees the message |
|------|---------------------|
| `ALL` | Everyone on the server |
| `KILLER_ONLY` | Only the killer |
| `VICTIM_ONLY` | Only the victim |
| `KILLER_VICTIM` | Both killer and victim |

### Placeholders

| Placeholder | Replaced with |
|-------------|---------------|
| `{killer}` / `{KILLER}` / `%killer%` / etc. | Killer's name |
| `{victim}` / `{VICTIM}` / `%victim%` / etc. | Victim's name |
| `{message}` | Raw kill message from PxCosmetics |

## Building

```sh
mvn clean package
```

The compiled jar will be in the `target/` directory.

## Installation

1. Place the jar in your server's `plugins/` folder
2. Make sure **Phoenix** is installed in `plugins/`
3. Restart or reload the server
4. Edit `plugins/useKillMessages/config.yml` to your liking

## Commands & Permissions

None — the plugin works automatically out of the box.
