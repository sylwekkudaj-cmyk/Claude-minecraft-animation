package dev.sceneengine.mixin;

import dev.sceneengine.Actor;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** The scripted player can hold the attack key ("press" with "hold"), so blocks are mined at the game's own speed. */
@Mixin(Minecraft.class)
abstract class HoldAttack {
	@ModifyVariable(method = "continueAttack", at = @At("HEAD"), argsOnly = true, ordinal = 0)
	private boolean sceneengine$hold(boolean down) {
		return down || Actor.holdAttack > 0;
	}
}
