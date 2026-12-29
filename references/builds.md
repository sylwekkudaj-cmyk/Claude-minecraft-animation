# How these builds work

The idea behind builds that make good Shorts: one sentence on what happens and why. No finished scenes here, so every Short gets
its own set, story and cameras. Numbers are from our tests in Minecraft Java 26.3; prove them again for a newer version
(`testing.md`).

How to use this page:
1. Pick a line. Turn the **result** into the hook and keep the reason for later.
2. Build it yourself in a test world from the sentence alone. What you had to add belongs in the script.
3. Show the inside once: a cut through the ground explains more than a sentence.

## Traps and defence
- **Ladder that disappears.** Ladders hang on a slime column. A sticky piston moves the column and every ladder drops off.
- **Pool nobody leaves.** One magma block under five blocks of water. The bubbles pull everything down.
- **Turtle egg bait.** Zombies walk to a turtle egg and fall into the pit. The egg sits on a wall block, so they cannot trample it.
- **The gate zombies avoid.** Water is expensive for a mob's path. They take the dry entrance next to it, straight into the pit.
- **Bridge that drops your chaser.** Big dripleaf tips over about a second after you step on it. You are gone by then, whoever follows is not.
- **Moat that hurts mobs.** A full conduit (42 blocks) under a water moat, 3 wide and 2 deep. It hits a wet mob for 4 damage every 2 seconds.
- **Lava moat on a button.** Dispensers pour the lava out on one signal and take it back on the next.
- **A fence of rails.** Zombies do not path over rails on a low wall. Without the rails five of them were inside in 5 seconds.
- **Hoglins fear the portal.** They turn around about 8 blocks from a Nether portal.
- **Fifty dogs, one button.** Stored dogs are shot out of a pit under the ground. 48 of 50 arrived after 0.6 seconds.
- **Arrow railgun.** TNT minecarts throw 40 floating arrows about ten times faster than a bow.
- **Iron golem against the Wither.** Deep in solid rock, one golem won in 26.5 seconds with 10-11 iron ingots of healing.
- **The vindicator named Johnny.** With that name tag it attacks almost everything around it.

## Bases and doors
- **Door that opens for a flower.** A calibrated sculk sensor only hears one vibration number: potting a flower (11).
- **Hidden sand entrance (cutaway).** Sand drops into the stairs and a geyser throws it back: 10 of 10 blocks return.
- **Alarm that remembers.** A cushion keeps a wooden pressure plate down, so the lamp stays on after the thief has left.
- **Visitor counter.** A dropper under the pressure plate puts one cobblestone into a chest per visit. 50 steps gave exactly 50.
- **Keep a door open with an arrow.** A wooden button stays pressed while an arrow sticks in it, for about a minute.
- **Instant elevator.** Pistons push half steps under you, 11 blocks up in one click. After brockade's Brockavator, own layout.
- **Ejector seat.** A geyser skips a sitting player. Stand up and it throws you 23 blocks up, without redstone.
- **Emergency armour.** One click on a shelf gives a sword, a shield and food, and dispensers put the armour on in 6 ticks.

## Farms
- **Furnace as an XP bank.** The hopper takes the items, the XP stays inside: 1,395 cactus gave 30 levels in one click.
- **Harvest a field with one click.** Crops check their light only when a neighbour changes. In the dark, breaking one breaks them all.
- **Bees grow your crops.** Flowers on one side, the hive on the other, the field between them. Every bee that flies over adds a growth stage.
- **Cats in boats.** Sitting cats do not give up their gift. Six loose cats gave 1 gift in three nights, six in boats gave 16.
- **Allay courier.** An allay brings carrots to a note block. It forgets the note after 30 seconds, so a clock repeats it.
- **Turn deepslate into moss.** Bone meal on moss replaces the deepslate around it. A hoe clears moss fast and the diamonds stay.
- **Farm that runs without you.** An ender pearl bouncing in bubbles keeps its chunk running. Sugar cane grew with the player 700 blocks away.

## Travel and survival
- **Pearl stasis chamber.** A friend closes one trapdoor and you are back at the base within 0.2 seconds.
- **Sleep far away, wake up at home.** A daylight sensor closes a trapdoor on your stored ender pearl in the morning.
- **Riding a camel.** On a camel a zombie cannot reach you.
- **Ride a nautilus.** While you ride a tamed nautilus, your air does not run out.
- **Fly a villager home.** A villager in a boat, the boat on a lead, the lead on a happy ghast.
- **Run through cobwebs.** A potion of Weaving: 10 cobwebs in 236 ticks instead of 453.
- **Put yourself out in the Nether.** Water evaporates there, but a splash water bottle still puts out a burning player.
- **Axolotls against Mining Fatigue.** Finish a mob that an axolotl attacks and Mining Fatigue is gone at once.
- **Snow golems in the Nether.** A splash potion of Fire Resistance keeps a snow golem from melting. Its snowballs hurt blazes.

## Mobs
- **Four iron golems, one button.** The bodies wait. Dispensers place the carved pumpkins, all four appear 2 ticks after the signal.
- **The evoker knows.** Name sheep jeb_ and they all look the same. The evoker still finds the blue one and turns it red.

## What these have in common
- **One rule of the game, used in a way nobody expects.** A geyser skips whoever sits. A mob counts the cost of its path.
- **The result is visible in one second**, without sound.
- **There is a "why" worth 10 seconds.** Without it the Short is only a trick.
- **It solves a problem players really have**: thieves, slow farms, dying, a long way home.

## Redstone traps when you build with commands
- `setblock` and `fill` update blocks in the order you write them. Place power sources **last**, or parts fire while you build.
- Put items into dispensers after the wiring is finished.
- A torch or repeater needs its supporting block first.
- Dust next to a block you want to switch separately will power it too. Leave a gap.
- Build it twice from the same commands. If it works only once, the order is wrong.
