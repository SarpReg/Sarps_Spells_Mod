package net.sarpreg.sarpsspells.spells.sculk;

import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.spells.*;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.damage.SpellDamageSource;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.entity.spells.echo_shard.EchoShardProjectile;
import net.sarpreg.sarpsspells.registries.SarpySchoolRegistry;
import net.sarpreg.sarpsspells.registries.SarpySoundRegistry;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.Random;

public class EchoShotgunSpell extends AbstractSpell {
    private final ResourceLocation spellId = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "echo_shard_burst");

    @Override
    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(
                Component.translatable("ui.irons_spellbooks.damage", Utils.stringTruncation(getDamage(spellLevel, caster), 2)),
                Component.translatable("ui.irons_spellbooks.projectile_count", 2 * spellLevel + 1)
                );
    }

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.COMMON)
            .setSchoolResource(SarpySchoolRegistry.SCULK_RESOURCE)
            .setMaxLevel(5)
            .setCooldownSeconds(12)
            .build();

    public EchoShotgunSpell() {
        this.manaCostPerLevel = 2;
        this.baseSpellPower = 9;
        this.spellPowerPerLevel = 1;
        this.castTime = 10;
        this.baseManaCost = 10;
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
    public SchoolType getSchoolType() {
        return SarpySchoolRegistry.SCULK.get();
    }

    @Override
    public Optional<SoundEvent> getCastFinishSound() {
        return Optional.of(SarpySoundRegistry.ECHO_SHARD_SHOOT.get());
    }

    @Override
    public ResourceLocation getSpellResource() {
        return spellId;
    }

    @Override
    public void onCast(Level world, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData) {
        EchoShardProjectile mainicicle = new EchoShardProjectile(world, entity);
        mainicicle.setPos(entity.position().add(0, entity.getEyeHeight() - mainicicle.getBoundingBox().getYsize() * .5f, 0));
        mainicicle.shoot(entity.getLookAngle());
        mainicicle.setDamage(getDamage(spellLevel, entity));
        //mainicicle.setNoGravity(true);
        world.addFreshEntity(mainicicle);
        for (int i = 0; i < 2 * spellLevel; i++) {
            EchoShardProjectile icicle = new EchoShardProjectile(world, entity);
            icicle.setPos(entity.position().add(0, entity.getEyeHeight() - icicle.getBoundingBox().getYsize() * .5f, 0));
            icicle.shoot(entity.getLookAngle().offsetRandom(RandomSource.create(), 0.45f));
            icicle.setDamage(getDamage(spellLevel, entity));
            //icicle.setCursorHoming(true);
            //icicle.setNoGravity(true);
            world.addFreshEntity(icicle);
        }
        super.onCast(world, spellLevel, entity, castSource, playerMagicData);
    }

    private float getDamage(int spellLevel, LivingEntity entity) {
        return getSpellPower(spellLevel, entity) * .5f;
    }

    @Override
    public SpellDamageSource getDamageSource(@Nullable Entity projectile, Entity attacker) {
        return super.getDamageSource(projectile, attacker);
    }
}
