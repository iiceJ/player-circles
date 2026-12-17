# Player Circles

Draws a configurable circle under players. 3D disc rendered in-world (models occlude it) and 2D overlay ring with solid/dashed outline options. Per-type colors for self, friends, clan, friends chat, party members, and PVP. True tile support.

## Modes

**3D circle** — a disc rendered directly in the game world. Other models (NPCs, objects) occlude it naturally, so it never floats above scenery.

**2D ring** — a flat overlay ring projected onto the terrain. Supports solid or dashed outlines with zoom-adaptive dash sizing.

Both modes can be active at the same time.

## Per-type targeting

Each mode has independent checkboxes for:

- Own player
- Friends
- Clan members
- Friends chat members
- Party members (RuneLite party)
- All other players
- Other players in PVP zones (wilderness, PVP worlds, Deadman)

If a player is in more than one group, the same order as RuneLite's Player Indicators is used: party members, friends, friends chat members, clan members.

## Colors

Every player type has its own fill color and outline color, all with full alpha control.

## 2D ring options

- Solid or dashed outline
- Dash density (1–5), automatically scales with camera zoom so segments stay evenly spaced at any zoom level
- Outline thickness (1–10)
- True tile mode for own player — snaps your circle to the server-confirmed tile position

## 3D disc options

- Circle size (20–200% of a tile)
- Two disc shapes: Shadow (4143) and Shadow Pool (49398)
- Ground offset — lifts the disc above the terrain surface to prevent z-fighting on slopes
- Outline with per-type outline colors and thickness control
