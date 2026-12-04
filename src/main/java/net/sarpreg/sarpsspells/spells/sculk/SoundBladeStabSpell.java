package net.sarpreg.sarpsspells.spells.sculk;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.*;
import io.redspace.ironsspellbooks.api.util.AnimationHolder;
import io.redspace.ironsspellbooks.api.util.CameraShakeData;
import io.redspace.ironsspellbooks.api.util.CameraShakeManager;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.particle.ZapParticleOption;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.registries.SarpySchoolRegistry;
import net.sarpreg.sarpsspells.registries.SarpySoundRegistry;
import net.sarpreg.sarpsspells.util.DelayedActionHandler;
import net.sarpreg.sarpsspells.util.SarpSpellAnims;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class SoundBladeStabSpell extends AbstractSpell {
    private final ResourceLocation spellId = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sound_stab");

    @Override
    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(
                Component.translatable("ui.irons_spellbooks.aoe_damage", Utils.stringTruncation(getDamage(spellLevel, caster) * 0.5f, 2) + ", " + Utils.stringTruncation(getDamage(spellLevel, caster) * 0.6f, 2) + ", " +Utils.stringTruncation(getDamage(spellLevel, caster) * 0.8f, 2)),
                Component.translatable("ui.irons_spellbooks.distance", Utils.stringTruncation(getRadius(spellLevel, caster) * 0.5f, 2) + ", " + Utils.stringTruncation(getRadius(spellLevel, caster) * 0.6f, 2) + ", " + Utils.stringTruncation(getRadius(spellLevel, caster) * 0.8f, 2))
                //Component.translatable("ui.sarps_spells.sonic_stab_radius1", Utils.stringTruncation(getRadius(spellLevel, caster) * 0.5f, 2)),
                //Component.translatable("ui.sarps_spells.sonic_stab_radius2", Utils.stringTruncation(getRadius(spellLevel, caster) * 0.6f, 2)),
                //Component.translatable("ui.sarps_spells.sonic_stab_radius3", Utils.stringTruncation(getRadius(spellLevel, caster) * 0.8f, 2))
        );
    }

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.COMMON)
            .setSchoolResource(SarpySchoolRegistry.SCULK_RESOURCE)
            .setMaxLevel(5)
            .setCooldownSeconds(30)
            .build();

    public SoundBladeStabSpell() {
        this.manaCostPerLevel = 5;
        this.baseSpellPower = 8;
        this.spellPowerPerLevel = 1;
        this.castTime = 30;
        this.baseManaCost = 70;
    }

    @Override
    public CastType getCastType() {
        return CastType.LONG;
    }

    @Override
    public boolean canBeInterrupted(Player player) {
        return false;
    }

    @Override
    public int getEffectiveCastTime(int spellLevel, @Nullable LivingEntity entity) {
        //due to melee animation timing, we do not want cast time attribute to affect this spell
        return getCastTime(spellLevel);
    }

    @Override
    public DefaultConfig getDefaultConfig() {
        return defaultConfig;
    }

    @Override
    public SchoolType getSchoolType() {
        return SarpySchoolRegistry.SCULK.get();
    }

    @Override
    public ResourceLocation getSpellResource() {
        return spellId;
    }

    @Override
    public Optional<SoundEvent> getCastStartSound() {
        return Optional.of(SarpySoundRegistry.SOUND_STAB_PREPARE.get());
    }

    @Override
    public Optional<SoundEvent> getCastFinishSound() {
        return Optional.empty();
    }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData) {
        Vec3 pos = entity.position();
        //MagicManager.spawnParticles(level, ParticleTypes.SONIC_BOOM, pos.x(), pos.y() + entity.getBbHeight() / 2, pos.z(), 10, entity.getBbWidth() / 3, entity.getBbHeight() / 3, entity.getBbWidth() / 3, 0.1, false);
        soundBlast(level, spellLevel, entity, castSource, playerMagicData, getRadius(spellLevel, entity) * 0.5f, pos, 1);

        new DelayedActionHandler().scheduleAction(40, () -> soundBlast(level, spellLevel, entity, castSource, playerMagicData, getRadius(spellLevel, entity) * 0.6f, pos, 2));

        new DelayedActionHandler().scheduleAction(100, () -> soundBlast(level, spellLevel, entity, castSource, playerMagicData, getRadius(spellLevel, entity) * 0.8f, pos, 3));

        super.onCast(level, spellLevel, entity, castSource, playerMagicData);
    }

    private void soundBlast(Level level, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData, float radius, Vec3 pos, int blastCount) {

        if (blastCount == 1) {
            level.playSound(null, new BlockPos(new Vec3i((int) pos.x(), (int) pos.y(), (int) pos.z())), SarpySoundRegistry.SOUND_STAB_BLAST1.get(), SoundSource.NEUTRAL, 2f, 1f);
        } else if (blastCount == 2) {
            level.playSound(null, new BlockPos(new Vec3i((int) pos.x(), (int) pos.y(), (int) pos.z())), SarpySoundRegistry.SOUND_STAB_BLAST2.get(), SoundSource.NEUTRAL, 2f, 1f);
        } else if (blastCount == 3) {
            level.playSound(null, new BlockPos(new Vec3i((int) pos.x(), (int) pos.y(), (int) pos.z())), SarpySoundRegistry.SOUND_STAB_BLAST3.get(), SoundSource.NEUTRAL, 2f, 1f);
        }

        //this is immaculately stupid
        MagicManager.spawnParticles(level, new BlastwaveParticleOptions(new Vector3f(0.082f, 0.392f, 0.435f), radius), pos.x(), pos.y() + .15f, pos.z(), 1, 0, 0, 0, 0, true);
        //MagicManager.spawnParticles(level, new BlastwaveParticleOptions(new Vector3f(0.082f * 0.7f, 0.392f * 0.7f, 0.435f * 0.7f), radius - 1), pos.x(), pos.y() + .149f, pos.z(), 1, 0, 0, 0, 0, true);
        MagicManager.spawnParticles(level, new BlastwaveParticleOptions(new Vector3f(0.082f * 0.5f, 0.392f * 0.5f, 0.435f * 0.5f), radius - 2), pos.x(), pos.y() + .148f, pos.z(), 1, 0, 0, 0, 0, true);
        //MagicManager.spawnParticles(level, new BlastwaveParticleOptions(new Vector3f(0.082f * 0.25f, 0.392f * 0.25f, 0.435f * 0.25f), radius - 3), pos.x(), pos.y() + .147f, pos.z(), 1, 0, 0, 0, 0, true);
        CameraShakeManager.addCameraShake(new CameraShakeData(level, 30, pos, radius * 2));

        AABB soundBB = new AABB(pos, pos);

        float damage = getDamage(spellLevel, entity);
        level.getEntities(entity, soundBB.inflate(radius, radius, radius), (target) -> !DamageSources.isFriendlyFireBetween(target, entity)).forEach(target -> {
            if (target instanceof LivingEntity livingEntity && canHit(entity, target) && livingEntity.distanceToSqr(pos) < radius * radius) {
                Vec3 dest = livingEntity.getBoundingBox().getCenter();
                DamageSources.applyDamage(target, damage * (radius / getRadius(spellLevel, entity)), getDamageSource(entity));
            }
        });
    }

    private boolean canHit(Entity owner, Entity target) {
        return target != owner && target.isAlive() && target.isPickable() && !target.isSpectator();
    }

    public float getRadius(int spellLevel, LivingEntity caster) {
        return 8 + spellLevel;
    }

    public float getDamage(int spellLevel, LivingEntity caster) {
        return 4 + (getSpellPower(spellLevel, caster) * .5f);
    }

    @Override
    public void playSound(Optional<SoundEvent> sound, Entity entity) {
        sound.ifPresent((soundEvent -> entity.playSound(soundEvent, 3.0f, .9f + Utils.random.nextFloat() * .2f)));
    }

    @Override
    public AnimationHolder getCastStartAnimation() {
        return SarpSpellAnims.ANIMATION_SOUND_STAB_PREPARE;
    }

    @Override
    public AnimationHolder getCastFinishAnimation() {
        return SarpSpellAnims.ANIMATION_SOUND_STAB_CAST;
    }
}
