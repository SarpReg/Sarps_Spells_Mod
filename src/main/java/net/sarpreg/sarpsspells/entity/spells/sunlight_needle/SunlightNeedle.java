package net.sarpreg.sarpsspells.entity.spells.sunlight_needle;

import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import io.redspace.ironsspellbooks.network.particles.FieryExplosionParticlesPacket;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.registries.EntityRegistry;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.setup.PacketDistributor;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.registries.SarpEntityRegistry;
import net.sarpreg.sarpsspells.registries.SarpySoundRegistry;
import net.sarpreg.sarpsspells.registries.SarpySpellRegistry;
import net.sarpreg.sarpsspells.util.SarparticleHelper;

import java.util.Optional;
import java.util.function.Supplier;

//https://github.com/TobyNguyen710/kyomod/blob/56d3a9dc6b45f7bc5ecdb0d6de9d201cea2603f5/Mod/build/tmp/expandedArchives/forge-1.19.2-43.1.7_mapped_official_1.19.2-sources.jar_b6309abf8a7e6a853ce50598293fb2e7/net/minecraft/world/entity/projectile/ShulkerBullet.java
//https://github.com/maximumpower55/Aura/blob/1.18/src/main/java/me/maximumpower55/aura/entity/SpellProjectileEntity.java
//https://github.com/CammiePone/Arcanus/blob/1.18-dev/src/main/java/dev/cammiescorner/arcanus/common/entities/MagicMissileEntity.java#L51
//https://github.com/maximumpower55/Aura

public class SunlightNeedle extends AbstractMagicProjectile {
    private static final EntityDataAccessor<Float> DATA_Z_ROT = SynchedEntityData.defineId(SunlightNeedle.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> DATA_SCALE = SynchedEntityData.defineId(SunlightNeedle.class, EntityDataSerializers.FLOAT);

    private boolean hit = false;

    public SunlightNeedle(EntityType<? extends SunlightNeedle> entityType, Level level) {
        super(entityType, level);
        this.setNoGravity(true);
    }

    public SunlightNeedle(Level levelIn, LivingEntity shooter) {
        super(SarpEntityRegistry.SUNLIGHT_NEEDLE.get(), levelIn);
        setOwner(shooter);
    }

    public void setZRot(float zRot) {
        if (!level().isClientSide)
            entityData.set(DATA_Z_ROT, zRot);
    }

    public void setScale(float scale) {
        if (!level().isClientSide)
            entityData.set(DATA_SCALE, scale);
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(DATA_Z_ROT, 0f);
        this.entityData.define(DATA_SCALE, 1f);
        super.defineSynchedData();
    }

    public float getZRot() {
        return entityData.get(DATA_Z_ROT);
    }

    public float getScale() {
        return entityData.get(DATA_SCALE);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("zRot", getZRot());
        if (getScale() != 1)
            tag.putFloat("Scale", getScale());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setZRot(tag.getFloat("zRot"));
        if (tag.contains("Scale"))
            setScale(tag.getFloat("Scale"));
    }

    @Override
    protected void onHitEntity(EntityHitResult entityHitResult) {
        //super.onHitEntity(entityHitResult);
        //DamageSources.applyDamage(entityHitResult.getEntity(), getDamage(), SarpySpellRegistry.SUNLIGHT_LANCE_SPELL.get().getDamageSource(this, getOwner()));
    }

    @Override
    protected void onHit(HitResult hitresult) {
        this.discardHelper(hitresult);
        if (!this.level().isClientSide && !hit) {
            hit = true;
            impactParticles(xOld, yOld, zOld);
            float explosionRadius = 2.5f;
            var explosionRadiusSqr = explosionRadius * explosionRadius;
            var entities = level().getEntities(this, this.getBoundingBox().inflate(explosionRadius));
            Vec3 losPoint = Utils.raycastForBlock(level(), this.position(), this.position().add(0, 2, 0), ClipContext.Fluid.NONE).getLocation();
            for (Entity entity : entities) {
                double distanceSqr = entity.distanceToSqr(hitresult.getLocation());
                if (distanceSqr < explosionRadiusSqr && canHitEntity(entity) && Utils.hasLineOfSight(level(), losPoint, entity.getBoundingBox().getCenter(), true)) {
                    DamageSources.applyDamage(entity, this.damage, SarpySpellRegistry.SUNLIGHT_LANCE_SPELL.get().getDamageSource(this, getOwner()));
                }
            }
            this.playSound(SarpySoundRegistry.SUNLIGHT_NEEDLE_STRIKE.get(), 0.7f, .65f);
            MagicManager.spawnParticles(level(), new BlastwaveParticleOptions(SchoolRegistry.HOLY.get().getTargetingColor(), 2.5f),
                    xOld, yOld, zOld, 1, 0, 0, 0, 0, true);
            MagicManager.spawnParticles(level(), ParticleTypes.ELECTRIC_SPARK, xOld, yOld, zOld, 10, 0, 0, 0, 1, false);
        }
        this.discardHelper(hitresult);
        super.onHit(hitresult);
    }

    private static int soundTimestamp;

    @Override
    protected void doImpactSound(Supplier<SoundEvent> sound) {
        if (soundTimestamp != this.tickCount) {
            super.doImpactSound(sound);
            soundTimestamp = this.tickCount;
        }
    }

    @Override
    public void trailParticles() {
        for (int i = 0; i < 2; i++) {
            double speed = .05;
            double dx = Utils.random.nextDouble() * 2 * speed - speed;
            double dy = Utils.random.nextDouble() * 2 * speed - speed;
            double dz = Utils.random.nextDouble() * 2 * speed - speed;
            level().addParticle(SarparticleHelper.SUNSPARK, this.getX() + dx, this.getY() + dy, this.getZ() + dz, dx, dy, dz);
        }
    }

    @Override
    public void impactParticles(double x, double y, double z) {
        MagicManager.spawnParticles(level(), SarparticleHelper.SUNSPARK, x, y, z, 25, 0, .1, 0, 1, true);
    }

    @Override
    public float getSpeed() {
        return 2.5f;
    }

    @Override
    public Optional<Supplier<SoundEvent>> getImpactSound() {
        return Optional.of(SarpySoundRegistry.SUNLIGHT_NEEDLE_STRIKE);
    }
}
