package net.sarpreg.sarpsspells.spells.blood;

import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.api.spells.CastType;
import io.redspace.ironsspellbooks.api.spells.SpellRarity;
import io.redspace.ironsspellbooks.api.util.CameraShakeData;
import io.redspace.ironsspellbooks.api.util.CameraShakeManager;
import io.redspace.ironsspellbooks.api.util.RaycastBuilder;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.capabilities.magic.TargetEntityCastData;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.util.SarparticleHelper;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;
import java.util.Optional;

public class BloodExplosionSpell extends AbstractSpell {
    private final ResourceLocation spellId = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "blood_explosion");

    @Override
    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(
                Component.translatable("ui.irons_spellbooks.damage", getDamage(spellLevel, caster), 1)
        );
    }

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.EPIC)
            .setSchoolResource(SchoolRegistry.BLOOD_RESOURCE)
            .setMaxLevel(3)
            .setCooldownSeconds(90)
            .build();

    public BloodExplosionSpell() {
        this.manaCostPerLevel = 30;
        this.baseSpellPower = 15;
        this.spellPowerPerLevel = 1;
        this.castTime = 40;
        this.baseManaCost = 120;
    }

    @Override
    public CastType getCastType() {
        return CastType.LONG;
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
    public Optional<SoundEvent> getCastStartSound() {
        return Optional.empty();
    }

    @Override
    public Optional<SoundEvent> getCastFinishSound() {
        return Optional.empty();
    }

    @Override
    public boolean checkPreCastConditions(Level level, int spellLevel, LivingEntity entity, MagicData playerMagicData) {
        return Utils.preCastTargetHelper(level, entity, playerMagicData, this, 32, .35f);
    }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData) {

        if (playerMagicData.getAdditionalCastData() instanceof TargetEntityCastData castTargetingData) {
            LivingEntity target = castTargetingData.getTarget((ServerLevel) level);

            if (target != null) {

                double x = target.getX();
                double y = target.getY();
                double z = target.getZ();

                DamageSources.applyDamage(target, getDamage(spellLevel, entity), getDamageSource(entity));

                MagicManager.spawnParticles(level, SarparticleHelper.BLOOD_FOG, x, y + 0.5f, z, 25, 0, 0, 0, .5, false);
                MagicManager.spawnParticles(level, new BlastwaveParticleOptions(new Vector3f(0.4f, 0f, 0f), 4 * 1.02f), target.getX(), target.getY() + .15f, target.getZ(), 1, 0, 0, 0, 0, true);
                MagicManager.spawnParticles(level, ParticleHelper.BLOOD, target.getX(), target.getY() + 1, target.getZ(), 180, .25, .25, .25, 0.7f + 4 * .1f, false);
                CameraShakeManager.addCameraShake(new CameraShakeData(level, 30, target.position(), 4));

                Vec3 start = entity.getBoundingBox().getCenter();
                level.getEntities(target, target.getBoundingBox().inflate(4, 4, 4), (target2) -> !DamageSources.isFriendlyFireBetween(target2, target) && Utils.hasLineOfSight(level, target, target2, true)).forEach(target2 -> {
                    if (target2 instanceof LivingEntity livingEntity && canHit(target, target2) && (target2 != entity) && livingEntity.distanceToSqr(target) < 4 * 4) {
                        Vec3 dest = livingEntity.getBoundingBox().getCenter();

                        MagicManager.spawnParticles(level, ParticleHelper.BLOOD, livingEntity.getX(), livingEntity.getY() + livingEntity.getBbHeight() / 2, livingEntity.getZ(), 40, livingEntity.getBbWidth() / 3, livingEntity.getBbHeight() / 3, livingEntity.getBbWidth() / 3, 0.1, false);
                        DamageSources.applyDamage(target2, getDamage(spellLevel, entity) / 2, getDamageSource(entity));
                    }
                });
            }
        }

        super.onCast(level, spellLevel, entity, castSource, playerMagicData);
    }

    private boolean canHit(Entity owner, Entity target) {
        return target != owner && target.isAlive() && target.isPickable() && !target.isSpectator();
    }

    @Nullable
    private LivingEntity findTarget(LivingEntity caster) {
        var target = RaycastBuilder.begin(caster.level(), caster)
                .range(32)
                .checkForBlocks(true)
                .bbInflation(0.35f)
                .build();
        if (target instanceof EntityHitResult entityHit && entityHit.getEntity() instanceof LivingEntity livingTarget) {
            return livingTarget;
        } else {
            return caster;
        }
    }

    public float getDamage(int spellLevel, LivingEntity caster) {
        return 10 + (getSpellPower(spellLevel, caster) * .4f);
    }

}