# Proving a mechanic

A Short that is wrong gets corrected in the comments for ever. This is how to know before you film.

## The method
1. **Write the claim as one sentence with a number.** "A warden dies to 320 minecarts", not "it is really strong".
2. **Build it from the script only.** Place just the blocks the narration names. If it needs something you did not say, the script
   is missing a step.
3. **Run a control.** The same setup without the one thing you credit: no egg, no arrows, no potion. If the control does the
   same, your explanation is wrong.
4. **Repeat it.** 5 tries as a minimum when mobs or timing are involved. Report "4 of 5", never round it up to "always".
5. **Change one thing at a time** and find where it breaks: 41 or 42 blocks, 280 or 320 minecarts.
6. **Test it the way a player does it.** Commands place everything in the same tick; a player does not. One of our machines won
   6 of 6 with commands and 0 of 4 when the carts were placed by hand.
7. **Write it down**, with the game version and the number of tries.

## Fast, without a window
A plain Minecraft server needs about 1 GB and no graphics card. Drive it from its console:
- `tick sprint 1200` runs a minute of game time as fast as the computer can.
- `data get entity @e[type=warden,limit=1] Health` reads the exact result.
- `execute if entity @e[type=zombie,x=..,dx=..]` counts mobs in a box.
- `forceload add` keeps the test chunks running.
- Only what needs a real player (armour being worn, XP, clicks, chunk loading by distance) has to be tested in the client.

## Traps we fell into
- **Phase.** A repeating clock can decide the result. The same machine killed the target in 4 of 6 click moments and never in
  the other 2. Try every phase before you call it random.
- **`spawn_mobs` was off**, so nothing spawned and the test "proved" that it did not work.
- **Leftovers.** A mob, arrow or fluid from the last run changes the next one. Clear the area first.
- **A busy computer.** Player timing gets worse when the machine is loaded. Repeat a failed run before you blame the build.
- **The chunk was not loaded** or not ticking entities.

## In the script
Say what you measured. "Sometimes it kills at once, sometimes he is left on half a heart" is true, and more interesting than a
promise that viewers can break.
