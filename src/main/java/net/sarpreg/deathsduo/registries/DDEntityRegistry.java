package net.sarpreg.deathsduo.registries;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import io.redspace.ironsspellbooks.entity.mobs.wizards.cultist.CultistEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sarpreg.deathsduo.DeathsDuoReworkMod;
import net.sarpreg.deathsduo.entity.mobs.ofydd.OfyddEntity;
import net.sarpreg.deathsduo.entity.mobs.sior.SiorEntity;


public class DDEntityRegistry {
    private static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, DeathsDuoReworkMod.MODID);

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }

    public static final RegistryObject<EntityType<OfyddEntity>> OFYDD =
            ENTITIES.register("ofydd", () -> EntityType.Builder.of(OfyddEntity::new, MobCategory.MONSTER)
                    .sized(.75f, 2.2f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(DeathsDuoReworkMod.MODID, "ofydd").toString()));

    public static final RegistryObject<EntityType<SiorEntity>> SIOR =
            ENTITIES.register("sior", () -> EntityType.Builder.of(SiorEntity::new, MobCategory.MONSTER)
                    .sized(1f, 3.4f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(DeathsDuoReworkMod.MODID, "sior").toString()));
}

