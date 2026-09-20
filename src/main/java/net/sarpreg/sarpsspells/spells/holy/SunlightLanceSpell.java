package net.sarpreg.sarpsspells.spells.holy;

import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.*;
import io.redspace.ironsspellbooks.api.util.AnimationHolder;
import io.redspace.ironsspellbooks.api.util.RaycastBuilder;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.entity.spells.blood_needle.BloodNeedle;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.entity.spells.sunlight_lance.SunlightLanceProjectile;
import net.sarpreg.sarpsspells.entity.spells.sunlight_needle.SunlightNeedle;
import net.sarpreg.sarpsspells.particle.AirBlastwaveParticleOptions;
import net.sarpreg.sarpsspells.registries.SarpMobEffectRegistry;
import net.sarpreg.sarpsspells.registries.SarpySoundRegistry;
import net.sarpreg.sarpsspells.util.SarparticleHelper;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class SunlightLanceSpell extends AbstractSpell {
    private final ResourceLocation spellId = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sunlight_lance");

    @Override
    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(
                Component.translatable("ui.irons_spellbooks.damage", Utils.stringTruncation(getSpellPower(spellLevel, caster), 1)),
                Component.translatable("ui.irons_spellbooks.radius", "5")
        );
    }

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.RARE)
            .setSchoolResource(SchoolRegistry.HOLY_RESOURCE)
            .setMaxLevel(5)
            .setCooldownSeconds(13)
            .build();

    public SunlightLanceSpell() {
        this.manaCostPerLevel = 20;
        this.baseSpellPower = 5;
        this.spellPowerPerLevel = 1;
        this.castTime = 30;
        this.baseManaCost = 100;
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
        return Optional.of(SarpySoundRegistry.SUNLIGHT_LANCE_CAST.get());
    }

    @Override
    public void onServerPreCast(Level level, int spellLevel, LivingEntity entity, @Nullable MagicData playerMagicData) {

        double x = entity.getX();
        double y = entity.getY();
        double z = entity.getZ();

        MagicManager.spawnParticles(level, SarparticleHelper.SUNSPARK, x, y + 1, z, 15, 0, 0, 0, .5, false);

        super.onServerPreCast(level, spellLevel, entity, playerMagicData);
    }

    @Override
    public Optional<SoundEvent> getCastFinishSound() {
        return Optional.of(SarpySoundRegistry.SUNLIGHT_LANCE_LAUNCH.get());
    }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData) {

        double x = entity.getX();
        double y = entity.getY();
        double z = entity.getZ();

        MagicManager.spawnParticles(level, SarparticleHelper.SUNSPARK, x, y + 1, z, 25, 0, .1, 0, 2, true);
        MagicManager.spawnParticles(level, SarparticleHelper.SUNSPARK, x, y + 1, z, 25, 0, .1, 0, .5, false);
        MagicManager.spawnParticles(level, new BlastwaveParticleOptions(SchoolRegistry.HOLY.get().getTargetingColor(), 1.5f),
                x, y, z, 1, 0, 0, 0, 0, true);

        SunlightLanceProjectile lance = new SunlightLanceProjectile(level, entity, getSpellPower(spellLevel, entity));
        lance.setPos(entity.position().add(0, entity.getEyeHeight(), 0).add(entity.getForward()));
        lance.shoot(entity.getLookAngle());
        lance.setDamage(getSpellPower(spellLevel, entity));
        level.addFreshEntity(lance);

        var raycast = RaycastBuilder.begin(level, entity)
                .range(32)
                .checkForBlocks(true)
                .build();
        int numberOfNeedles = Math.max((2 * spellLevel) - 4, 0);
        if (numberOfNeedles > 0) {
            for (int i = 0; i < numberOfNeedles; i++) {
                SunlightNeedle needle = new SunlightNeedle(level, entity);
                int rotation = (360 / numberOfNeedles) / 2 * i - ((360 / numberOfNeedles) / 4) + 390 - (numberOfNeedles * 15);
                if (numberOfNeedles == 4) {
                    rotation -= 15;
                }
                needle.setDamage(getSpellPower(spellLevel, entity) / 4);
                needle.setZRot(rotation);
                Vec3 spawn = entity.getEyePosition().add(new Vec3(0, 3.5, 0).zRot(rotation * Mth.DEG_TO_RAD).xRot(-entity.getXRot() * Mth.DEG_TO_RAD).yRot(-entity.getYRot() * Mth.DEG_TO_RAD));
                needle.moveTo(spawn);
                needle.shoot(entity.getLookAngle());
                level.addFreshEntity(needle);
            }
        }

        super.onCast(level, spellLevel, entity, castSource, playerMagicData);

    }

    @Override
    public AnimationHolder getCastStartAnimation() {
        return SpellAnimations.ANIMATION_CHARGED_CAST;
    }
}
