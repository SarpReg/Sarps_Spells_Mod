package net.sarpreg.sarpsspells.effect;

import io.redspace.ironsspellbooks.api.backwards_compat.IBackwardsAttributeCompatMobEffect;
import io.redspace.ironsspellbooks.effect.ISyncedMobEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.sarpreg.sarpsspells.registries.SarpMobEffectRegistry;
import net.sarpreg.sarpsspells.registries.SarparticleRegistry;
import org.jetbrains.annotations.NotNull;

public class SoulSearEffect extends MobEffect implements ISyncedMobEffect, IBackwardsAttributeCompatMobEffect {
    public SoulSearEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
    }

    @Override
    public void clientTick(LivingEntity entity, MobEffectInstance instance) {
        entity.level().addParticle(SarparticleRegistry.SOULFIRE_PARTICLE.get(), entity.getRandomX(.4f), entity.getRandomY(), entity.getRandomZ(.4f), 0, 0, 0);
    }

    @Override
    public void applyEffectTick(@NotNull LivingEntity pLivingEntity, int pAmplifier) {
        if (pAmplifier > 2) {
            pLivingEntity.removeEffect(SarpMobEffectRegistry.SOUL_SEAR.get());
            pLivingEntity.addEffect(new MobEffectInstance(SarpMobEffectRegistry.SOUL_SEAR.get(), 6*20, 2, false, false, false));
        }
    }
}
