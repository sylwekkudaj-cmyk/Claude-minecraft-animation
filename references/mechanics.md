# Measured in the game

Results from our own tests in **Minecraft Java 26.3** (December 2026). Use them as a starting point for topics and facts.
Mechanics change between versions, so prove a number again before a Short depends on it (`testing.md`).

Every line says what was built and what happened. Where the number of tries is given, that is all the evidence there is.

## Farms and storage
- **Furnace as an XP bank.** A hopper takes the smelted item out, but the XP stays in the furnace until a player takes
  something. Cactus gives 1 point per item; 1,395 points took a player from level 0 to 30.
- **Cat gifts.** 6 loose cats gave 1, 0 and 0 gifts on three nights. 6 cats sitting in boats gave 5, 5 and 6. Keep the boats
  within 10 blocks of the bed.
- **Allay courier.** An allay remembers a note for 30 seconds. With a note every 10 s it delivered 64 of 64 carrots in
  2 minutes; after a single note it delivered 19 and left.
- **Pearl chunk loading.** With an ender pearl in stasis and the player 700 blocks away, sugar cane grew fully in the pearl's
  chunk and not at all in three other chunks. Only that one chunk keeps working.
- **Weaving potion.** 10 cobwebs in 236 ticks instead of 453.
- **Oozing potion.** 10 chickens gave 20 slimes.

## Defence
- **Mob moat.** The conduit frame needs 42 blocks (41 does nothing). It then hits wet zombies for 4 damage every 2 seconds and
  never hits dry ones. Moat: 3 wide, 2 deep.
- **Turtle egg bait.** On a full block the zombie jumps up and tramples the egg. On a **wall** block it survived 5 of 5 tries.
  Without the egg, nothing fell into the pit.
- **Rails as a mob fence.** They stop zombies, creepers and vindicators. Spiders and slimes walk across. A crowd can push a
  zombie onto the rail.
- **Hoglins** do not come near a portal or a respawn anchor.
- **Iron golem against the Wither.** Inside solid rock (about 15 blocks on every side) one golem won in 26.5 seconds, using
  10-11 iron ingots of healing. In the open it does not win.
- **Spiders and armadillos.** Spiders avoid a loose armadillo. An armadillo **fenced in** does not protect you: 8 of 8 spiders
  got through.

## Machines
- **Four golems from one button.** All four appear 2 ticks after the signal. The dust has to lie on top of the dispensers.
- **Sand trapdoor.** 10 of 10 sand blocks came back, triggered from above and from inside. The floor closes after about 16 ticks.
- **Emergency armour.** Taking the items off a shelf fires the dispensers; the whole set is on in 6 ticks (0.3 s). While you
  build it, the empty shelf fires them too, so put the armour in last.
- **Visitor counter.** 50 steps gave exactly 50 cobblestone; standing on it for 10 seconds gave 1.
- **Seat cushion on a plate.** Only a **wooden** pressure plate stays pressed. A stone one lets go.
- **Pearl stasis chamber.** Closing the trapdoor teleports the player after 0.2 seconds.

## Arrow railgun (40 arrows, TNT minecarts, water in the ladder block **and** on the rail)
| Minecarts | Arrow speed (blocks per tick) | Two wardens (500 health each) afterwards |
|---|---|---|
| 10 | 5 | 434 and 434 |
| 40 | 31 | 438 and 450 |
| 160 | 132 | 236 and 431 |
| 280 | 233 | 34 and 448 |
| **320** | **269** | **both dead** |

- A fully drawn bow shoots at 3 blocks per tick.
- The arrows do it, not the blast: the same 320 minecarts without arrows left both wardens at 423.
- Speed matters, more arrows hardly do.
- Against a player it is unreliable: with 40 minecarts **placed one at a time** (as a player does it) 2 of 6 targets in armour died.
- Water only in the ladder block: the machine blows itself up from 15 minecarts.

## Small things that make good facts
- A water bottle puts out a burning player, in the Nether too.
- A vindicator named Johnny attacks almost everything, but not a pillager.
- Killing a mob together with an axolotl removes Mining Fatigue.
- Dripleaf stays up while it gets a redstone signal and drops you without one.
- Sleeping in a straw bed does not move your spawn point.
- 48 of 50 dogs arrived 0.6 seconds after the button; the raid was over in 9.2 seconds.

## Tried, and it did not work
- A creaking did not scare off a pillager patrol.
- A popular railgun tutorial, built exactly as spoken: 40 arrows, click, nothing moved. The TNT minecarts were in the author's
  hotbar but never mentioned. **Check a tutorial by building only what it says.**
