package net.sarpreg.sarpsspells.entity.spells.sculk_mass;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.capabilities.magic.TargetEntityCastData;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import io.redspace.ironsspellbooks.entity.spells.snowball.FrostField;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.registries.EntityRegistry;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.entity.spells.sculk_spike.SculkSpikeEntity;
import net.sarpreg.sarpsspells.entity.spells.sculk_tendril.SculkTendril;
import net.sarpreg.sarpsspells.registries.SarpEntityRegistry;
import net.sarpreg.sarpsspells.registries.SarpySchoolRegistry;
import net.sarpreg.sarpsspells.registries.SarpySoundRegistry;
import net.sarpreg.sarpsspells.registries.SarpySpellRegistry;
import net.sarpreg.sarpsspells.util.DelayedActionHandler;
import net.sarpreg.sarpsspells.util.SarparticleHelper;

import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

public class SculkMass extends AbstractMagicProjectile {
    public SculkMass(EntityType<? extends Projectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public SculkMass(Level level, LivingEntity shooter) {
        this(SarpEntityRegistry.SCULK_MASS.get(), level);
        setOwner(shooter);
    }

    int rendLevel;
    int rendDuration;
    private final int DELAY_TICKS = 20;

    public int getRendLevel() {
        return rendLevel;
    }

    public void setRendLevel(int rendLevel) {
        this.rendLevel = rendLevel;
    }

    public int getRendDuration() {
        return rendDuration;
    }

    public void setRendDuration(int rendDuration) {
        this.rendDuration = rendDuration;
    }

    @Override
    public void trailParticles() {
        Vec3 vec3 = this.position().subtract(getDeltaMovement().scale(2));
        level().addParticle(SarparticleHelper.SCULK_PARTICLE, vec3.x, vec3.y, vec3.z, 0, 0, 0);
        level().addParticle(ParticleTypes.SCULK_SOUL, vec3.x, vec3.y, vec3.z, 0, 0, 0);
    }

    @Override
    public void impactParticles(double x, double y, double z) {
        MagicManager.spawnParticles(level(), SarparticleHelper.SCULK_PARTICLE, x, y, z, 55, .08, .08, .08, 0.3, true);
        MagicManager.spawnParticles(level(), ParticleTypes.SCULK_SOUL, x, y, z, 25, .08, .08, .08, 0.3, false);
    }

    @Override
    public float getSpeed() {
        return 1;
    }

    @Override
    protected void onHit(HitResult hitresult) {
        super.onHit(hitresult);
        createDarkField(Utils.moveToRelativeGroundLevel(level(), hitresult.getLocation(), 2));
        float explosionRadius = getExplosionRadius();
        var entities = level().getEntities(this, this.getBoundingBox().inflate(explosionRadius));
        for (Entity entity : entities) {
            double distance = entity.distanceToSqr(hitresult.getLocation());
            if (entity instanceof LivingEntity livingEntity && distance < explosionRadius * explosionRadius && canHitEntity(entity) && !DamageSources.isFriendlyFireBetween(getOwner(), entity)) {
                if (Utils.hasLineOfSight(level(), hitresult.getLocation(), entity.position().add(0, entity.getEyeHeight() * .5f, 0), true)) {
//                    double p = (1 - Math.pow(Math.sqrt(distance) / (explosionRadius), 3));
//                    entity.setTicksFrozen(entity.getTicksFrozen() + (int) (entity.getTicksRequiredToFreeze() * 2 * p));
                    livingEntity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, (int) getDamage()));
                    DamageSources.applyDamage(entity, damage, SarpySpellRegistry.MASS_OF_SCULK_SPELL.get().getDamageSource(this, getOwner()));
                }
            }
        }
        this.discardHelper(hitresult);

