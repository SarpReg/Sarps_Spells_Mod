package net.sarpreg.sarpsspells.effect;

import io.redspace.ironsspellbooks.api.backwards_compat.IBackwardsAttributeCompatMobEffect;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.effect.ISyncedMobEffect;
import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.registries.SarparticleRegistry;

public class SoulSearEffect extends MobEffect implements ISyncedMobEffect, IBackwardsAttributeCompatMobEffect {
    public SoulSearEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
    }

    @Override
    public void clientTick(LivingEntity entity, MobEffectInstance instance) {
        entity.level().addParticle(SarparticleRegistry.SOULFIRE_PARTICLE.get(), entity.getRandomX(.4f), entity.getRandomY(), entity.getRandomZ(.4f), 0, 0, 0);
    }
}
