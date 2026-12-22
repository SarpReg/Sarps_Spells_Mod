package net.sarpreg.deathsduo.damage;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;
import net.sarpreg.deathsduo.DeathsDuoReworkMod;

public class DDDamageTypes {
    public static ResourceKey<DamageType> register(String name) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(DeathsDuoReworkMod.MODID, name));
    }

    public static final ResourceKey<DamageType> DEATH_MAGIC = register("death_magic");

    public static void bootstrap(BootstapContext<DamageType> context) {
        context.register(DEATH_MAGIC, new DamageType(DEATH_MAGIC.location().getPath(), DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER, 0f));
    }
}
