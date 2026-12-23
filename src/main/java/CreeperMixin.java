package com.example.mixin;

import java.util.List;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.component.Fireworks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(Creeper.class)
public class CreeperMixin {
    @Unique
    private int partyTicks = 0;

    // Instead of exploding, start the animation
    @Inject(method = "explodeCreeper", at = @At("HEAD"), cancellable = true)
    private void startParty(CallbackInfo ci) {
        Creeper creeper = (Creeper) (Object) this;
        if (partyTicks == 0) {
            partyTicks = 1;
            creeper.setNoAi(true);
            creeper.setNoGravity(true);
        }
        ci.cancel();
    }

    // Runs 20 times a second
    @Inject(method = "tick", at = @At("TAIL"))
    private void animate(CallbackInfo ci) {
        Creeper creeper = (Creeper) (Object) this;
        if (partyTicks == 0 || !(creeper.level() instanceof ServerLevel level)) return;

        partyTicks++;

        // float up and spin
        creeper.setPos(creeper.getX(), creeper.getY() + 0.12, creeper.getZ());
        float turn = creeper.getYRot() + 35;
        creeper.setYRot(turn);
        creeper.setYBodyRot(turn);
        creeper.setYHeadRot(turn);

        level.sendParticles(ParticleTypes.FIREWORK,
                creeper.getX(), creeper.getY(), creeper.getZ(), 5, 0.2, 0.1, 0.2, 0.02);

        // after 1.5 seconds, burst
        if (partyTicks >= 30) {
            IntList colors = IntList.of(0xFF3333, 0xFFDD00, 0x33DD55, 0x3399FF, 0xDD44FF);
            FireworkExplosion burst = new FireworkExplosion(
                    FireworkExplosion.Shape.LARGE_BALL, colors, IntList.of(0xFFFFFF), true, true);

            ItemStack stack = new ItemStack(Items.FIREWORK_ROCKET);
            stack.set(DataComponents.FIREWORKS, new Fireworks(1, List.of(burst)));

            FireworkRocketEntity rocket = new FireworkRocketEntity(
                    level, creeper.getX(), creeper.getY() + 1, creeper.getZ(), stack);
            level.addFreshEntity(rocket);
            level.broadcastEntityEvent(rocket, (byte) 17); // show the burst now
            rocket.discard();
                    level.playSound(null, creeper.getX(), creeper.getY(), creeper.getZ(),
                    SoundEvents.GOAT_SCREAMING_AMBIENT, SoundSource.HOSTILE, 3f, 1.2f);
            creeper.discard();
        }
    }
}