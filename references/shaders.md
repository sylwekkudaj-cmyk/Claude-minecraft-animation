# Shaders

## When
- **Yes:** the opening shot, reveals, sunsets, water, lava, night, anything cinematic.
- **No:** tutorials where the viewer has to see each block, redstone, and small text. Shadows hide the wiring.
- Preview without shaders (`--preview`), then export once. A shader never fixes a bad camera.

## Which pack
`python3 engine/tools/scene.py setup --shader-pack NAME` downloads the pack from its own Modrinth page and uses it from then on.

| NAME | Project | How its author describes it | Our suggestion |
|---|---|---|---|
| `complementary` | [Complementary Reimagined](https://modrinth.com/shader/complementary-reimagined) | keeps the elements of Minecraft | the default |
| `unbound` | [Complementary Unbound](https://modrinth.com/shader/complementary-unbound) | transforms the visuals | landscapes, water |
| `bsl` | [BSL](https://modrinth.com/shader/bsl-shaders) | bright, colorful, distinct | friendly, colourful scenes |
| `photon` | [Photon](https://modrinth.com/shader/photon-shader) | gameplay-focused, semi-realistic | big outdoor shots |
| `makeup` | [MakeUp Ultra Fast](https://modrinth.com/shader/makeup-ultra-fast-shaders) | best quality for the performance | weak graphics cards |
| `miniature` | [Miniature](https://modrinth.com/shader/miniature-shader) | extremely lightweight, shadows and reflections | very weak graphics cards |

Only `complementary` has been filmed with this engine so far. The others are listed on Modrinth for the engine's Minecraft
version; look at one test frame before you rely on them.

## Rules
- **One pack per Short.** Two looks in one video read as two videos.
- **Look at a frame of every scene.** Interiors get darker than in vanilla. Add light sources, or brighten the shot.
- **Set the time of day on purpose.** Low sun gives long shadows and shape. Noon looks flat.
- **Keep faces lit.** The sun goes behind the camera, or to its side.
- **Rooms that must be dark in the game** (mob spawning): `"export": {"nightVision": true}`.
- **Do not put a pack into this repository.** Most of them do not allow it. Link to the page and credit the author in the
  video's description.
