package net.sarpreg.sarpsspells.entity.spells.echo_shard;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.registries.EntityRegistry;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.registries.SarpEntityRegistry;
import net.sarpreg.sarpsspells.registries.SarpySoundRegistry;
import net.sarpreg.sarpsspells.registries.SarpySpellRegistry;
import net.sarpreg.sarpsspells.spells.sculk.EchoShardSpell;
import org.joml.Vector3f;

import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

public class EchoShardProjectile extends AbstractMagicProjectile {

    public EchoShardProjectile(EntityType<? extends EchoShardProjectile> entityType, Level level) {
        super(entityType, level);
        this.setNoGravity(true);
        this.setInfinitePiercing();
    }

    public EchoShardProjectile(Level levelIn, LivingEntity shooter) {
        this(SarpEntityRegistry.ECHO_SHARD_PROJECTILE.get(), levelIn);
        setOwner(shooter);
    }

    @Override
    protected void onHitBlock(BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        ScheduledExecutorService delayedAttack = Executors.newScheduledThreadPool(1);
        delayedAttack.schedule(() -> delayedExplosion(blockHitResult.getLocation(), damage), 1, TimeUnit.SECONDS);
        discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        DamageSources.applyDamage(entityHitResult.getEntity(), getDamage(), SpellRegistry.ICICLE_SPELL.get().getDamageSource(this, getOwner()));
        ScheduledExecutorService delayedAttack = Executors.newScheduledThreadPool(1);
        delayedAttack.schedule(() -> delayedExplosion(entityHitResult.getLocation(), damage), 1, TimeUnit.SECONDS);
        pierceOrDiscard();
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

    @Override
    public float getSpeed() {
        return 1.4f;
    }

    @Override
    public Optional<Supplier<SoundEvent>> getImpactSound() {
        return Optional.of(SarpySoundRegistry.ECHO_SHARD_ECHO);
    }

    public void delayedExplosion(Vec3 result, float damage) {
        level().getEntities(this, this.getBoundingBox().inflate(2, 2, 2), (target) -> !DamageSources.isFriendlyFireBetween(target, this) && Utils.hasLineOfSight(level(), this, target, true)).forEach(target -> {
            if (target instanceof LivingEntity livingEntity && livingEntity.distanceToSqr(this) < 2 * 2) {
                Vec3 dest = livingEntity.getBoundingBox().getCenter();
                MagicManager.spawnParticles(level(), ParticleTypes.SCULK_SOUL, result.x, result.y, result.z, 15, .1, .1, .1, .1, true);
                DamageSources.applyDamage(target, damage, SarpySpellRegistry.ECHO_SHARD_SPELL.get().getDamageSource(this));
            }
        });
        level().playSound(null, this.blockPosition(), SarpySoundRegistry.ECHO_SHARD_ECHO.get(), SoundSource.NEUTRAL, 1f, 1f);
        MagicManager.spawnParticles(level(), new BlastwaveParticleOptions(new Vector3f(0.082f, 0.392f, 0.435f), 2), result.x, result.y + .15f, result.z, 1, 0, 0, 0, 0, true);
    }
}
