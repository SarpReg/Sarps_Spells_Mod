package net.sarpreg.sarpsspells.effect;

import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.datagen.DamageTypeTagGenerator;
import io.redspace.ironsspellbooks.effect.CustomDescriptionMobEffect;
import io.redspace.ironsspellbooks.effect.ISyncedMobEffect;
import io.redspace.ironsspellbooks.entity.spells.wisp.WispEntity;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.entity.spells.sculk_soul.SculkSoulEntity;
import net.sarpreg.sarpsspells.registries.SarpMobEffectRegistry;
import net.sarpreg.sarpsspells.registries.SarparticleRegistry;
import net.sarpreg.sarpsspells.registries.SarpySpellRegistry;
import net.sarpreg.sarpsspells.spells.sculk.BarrierOfSoulsSpell;

public class BarrierOfSoulsEffect extends CustomDescriptionMobEffect implements ISyncedMobEffect {
    public BarrierOfSoulsEffect(MobEffectCategory mobEffectCategory, int color) {
        super(mobEffectCategory, color);
    }

    @Override
    public Component getDescriptionLine(MobEffectInstance instance) {
        int amp = instance.getAmplifier() + 1;
        return Component.translatable("tooltip.sarps_spells.barrier_of_souls_description").withStyle(ChatFormatting.BLUE);
    }

    @Override
    public void onEffectAdded(LivingEntity pLivingEntity, int pAmplifier) {
        super.onEffectAdded(pLivingEntity, pAmplifier);
    }

    public static boolean doEffect(LivingEntity livingEntity, DamageSource damageSource) {
        if (livingEntity.level().isClientSide
                || damageSource.is(DamageTypeTags.IS_FALL)
                || damageSource.is(DamageTypeTags.BYPASSES_INVULNERABILITY)
                || damageSource.is(DamageTypeTagGenerator.BYPASS_EVASION)) {
            return false;
        }

        var level = livingEntity.level();

        int amp = livingEntity.getEffect(SarpMobEffectRegistry.BARRIER_OF_SOULS.get()).getAmplifier();

        if (!livingEntity.level().isClientSide) {
            if (damageSource.getEntity() instanceof LivingEntity) {
                SculkSoulEntity wispEntity = new SculkSoulEntity(level, livingEntity, SarpySpellRegistry.BARRIER_OF_SOULS_SPELL.get().getSpellPower(amp, livingEntity));
                wispEntity.setTarget((LivingEntity) damageSource.getEntity());
                wispEntity.setPos(Utils.getPositionFromEntityLookDirection(livingEntity, 2).subtract(0, .2, 0));
                level.addFreshEntity(wispEntity);
            }
        }

        var data = MagicData.getPlayerMagicData(livingEntity).getSyncedData();
        data.subtractEvasionHit();
        if (amp == 0) {
            livingEntity.removeEffect(SarpMobEffectRegistry.BARRIER_OF_SOULS.get());
        } else {
            int dur = livingEntity.getEffect(SarpMobEffectRegistry.BARRIER_OF_SOULS.get()).getDuration();
            livingEntity.removeEffect(SarpMobEffectRegistry.BARRIER_OF_SOULS.get());
            livingEntity.addEffect(new MobEffectInstance(SarpMobEffectRegistry.BARRIER_OF_SOULS.get(),
                    dur, amp - 1, false, false, true));
        }

        particleCloud(livingEntity);
        level.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), SoundEvents.SCULK_SENSOR_HIT, SoundSource.PLAYERS, 1.0F, 1.0F);
        return true;
    }

    @Override
    public void clientTick(LivingEntity livingEntity, MobEffectInstance instance) {
        //livingEntity.level().addParticle(SarparticleRegistry.BRIGHTSOUL_PARTICLE.get(), livingEntity.getRandomX(.4f), livingEntity.getRandomY(), livingEntity.getRandomZ(.4f), 0, 0, 0);
    }


    private static void particleCloud(LivingEntity entity) {
        Vec3 pos = entity.position().add(0, entity.getBbHeight() / 2, 0);
        MagicManager.spawnParticles(entity.level(), SarparticleRegistry.BRIGHTSOUL_PARTICLE.get(), pos.x, pos.y, pos.z, 70, entity.getBbWidth() / 4, entity.getBbHeight() / 5, entity.getBbWidth() / 4, .035, false);
    }

}