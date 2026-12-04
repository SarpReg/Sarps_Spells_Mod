package net.sarpreg.sarpsspells.spells.blood;

import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.*;
import io.redspace.ironsspellbooks.api.util.*;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.damage.SpellDamageSource;
import io.redspace.ironsspellbooks.entity.spells.blood_needle.BloodNeedle;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;

public class SanguineEruptionSpell extends AbstractSpell {
    private final ResourceLocation spellId = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sanguine_eruption");
    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.UNCOMMON)
            .setSchoolResource(SchoolRegistry.BLOOD_RESOURCE)
            .setMaxLevel(10)
            .setCooldownSeconds(10)
            .build();

    @Override
    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(Component.translatable("ui.irons_spellbooks.damage", Utils.stringTruncation(getDamage(spellLevel, caster), 2)),
                Component.translatable("ui.irons_spellbooks.projectile_count", getCount(spellLevel)));
    }

    public SanguineEruptionSpell() {
        this.manaCostPerLevel = 12;
        this.baseSpellPower = 10;
        this.spellPowerPerLevel = 1;
        this.castTime = 120;
        this.baseManaCost = 45;
    }

    @Override
    public int getCastTime(int spellLevel) {
        return castTime + 5 * spellLevel;
    }

    @Override
    public CastType getCastType() {
        return CastType.CONTINUOUS;
    }

    @Override
    public DefaultConfig getDefaultConfig() {
        return defaultConfig;
    }

    @Override
    public ResourceLocation getSpellResource() {
        return spellId;
    }

    @Override
    public void onServerCastTick(Level level, int spellLevel, LivingEntity entity, @Nullable MagicData playerMagicData) {
        if (playerMagicData != null && (playerMagicData.getCastDurationRemaining() + 1) % 3 == 0) {
            for (int i = 0; i < 2; i++) {
                fountain(level, spellLevel, entity);
                fountainSpread(level, spellLevel, entity);
            }
        }

        super.onServerCastTick(level, spellLevel, entity, playerMagicData);
    }

    private void fountain(Level level, int spellLevel, LivingEntity entity) {
        Vec3 rot = new Vec3(0,1,0).offsetRandom(RandomSource.create(), 30f).normalize();
        BloodNeedle needle = new BloodNeedle(level, entity);
        needle.setDamage(getDamage(spellLevel, entity));
        Vec3 spawn = entity.position().add(0, entity.getEyeHeight() - needle.getBoundingBox().getYsize() * .5f, 0);
        needle.moveTo(spawn);
        needle.shoot(new Vec3(rot.x() * 0.1f, new Vec3(0,1,0).offsetRandom(RandomSource.create(), 0.1f).normalize().y() * 0.2f, rot.z() * 0.1f));
        level.addFreshEntity(needle);
    }
    private void fountainSpread(Level level, int spellLevel, LivingEntity entity) {
        Vec3 rot = new Vec3(0,1,0).offsetRandom(RandomSource.create(), 30f).normalize();
        BloodNeedle needle = new BloodNeedle(level, entity);
        needle.setDamage(getDamage(spellLevel, entity));
        Vec3 spawn = entity.position().add(0, entity.getEyeHeight() - needle.getBoundingBox().getYsize() * .5f, 0);
        needle.moveTo(spawn);
        needle.shoot(new Vec3(rot.x() * 0.3f, new Vec3(0,1,0).offsetRandom(RandomSource.create(), 0.1f).normalize().y() * 0.15f, rot.z() * 0.3f));
        level.addFreshEntity(needle);
    }

    /*@Override
    public void onCast(Level world, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData) {
        int count = getCount(spellLevel);
        float damage = getDamage(spellLevel, entity);
        for (int i = 0; i < count; i++) {
            Vec3 rot = new Vec3(0,0,0).offsetRandom(RandomSource.create(), 30f).normalize();
            BloodNeedle needle = new BloodNeedle(world, entity);
            needle.setDamage(damage);
            Vec3 spawn = entity.position().add(0, entity.getEyeHeight() - needle.getBoundingBox().getYsize() * .5f, 0);
            needle.moveTo(spawn);
            needle.shoot(new Vec3(rot.x() * 0.3f, Math.abs(rot.y()) * 0.15, rot.z() * 0.3f));
            world.addFreshEntity(needle);
        }

        float radius = 8;
        Vector3f edge = new Vector3f(0.4f, 0f, 0f);
        //this is immaculately stupid
        MagicManager.spawnParticles(world, new BlastwaveParticleOptions(edge, radius * 1.02f), entity.getX(), entity.getY() + .15f, entity.getZ(), 1, 0, 0, 0, 0, true);
        MagicManager.spawnParticles(world, ParticleHelper.BLOOD, entity.getX(), entity.getY() + 1, entity.getZ(), 180, .25, .25, .25, 0.7f + radius * .1f, false);
        CameraShakeManager.addCameraShake(new CameraShakeData(world, 30, entity.position(), radius * 2));

        Vec3 start = entity.getBoundingBox().getCenter();
        world.getEntities(entity, entity.getBoundingBox().inflate(radius, radius, radius), (target) -> !DamageSources.isFriendlyFireBetween(target, entity) && Utils.hasLineOfSight(world, entity, target, true)).forEach(target -> {
            if (target instanceof LivingEntity livingEntity && canHit(entity, target) && livingEntity.distanceToSqr(entity) < radius * radius) {
                Vec3 dest = livingEntity.getBoundingBox().getCenter();
                MagicManager.spawnParticles(world, ParticleHelper.BLOOD, livingEntity.getX(), livingEntity.getY() + livingEntity.getBbHeight() / 2, livingEntity.getZ(), 40, livingEntity.getBbWidth() / 3, livingEntity.getBbHeight() / 3, livingEntity.getBbWidth() / 3, 0.1, false);
                MagicManager.spawnParticles(world, ParticleHelper.FIRE, livingEntity.getX(), livingEntity.getY() + livingEntity.getBbHeight() / 2, livingEntity.getZ(), 5, livingEntity.getBbWidth() / 3, livingEntity.getBbHeight() / 3, livingEntity.getBbWidth() / 3, 0.1, false);
                DamageSources.applyDamage(target, damage, getDamageSource(entity));
                target.setSecondsOnFire(5);
            }
        });
        float range = 1.7f;
        Vec3 hitLocation = Utils.moveToRelativeGroundLevel(world, Utils.raycastForBlock(world, entity.getEyePosition(), entity.getEyePosition().add(entity.getForward().multiply(range, 0, range)), ClipContext.Fluid.NONE).getLocation(), 3);
        CameraShakeManager.addCameraShake(new CameraShakeData(world, 20 + (int) radius, hitLocation, radius * 2 + 5));
        super.onCast(world, spellLevel, entity, castSource, playerMagicData);
    }*/

    private boolean canHit(Entity owner, Entity target) {
        return target != owner && target.isAlive() && target.isPickable() && !target.isSpectator();
    }

    @Override
    public AnimationHolder getCastStartAnimation() {
        return SpellAnimations.CHARGE_ANIMATION;
    }

    @Override
    public AnimationHolder getCastFinishAnimation() {
        return SpellAnimations.CAST_T_POSE;
    }

    @Override
    public SpellDamageSource getDamageSource(@Nullable Entity projectile, Entity attacker) {
        return super.getDamageSource(projectile, attacker).setLifestealPercent(.25f).setIFrames(0);
    }

    private int getCount(int spellLevel) {
        return 20;
    }

    private float getDamage(int spellLevel, LivingEntity caster) {
        return getSpellPower(spellLevel, caster) * .25f;
    }
}
