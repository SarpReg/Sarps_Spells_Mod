package net.sarpreg.sarpsspells.entity.spells.echo_shard;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.util.RaycastBuilder;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.entity.mobs.wizards.IMerchantWizard;
import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.registries.EntityRegistry;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.sarpreg.sarpsspells.entity.spells.sunlight_needle.SunlightNeedle;
import net.sarpreg.sarpsspells.registries.SarpEntityRegistry;
import net.sarpreg.sarpsspells.registries.SarpySoundRegistry;
import net.sarpreg.sarpsspells.registries.SarpySpellRegistry;
import net.sarpreg.sarpsspells.spells.sculk.EchoShardSpell;
import net.sarpreg.sarpsspells.util.DelayedActionHandler;
import org.joml.Vector3f;

import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

public class EchoShardProjectile extends AbstractMagicProjectile {

    private Vec3 lastNewMotion;
    private final int DELAY_TICKS = 20;

    public EchoShardProjectile(EntityType<? extends EchoShardProjectile> entityType, Level level) {
        super(entityType, level);
        //this.setNoGravity(true);
    }

    public EchoShardProjectile(Level levelIn, LivingEntity shooter) {
        this(SarpEntityRegistry.ECHO_SHARD_PROJECTILE.get(), levelIn);
        setOwner(shooter);
    }

    @Override
    protected void onHitBlock(BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        new DelayedActionHandler().scheduleAction(DELAY_TICKS - 8, () -> delayIndicatorParticle(blockHitResult.getLocation().x(), blockHitResult.getLocation().y(), blockHitResult.getLocation().z()));
        new DelayedActionHandler().scheduleAction(DELAY_TICKS, () -> delayedExplosion(blockHitResult.getLocation(), damage, SarpySpellRegistry.ECHO_SHARD_SPELL.get().getDamageSource(this, getOwner())));
        discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        DamageSources.applyDamage(entityHitResult.getEntity(), getDamage(), SarpySpellRegistry.ECHO_SHARD_SPELL.get().getDamageSource(this, getOwner()));
        new DelayedActionHandler().scheduleAction(DELAY_TICKS - 8, () -> delayIndicatorParticle(entityHitResult.getLocation().x(), entityHitResult.getLocation().y(), entityHitResult.getLocation().z()));
        new DelayedActionHandler().scheduleAction(DELAY_TICKS, () -> delayedExplosion(entityHitResult.getLocation(), damage, SarpySpellRegistry.ECHO_SHARD_SPELL.get().getDamageSource(this, getOwner())));

        discard();
    }

    @Override
    public void trailParticles() {
        for (int i = 0; i < 1; i++) {
            double speed = .05;
            double dx = Utils.random.nextDouble() * 2 * speed - speed;
            double dy = Utils.random.nextDouble() * 2 * speed - speed;
            double dz = Utils.random.nextDouble() * 2 * speed - speed;
            level().addParticle(ParticleTypes.SCULK_SOUL, this.getX() + dx, this.getY() + dy, this.getZ() + dz, dx, dy, dz);
        }
    }

    @Override
    public void impactParticles(double x, double y, double z) {
        MagicManager.spawnParticles(level(), ParticleTypes.SCULK_SOUL, x, y, z, 15, .1, .1, .1, .1, true);
    }

    public void delayIndicatorParticle(double x, double y, double z) {
        if (!level().isClientSide()) {
            MagicManager.spawnParticles(level(), ParticleTypes.SONIC_BOOM, x, y, z, 1, 0, 0, 0, 0, false);
        }
    }

    @Override
    public float getSpeed() {
        return 1.4f;
    }

    @Override
    public Optional<Supplier<SoundEvent>> getImpactSound() {
        return Optional.of(SarpySoundRegistry.ECHO_SHARD_LAND);
    }

    public void delayedExplosion(Vec3 result, float damage, DamageSource damageSource) {
        if (!level().isClientSide()) {
            level().getEntities(this, this.getBoundingBox().inflate(2, 2, 2), (target) -> !DamageSources.isFriendlyFireBetween(target, this) && Utils.hasLineOfSight(level(), this, target, true)).forEach(target -> {
                if (target instanceof LivingEntity livingEntity && livingEntity.distanceToSqr(this) < 2 * 2) {
                    Vec3 dest = livingEntity.getBoundingBox().getCenter();
                    MagicManager.spawnParticles(level(), ParticleTypes.SCULK_SOUL, result.x, result.y, result.z, 15, .1, .1, .1, .1, true);
                    DamageSources.applyDamage(target, damage, damageSource);
                }
            });
            level().playSound(null, this.blockPosition(), SarpySoundRegistry.ECHO_SHARD_ECHO.get(), SoundSource.NEUTRAL, 1f, 1f);
            impactParticles(result.x(), result.y(), result.z());
            MagicManager.spawnParticles(level(), new BlastwaveParticleOptions(new Vector3f(0.082f, 0.392f, 0.435f), 2), result.x, result.y + .15f, result.z, 1, 0, 0, 0, 0, true);
        }
    }

    @Override
    protected void handleCursorHoming() {
        var cursorHoming = isCursorHoming();
        if (!cursorHoming) {
            return;
        }
        float maxRange = 48;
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
        homeTowards(target, 0.15f);
    }

    @Override
    protected Vec3 homeTowards(Vec3 target, float strength) {
        if (lastNewMotion == null) {lastNewMotion = this.getDeltaMovement();}
        var speed = lastNewMotion.length();
        var currentMotion = this.getDeltaMovement().normalize();
        var wantedMotion = target.subtract(this.position()).normalize();
        var newMotion = Utils.slerp(strength, currentMotion, wantedMotion).scale(speed);
        lastNewMotion = newMotion;
        this.setDeltaMovement(newMotion.offsetRandom(RandomSource.create(), .15f));
        return newMotion.offsetRandom(RandomSource.create(), .15f);
    }

}
