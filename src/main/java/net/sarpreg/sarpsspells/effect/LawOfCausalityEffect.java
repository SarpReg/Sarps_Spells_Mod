package net.sarpreg.sarpsspells.effect;

import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.damage.SpellDamageSource;
import io.redspace.ironsspellbooks.effect.ISyncedMobEffect;
import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.particle.SparkParticleOptions;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.sound.SoundEvent;
import net.sarpreg.sarpsspells.registries.SarpMobEffectRegistry;
import net.sarpreg.sarpsspells.registries.SarpySoundRegistry;
import net.sarpreg.sarpsspells.registries.SarpySpellRegistry;
import net.sarpreg.sarpsspells.spells.holy.LawOfCausalitySpell;
import net.sarpreg.sarpsspells.util.SarparticleHelper;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public class LawOfCausalityEffect extends MagicMobEffect implements ISyncedMobEffect {

    public LawOfCausalityEffect(MobEffectCategory mobEffectCategory, int color) {
        super(mobEffectCategory, color);
    }

    public static void ProcessHit(LivingEntity entity) {
        MobEffectInstance previous = entity.getEffect(SarpMobEffectRegistry.LAW_OF_CAUSALITY.get());
        if (previous != null) {
            if (previous.getAmplifier() <= 3) {
                entity.addEffect(new MobEffectInstance(SarpMobEffectRegistry.LAW_OF_CAUSALITY.get(), previous.getDuration(),
                        previous.getAmplifier() + 1, previous.isAmbient(), previous.isVisible(), previous.showIcon()));
            } else {
                // TODO: blow the fuck up

                float damage = (float) damageFor(entity);
                entity.level().getEntities(entity, entity.getBoundingBox().inflate(6, 6, 6), (target) -> !DamageSources.isFriendlyFireBetween(target, entity) && Utils.hasLineOfSight(entity.level(), entity, target, true)).forEach(target -> {
                    if (target instanceof LivingEntity livingEntity && canHit(entity, target) && livingEntity.distanceToSqr(entity) < 6 * 6) {
                        Vec3 dest = livingEntity.getBoundingBox().getCenter();

                        SpellDamageSource dmgSrc = SpellDamageSource.source(target, entity, SarpySpellRegistry.LAW_OF_CAUSALITY_SPELL.get());

                        MagicManager.spawnParticles(entity.level(), ParticleHelper.CLEANSE_PARTICLE, livingEntity.getX(), livingEntity.getY() + livingEntity.getBbHeight() / 2, livingEntity.getZ(), 40, livingEntity.getBbWidth() / 3, livingEntity.getBbHeight() / 3, livingEntity.getBbWidth() / 3, 0.1, false);
                        MagicManager.spawnParticles(entity.level(), SarparticleHelper.SUNSPARK, livingEntity.getX(), livingEntity.getY() + livingEntity.getBbHeight() / 2, livingEntity.getZ(), 5, livingEntity.getBbWidth() / 3, livingEntity.getBbHeight() / 3, livingEntity.getBbWidth() / 3, 0.1, false);
                        DamageSources.applyDamage(target, damage, dmgSrc);
                    }
                });

                entity.level().playSound(entity, BlockPos.containing(entity.getPosition(0)), SoundRegistry.FIERY_EXPLOSION.get(), SoundSource.AMBIENT, 3, 1);
                MagicManager.spawnParticles(entity.level(), SarparticleHelper.SUNSPARK, entity.getX(), entity.getY() + 1, entity.getZ(), 25, 0, .1, 0, 2, true);
                MagicManager.spawnParticles(entity.level(), SarparticleHelper.SUNSPARK, entity.getX(), entity.getY() + 1, entity.getZ(), 25, 0, .1, 0, .5, false);

                entity.removeEffect(SarpMobEffectRegistry.LAW_OF_CAUSALITY.get());
            }
        }
    }

    @Override
    public void applyEffectTick(LivingEntity livingEntity, int amplifier) {
        var level = livingEntity.level();
        if (level.isClientSide) {
            return;
        }
        List<Entity> list = level.getEntities(livingEntity, livingEntity.getBoundingBox().inflate(.25, .5, .25));
        boolean hit = false;
        if (!hit &&
                (!level.noCollision(livingEntity.getBoundingBox().move(livingEntity.getDeltaMovement()).move(livingEntity.getDeltaMovement().normalize().scale(0.1)).deflate(0.1)))) {
            hit = true;
        }
        if (hit) {
            var x = livingEntity.getX();
            var y = livingEntity.getY();
            var z = livingEntity.getZ();

            for (int i = 0; i < 2; i++) {
                Vec3 random = Utils.getRandomVec3(.2);
                level.addParticle(new SparkParticleOptions(new Vector3f(.85f, .85f, .85f)), livingEntity.getRandomX(0.75), y + Utils.getRandomScaled(0.75), livingEntity.getRandomZ(0.75), random.x, random.y, random.z);
            }

            MagicManager.spawnParticles(level, ParticleTypes.POOF, x, y, z, 30, 0, 0, 0, 1, false);
            //MagicManager.spawnParticles(level, ParticleHelper.FOG_CAMPFIRE_SMOKE, x, y, z, 2, .08, .08, .08, 0.3, false);
            MagicManager.spawnParticles(level, new BlastwaveParticleOptions(new Vector3f(.85f, .85f, .85f), 3), x, y + .15f, z, 1, 0, 0, 0, 0, true);
            level.playSound(null, x, y, z, SoundEvents.GENERIC_EXPLODE, livingEntity.getSoundSource(), 2, 0.8f);
            livingEntity.removeEffect(this);
        }
    }

    @Override
    public void clientTick(LivingEntity livingEntity, MobEffectInstance instance) {
        MagicManager.spawnParticles(livingEntity.level(), SarparticleHelper.SUNSPARK, livingEntity.getRandomX(.4f), livingEntity.getRandomY(), livingEntity.getRandomZ(.4f), 2, 0, .1f, 0, .5, false);
    }

    public static double damageFor(@Nullable Entity entity) {
        return 12.0;
    }

    private static boolean canHit(Entity owner, Entity target) {
        return target != owner && target.isAlive() && target.isPickable() && !target.isSpectator();
    }
}
