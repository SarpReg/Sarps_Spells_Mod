package net.sarpreg.sarpsspells.damage;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;
import net.sarpreg.sarpsspells.SarpsSpellsMod;

public class AASDamageTypes {
    public static ResourceKey<DamageType> register(String name) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, name));
    }

    public static final ResourceKey<DamageType> SCULK_MAGIC = register("sculk_magic");

    public static void bootstrap(BootstapContext<DamageType> context) {
        context.register(SCULK_MAGIC, new DamageType(SCULK_MAGIC.location().getPath(), DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER, 0f));
    }
}
