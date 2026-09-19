package net.sarpreg.sarpsspells.registries;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.entity.spells.sculk_tendril.SculkTendril;
import net.sarpreg.sarpsspells.entity.spells.sunlight_lance.SunlightLanceProjectile;
import net.sarpreg.sarpsspells.entity.spells.sunlight_needle.SunlightNeedle;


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
}

