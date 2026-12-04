package net.sarpreg.sarpsspells.registries;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import io.redspace.ironsspellbooks.entity.spells.fire_arrow.FireArrowProjectile;
import io.redspace.ironsspellbooks.entity.spells.shield.ShieldEntity;
import io.redspace.ironsspellbooks.entity.spells.wall_of_fire.WallOfFireEntity;
import io.redspace.ironsspellbooks.entity.spells.wisp.WispEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.entity.mobs.SummonedWarden;
import net.sarpreg.sarpsspells.entity.mobs.sculk_knight.SculkKnightEntity;
import net.sarpreg.sarpsspells.entity.spells.angelic_arrow.AngelicArrowProjectile;
import net.sarpreg.sarpsspells.entity.spells.angelic_arrow.AngelicArrowRenderer;
import net.sarpreg.sarpsspells.entity.spells.defend_shield.DefendShieldEntity;
import net.sarpreg.sarpsspells.entity.spells.echo_shard.EchoShardProjectile;
import net.sarpreg.sarpsspells.entity.spells.sculk_mass.FieldOfDarkness;
import net.sarpreg.sarpsspells.entity.spells.sculk_mass.SculkMass;
import net.sarpreg.sarpsspells.entity.spells.sculk_soul.SculkSoulEntity;
import net.sarpreg.sarpsspells.entity.spells.sculk_spike.SculkSpikeEntity;
import net.sarpreg.sarpsspells.entity.spells.sculk_tendril.SculkTendril;
import net.sarpreg.sarpsspells.entity.spells.soulspear.SoulspearProjectile;
import net.sarpreg.sarpsspells.entity.spells.sunlight_lance.SunlightLanceProjectile;
import net.sarpreg.sarpsspells.entity.spells.sunlight_needle.SunlightNeedle;
import net.sarpreg.sarpsspells.entity.spells.zoltraak.ZoltraakVisualEntity;


public class SarpEntityRegistry {
    private static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, SarpsSpellsMod.MODID);

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }

    public static final RegistryObject<EntityType<SunlightLanceProjectile>> SUNLIGHT_LANCE_PROJECTILE =
            ENTITIES.register("sunlight_lance", () -> EntityType.Builder.<SunlightLanceProjectile>of(SunlightLanceProjectile::new, MobCategory.MISC)
                    .sized(1.25f, 1.25f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sunlight_lance").toString()));

    public static final RegistryObject<EntityType<SunlightNeedle>> SUNLIGHT_NEEDLE =
            ENTITIES.register("sunlight_needle", () -> EntityType.Builder.<SunlightNeedle>of(SunlightNeedle::new, MobCategory.MISC)
                    .sized(.5f, .5f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sunlight_needle").toString()));

    public static final RegistryObject<EntityType<SculkTendril>> SCULK_TENDRIL =
            ENTITIES.register("sculk_tendril", () -> EntityType.Builder.<SculkTendril>of(SculkTendril::new, MobCategory.MISC)
                    .sized(1f, 1.8f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sculk_tendril").toString()));

    public static final RegistryObject<EntityType<SculkSpikeEntity>> SCULK_SPIKE =
            ENTITIES.register("sculk_spike", () -> EntityType.Builder.<SculkSpikeEntity>of(SculkSpikeEntity::new, MobCategory.MISC)
                    .sized(2f, 2f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sculk_spike").toString()));

    public static final RegistryObject<EntityType<SculkMass>> SCULK_MASS =
            ENTITIES.register("sculk_mass", () -> EntityType.Builder.<SculkMass>of(SculkMass::new, MobCategory.MISC)
                    .sized(1f, 1.2f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sculk_mass").toString()));

    public static final RegistryObject<EntityType<FieldOfDarkness>> DARK_FIELD =
            ENTITIES.register("dark_field", () -> EntityType.Builder.<FieldOfDarkness>of(FieldOfDarkness::new, MobCategory.MISC)
                    .sized(4f, 1.2f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "dark_field").toString()));

    public static final RegistryObject<EntityType<ZoltraakVisualEntity>> ZOLTRAAK =
            ENTITIES.register("zoltraak", () -> EntityType.Builder.<ZoltraakVisualEntity>of(ZoltraakVisualEntity::new, MobCategory.MISC)
                    .sized(4f, 1.2f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "zoltraak").toString()));

    public static final RegistryObject<EntityType<EchoShardProjectile>> ECHO_SHARD_PROJECTILE =
            ENTITIES.register("echo_shard", () -> EntityType.Builder.<EchoShardProjectile>of(EchoShardProjectile::new, MobCategory.MISC)
                    .sized(.5f, .5f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "echo_shard").toString()));

    public static final RegistryObject<EntityType<SummonedWarden>> SUMMONED_WARDEN =
            ENTITIES.register("summoned_warden", () -> EntityType.Builder.<SummonedWarden>of(SummonedWarden::new, MobCategory.MISC)
                    .sized(.9f, 2.9f)
                    .clientTrackingRange(64)
                    .fireImmune()
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "summoned_warden").toString()));

    public static final RegistryObject<EntityType<SculkSoulEntity>> SCULK_SOUL =
            ENTITIES.register("sculk_soul", () -> EntityType.Builder.<SculkSoulEntity>of(SculkSoulEntity::new, MobCategory.MISC)
                    .sized(.5f, .5f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sculk_soul").toString()));

    public static final RegistryObject<EntityType<SoulspearProjectile>> SOULSPEAR =
            ENTITIES.register("soulspear", () -> EntityType.Builder.<SoulspearProjectile>of(SoulspearProjectile::new, MobCategory.MISC)
                    .sized(1.25f, 1.25f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "soulspear").toString()));

    public static final RegistryObject<EntityType<DefendShieldEntity>> DEFEND_SHIELD_ENTITY =
            ENTITIES.register("defend_shield", () -> EntityType.Builder.<DefendShieldEntity>of(DefendShieldEntity::new, MobCategory.MISC)
                    .sized(1f, 1f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "defend_shield").toString()));

    public static final RegistryObject<EntityType<SculkKnightEntity>> SCULK_KNIGHT =
            ENTITIES.register("sculk_knight", () -> EntityType.Builder.<SculkKnightEntity>of(SculkKnightEntity::new, MobCategory.MONSTER)
                    .sized(.85f, 2.7f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sculk_knight").toString()));

    public static final RegistryObject<EntityType<AngelicArrowProjectile>> ANGELIC_ARROW_PROJECTILE =
            ENTITIES.register("angelic_arrow", () -> EntityType.Builder.<AngelicArrowProjectile>of(AngelicArrowProjectile::new, MobCategory.MISC)
                    .sized(.8f, .8f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "angelic_arrow").toString()));

}

