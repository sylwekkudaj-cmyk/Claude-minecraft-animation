# mc-explainer: Minecraft explainer Shorts skill for Claude

https://github.com/user-attachments/assets/af773bf8-a413-4a3f-98cf-fd87c382a2e7

A Claude Code skill that makes finished Minecraft explainer Shorts on your computer: topic, fact-checked script, then it
**films every scene in real Minecraft by itself** (sets, an acting player, mobs, props, cameras) and edits the Short
(Minecraft-font captions, whip pans, the real HUD, game sound). You say what you want and watch.

**Want better Shorts?** My premium Minecraft skill works much better than this free one. It's in my community: https://www.skool.com/tenax-ai-shorts-7802

> **This is a fork** of [tenaxtime/claude-mc-shorts](https://github.com/tenaxtime/claude-mc-shorts) by Tenax, who made the skill
> and the Scene Engine. Same licence.
>
> **What this fork adds**
> - More player actions: swim, right-click mobs, real key presses, hold right click, turn lectern pages
> - More events in the log: a mob's items, sheep colour, an iron golem offering a poppy
> - Six shader packs to choose from (`setup --shader-pack bsl`), always downloaded from their own pages
> - Night vision export, and 60 fps edits
> - [How 39 builds work](references/builds.md), [mechanics measured in the game](references/mechanics.md), [how to test one](references/testing.md),
>   [a shader guide](references/shaders.md) and [mistakes that real films taught us](references/troubleshooting.md)
>
> The new code compiles, but has not been filmed in the game on this branch yet.

## What you need
- A Mac (Apple Silicon or Intel), or a Windows 10 or 11 PC. Windows support is new. If something breaks, open an issue on GitHub (https://github.com/tenaxtime/claude-mc-shorts/issues) and it gets fixed.
- Minecraft: Java Edition.
- Claude Code.
- About 5 GB of free disk space.
- A voice for the Short: record it yourself, or use ElevenLabs. Up to you.

## Install
**Mac** (in Terminal):
```bash
git clone https://github.com/tenaxtime/claude-mc-shorts ~/.claude/skills/mc-explainer
```

**Windows** (in PowerShell). Install Python and ffmpeg first, then clone:
```powershell
winget install Python.Python.3.13
winget install Gyan.FFmpeg
git clone https://github.com/tenaxtime/claude-mc-shorts "$HOME\.claude\skills\mc-explainer"
```
Open Claude Code after Python is installed, so it can find it.

Then in Claude Code: "make me a Minecraft Short about ..." (or type `/mc-explainer`). The first time, Claude sets everything up itself: a private
Java, Fabric, Flashback (downloaded from its own page), ffmpeg (on the Mac), whisper.cpp, a small Python environment of its own, and Minecraft (about 1 GB; about 2 GB for everything). A Minecraft
window opens while scenes are filmed; leave it be.

## What's inside
| Folder | What it is |
|---|---|
| `SKILL.md`, `references/` | The method: topics, facts, scripts, shots, plans, the edit and the review checklist |
| `engine/` | The Scene Engine: a free Fabric mod that stages, acts and records scenes from a plan file, plus `tools/scene.py` (run scenes), `tools/edit.py` (the editor) and `tools/frame_cameras.py` |
| `scripts/check_script.py` | The script checker (pace, hook, repeated openers, hedging) |

Nothing from Mojang or Flashback is included: Minecraft's art, font and sounds come from your own installed game, and
Flashback, Iris, Sodium and the shader pack are downloaded from their own pages on Modrinth.

## Licence
Free to use and change for your own videos. Don't sell it, and don't republish it or a modified copy outside GitHub
(forking on GitHub is fine). The videos you make are yours. © the Scene Engine authors. Full text: `LICENSE`.
