# Player Circles

Draws a configurable circle under players — useful for boss fights, PvP, and general player tracking.

## Modes

**3D circle** — a disc rendered directly in the game world. Other models (NPCs, objects) occlude it naturally, so it never floats above scenery.

**2D ring** — a flat overlay ring projected onto the terrain. Supports solid or dashed outlines with zoom-adaptive dash sizing.

Both modes can be active at the same time.

## Per-type targeting

Each mode has independent checkboxes for:

- Own player
- Friends
- Clan members
- Team-cape members
- All other players
- Other players in PVP zones (wilderness, PVP worlds, Deadman)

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

## Defaults

3D circle enabled, soft black fill (alpha 90), own player only, 85% tile width, Shadow Pool shape.
