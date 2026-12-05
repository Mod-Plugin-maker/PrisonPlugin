# PrisonPlugin for Paper 1.21.11

A fully functional prison plugin with keycard doors, lockdown system, and complete guard toolkit.

## Features

### Prison Construction
- **`/prison build`** — Builds a complete prison at your feet:
  - Iron outer walls, stone brick floor & ceiling
  - Multiple cells with beds
  - Central corridor + guard room
  - Multiple **3x3 keycard doors** (iron bars)

### Lockdown System
- **`/prison lockdown on`** — Activates prison-wide lockdown
  - All keycard doors stop working (unless player has `prison.lockdown.bypass`)
  - Title + broadcast warning to every player
  - Repeating alarm sounds
- **`/prison lockdown off`** — Ends the lockdown
- **`/prison lockdown status`** — Check current state

### Guard Tools (`/gear` gives everything)

| Item | Material | Function |
|------|----------|----------|
| **Tazer** | Blaze Rod | Hit player → Slowness 255 for 15 seconds |
| **Police Baton** | Stick | Hit → Weakness + Slowness + Nausea + strong knockback |
| **Handcuffs** | Iron Nugget | Right-click player → permanent restraint (movement locked) |
| **Cuff Key** | Tripwire Hook | Right-click cuffed player → free them |
| **Pepper Spray** | Splash Potion | Blindness + strong Slowness + Nausea (area effect) |
| **Riot Shield** | Shield | Protective shield |
| **Guard Radio** | Compass | Right-click → broadcast radio message to all players |
| **Guard Badge** | Name Tag | Identification item |
| **Keycard** | Paper | Opens/closes 3x3 keycard doors |
| **Guard Uniform** | Dark blue leather armor | Full set (helmet, vest, pants, boots) |

## Commands

| Command | Permission | Description |
|---------|------------|-------------|
| `/prison build` | `prison.admin` | Build the prison |
| `/prison lockdown on\|off\|status` | `prison.lockdown` | Control lockdown |
| `/prison help` | anyone | Show help |
| `/keycard` | `prison.keycard` | Get a keycard |
| `/gear` | `prison.gear` | Get full guard loadout |

## Permissions

- `prison.admin` — Build prison (default: op)
- `prison.lockdown` — Start/stop lockdown (default: op)
- `prison.lockdown.bypass` — Use keycards during lockdown (default: op)
- `prison.keycard` — Get keycard (default: op)
- `prison.gear` — Get full gear (default: op)
- `prison.use` — Use the tools (default: true)

## Building

```bash
mvn clean package
```

Jar appears in `target/PrisonPlugin-1.0.0.jar`. Drop into your Paper 1.21.x `plugins` folder.

## Notes

- Stand in a clear area before `/prison build`.
- During lockdown, only players with `prison.lockdown.bypass` can open doors.
- Cuffs persist until unlocked or the player quits.
- Pepper spray is a real splash potion with custom effects.
- Radio has a 5-second cooldown.

Enjoy running your prison!
