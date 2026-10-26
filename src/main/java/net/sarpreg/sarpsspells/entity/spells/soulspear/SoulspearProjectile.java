package net.sarpreg.sarpsspells.entity.spells.soulspear;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.util.RaycastBuilder;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import io.redspace.ironsspellbooks.registries.EntityRegistry;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.registries.SarpEntityRegistry;
import net.sarpreg.sarpsspells.registries.SarpMobEffectRegistry;
import net.sarpreg.sarpsspells.registries.SarparticleRegistry;
import net.sarpreg.sarpsspells.registries.SarpySpellRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

public class SoulspearProjectile extends AbstractMagicProjectile {

    @Override
    public void trailParticles() {
        Vec3 vec3 = this.position().subtract(getDeltaMovement());
        if (tickCount % 3 == 0) {
            level().addParticle(SarparticleRegistry.BRIGHTSOUL_PARTICLE.get(), vec3.x, vec3.y, vec3.z, 0, 0, 0);
        } else {
            level().addParticle(SarparticleRegistry.SOULFIRE_PARTICLE.get(), vec3.x, vec3.y, vec3.z, 0, 0, 0);
        }
    }

    @Override
    public void impactParticles(double x, double y, double z) {
        MagicManager.spawnParticles(level(), SarparticleRegistry.BRIGHTSOUL_PARTICLE.get(), x, y, z, 45, .1, .1, .1, .2, true);
        MagicManager.spawnParticles(level(), SarparticleRegistry.SOULFIRE_PARTICLE.get(), x, y, z, 45, .1, .1, .1, .1, false);
    }

    @Override
    public float getSpeed() {
        return 2f;
    }

    @Override
    public Optional<Supplier<SoundEvent>> getImpactSound() {
        return Optional.empty();
    }

    public SoulspearProjectile(EntityType<? extends Projectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.setNoGravity(false);
    }

    public SoulspearProjectile(Level levelIn, LivingEntity shooter) {
        this(SarpEntityRegistry.SOULSPEAR.get(), levelIn);
        setOwner(shooter);
    }

    @Override
    protected void onHitBlock(BlockHitResult pResult) {

    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult entityHitResult) {
        Entity entity = entityHitResult.getEntity();
        DamageSources.applyDamage(entityHitResult.getEntity(), damage, SarpySpellRegistry.SOULSPEAR_SPELL.get().getDamageSource(this, getOwner()));
        if (entity instanceof LivingEntity entity1) {
            if (entity1.hasEffect(SarpMobEffectRegistry.SOUL_SEAR.get())) {
                int newAmp = Math.min(2, Objects.requireNonNull(entity1.getEffect(SarpMobEffectRegistry.SOUL_SEAR.get())).getAmplifier() + 1);
                entity1.addEffect(new MobEffectInstance(SarpMobEffectRegistry.SOUL_SEAR.get(), 6 * 20, newAmp, false, false, false));
            } else {
                entity1.addEffect(new MobEffectInstance(SarpMobEffectRegistry.SOUL_SEAR.get(), 6 * 20, 0, false, false, false));
            }
        }
    }

    @Override
    protected void onHit(@NotNull HitResult pResult) {
        //irons_spellbooks.LOGGER.debug("Boom");

        if (!level().isClientSide) {
            this.playSound(SoundEvents.WARDEN_SONIC_BOOM, 3, .65f);
//            irons_spellbooks.LOGGER.debug("{}",pos);
//            //Beam
//            for (int i = 0; i < 40; i++) {
//                Vec3 randomVec = new Vec3(
//                        Utils.random.nextDouble() * .25 - .125,
//                        Utils.random.nextDouble() * .25 - .125,
//                        Utils.random.nextDouble() * .25 - .125
//                );
//                //level.addParticle(ParticleHelper.ELECTRICITY, pos.x + randomVec.x, pos.y + randomVec.y + i * .25, pos.z + randomVec.z, randomVec.x * .2, randomVec.y * .2, randomVec.z * .2);
//                level.addParticle(ParticleHelper.ELECTRICITY, pos.x, pos.y, pos.z, 0,0,0);
//            }
        }
        super.onHit(pResult);
        this.discardHelper(pResult);
    }

    @Override
    protected void handleCursorHoming() {
        var cursorHoming = isCursorHoming();
        if (!cursorHoming) {
            return;
        }
        float maxRange = 120;
        var owner = getOwner();
        if (owner == null || position().distanceToSqr(owner.position()) > maxRange * maxRange) {
            setCursorHoming(false);
            return;
        }
        Vec3 start = owner.getEyePosition();
        Vec3 end = start.add(owner.getForward().scale(maxRange));
        HitResult hitresult = RaycastBuilder.begin(level(), owner)
                .start(start)
                .end(end)
                .checkForBlocks(true)
                .bbInflation(0.5f)
                .filter(entity -> Utils.canHitWithRaycast(entity) && !DamageSources.isFriendlyFireBetween(entity, owner))
                .build();
        Vec3 target = hitresult instanceof EntityHitResult entityHit ? entityHit.getEntity().getBoundingBox().getCenter() : hitresult.getLocation();
        homeTowards(target, 0.4f);
    }

    public int getAge() {
        return tickCount;
    }
}