        new DelayedActionHandler().scheduleAction(DELAY_TICKS, () -> summonSpikes(Utils.moveToRelativeGroundLevel(level(), hitresult.getLocation(), 2)));
    }

    public void summonSpikes(Vec3 location) {
        if (!level().isClientSide) {
            MagicManager.spawnParticles(level(), SarparticleHelper.SCULK_PARTICLE, location.x(), location.y(), location.z(), 55, 0.1, .2, 0.1, 0.2, true);
            MagicManager.spawnParticles(level(), ParticleTypes.SCULK_SOUL, location.x(), location.y(), location.z(), 25, 0.1, .2, 0.1, 0.2, false);
            //MagicManager.spawnParticles(level(), new BlastwaveParticleOptions(21, 100, 111, 4 * 1.02f), location.x(), location.y(), location.z(), 1, 0, 0, 0, 0, true);

            int rings = 3;
            int count = 8;
            Vec3 center = location;

            for (int r = 0; r < rings; r++) {
                float fangs = count + r * r;
                for (int i = 0; i < fangs; i++) {
                    float scale = rings - r;

                    Vec3 spawn = center.add(new Vec3(0, 0, 1 * (r + 1)).yRot(Mth.DEG_TO_RAD + ((6.281f / fangs) * i)));
                    spawn = Utils.moveToRelativeGroundLevel(level(), spawn, 5);
                    if (!level().getBlockState(BlockPos.containing(spawn).below()).isAir()) {
                        SculkSpikeEntity spike = new SculkSpikeEntity(level(), (LivingEntity) getOwner());
                        if (i % 2 == count % 2) {
                            spike.setSilent(true);
                        }
                        spike.setSpikeSize(scale);
                        spike.moveTo(spawn.add(0, 0, 0));
                        spike.setWaitTime(r * 2);
                        spike.setDamage(damage * 2);
                        spike.setYRot((getOwner().getYRot() - 45 + Utils.random.nextIntBetweenInclusive(-20, 20)));
                        spike.setXRot(Utils.random.nextIntBetweenInclusive(-15, 15));
                        level().addFreshEntity(spike);
                    }
                }
            }

            /*
            Vec3 forward = location.multiply(1, 0, 1).normalize();
            Vec3 start = location.add(forward.scale(1.5));

            float damage = 10;
            float minScale = 1f;
            float maxScale = 3f;
            int count = 5;
            start = Utils.moveToRelativeGroundLevel(level(), start, 1, 3).add(0, 0.1, 0);
            double distance = count;
            float distanceCovered = 0;
            for (int i = 0; i < count; i++) {
                float f = (float) Math.max(i / (float) count, (distanceCovered + 1) / distance);
                float scale = Mth.lerp(f, minScale, maxScale);
                Vec3 spawn = start.add(forward.scale(i));
                var ground = Utils.moveToRelativeGroundLevel(level(), spawn, 8);
                spawn = ground.subtract(spawn).scale(Mth.clamp(i / 3f, 0, 1)).add(spawn);
                boolean isFinalSpike = i == count - 1 || distanceCovered + 1 > distance;
                if (isFinalSpike) {
                    //the final spike does full damage, the small spikes to half damage
                    scale = maxScale * 1.5f;
                }

                distanceCovered += (float) forward.horizontalDistance();
                int delay = i;
                if (level().getBlockState(BlockPos.containing(spawn).below()).isFaceSturdy(level(), BlockPos.containing(spawn).below(), Direction.UP)) {
                    SculkSpikeEntity spike = new SculkSpikeEntity(level(), (LivingEntity) getOwner());
                    if (i % 2 == count % 2) {
                        spike.setSilent(true);
                    }
                    spike.setSpikeSize(scale);
                    spike.moveTo(spawn.add(0, 0, 0));
                    spike.setWaitTime(delay);
                    spike.setDamage(damage * (isFinalSpike ? 1 : 0.5f));
                    spike.setYRot((getOwner().getYRot() - 45 + Utils.random.nextIntBetweenInclusive(-20, 20)));
                    spike.setXRot(Utils.random.nextIntBetweenInclusive(-15, 15));
                    level().addFreshEntity(spike);
                }
                if (isFinalSpike) {
                    break;
                }
            }
            */
        }
    }

    private float get2DAngle(Vec3 a, Vec3 b) {
        return Utils.getAngle(new Vec2((float) a.x, (float) a.z), new Vec2((float) b.x, (float) b.z));
    }

    public void createDarkField(Vec3 location) {
        if (!level().isClientSide) {
            FieldOfDarkness fire = new FieldOfDarkness(level());
            fire.setOwner(getOwner());
            fire.setDuration((int) getDamage() / 2);
            fire.setRadius(getExplosionRadius());
            fire.setCircular();
            fire.moveTo(location);
            level().addFreshEntity(fire);
        }
    }

    @Override
    public Optional<Supplier<SoundEvent>> getImpactSound() {
        return Optional.of(SarpySoundRegistry.SCULK_MASS_LAND);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("DarknessDuration", rendDuration);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.rendDuration = tag.getInt("DarknessDuration");
    }
}
