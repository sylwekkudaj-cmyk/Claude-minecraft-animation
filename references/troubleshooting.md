# Mistakes from real films, and what fixed them

## Picture
| What you see | Why | Fix |
|---|---|---|
| A tutorial toast in the corner | a fresh game profile | turn the tutorial off before recording |
| Grey grass, a dull shot | the shot is in the shadow of trees | move the sun, not the camera |
| An arm across the face during a swing | the camera is on the arm's side | camera at face height, on the other side |
| Steam or particles hide the player | the effect is centred on them | smaller effect, or a side camera |
| The camera flies through a tree | it was only checked at the start and the end | look at the whole preview, not two frames |
| The result is given away in the first line | the hook names the winner | show the result, hide one thing |
| Nobody can tell what is important | everything moves at once | hold still for a second before the payoff |

## Sound and voice
| What you hear | Why | Fix |
|---|---|---|
| The voice sounds thin or muffled | left and right are slightly shifted and cancel out in mono | use one channel only |
| Words are cut off | pauses were trimmed too tightly | cut only real silence, then compare a transcript of the raw and the final voice |
| Footsteps as loud as hits | everything at the same level | steps quiet, the hit loudest |
| "Too loud" from viewers | effects compete with the voice | effects about 15 dB under the voice; only the biggest one closer |
| Fake-sounding whooshes | one on every cut | only on the big transitions, soft in and out |

## Text
- Captions below the character, never across the face.
- 2-3 words at a time, one word in colour.
- Say every ingredient out loud. If it is only in the hotbar, viewers build something that does not work.

## Tools
- **"Game already running" after a crash:** the lock is `engine/run/.game-lock`. Check that no game is open, then delete it.
- **Not enough memory:** close the browser and other games. Lower `-Xmx4G` in `engine/build.gradle` to `-Xmx3G` on a 16 GB computer.
- **Slow motion looks choppy:** export that camera at a higher rate (`"fps": 120` for `x0.5` in a 60 fps edit).
- **A 60 fps Short:** `"fps": 60` in `edit.json`, and `"fps": 60` on the cameras. One without the other only doubles frames.

## Before you show anything
1. Watch it once **without sound**. Is the idea still clear?
2. Watch it once **without looking**. Does every sentence make sense?
3. Read the comments you expect. Which one would be right?
