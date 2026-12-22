package net.sarpreg.deathsduo.entity.mobs.sior;

import io.redspace.ironsspellbooks.entity.mobs.abstract_spell_casting_mob.AbstractSpellCastingMob;
import io.redspace.ironsspellbooks.entity.mobs.abstract_spell_casting_mob.AbstractSpellCastingMobModel;
import net.minecraft.resources.ResourceLocation;
import net.sarpreg.deathsduo.DeathsDuoReworkMod;

public class SiorModel extends AbstractSpellCastingMobModel {
    public static final ResourceLocation MODEL = ResourceLocation.fromNamespaceAndPath(DeathsDuoReworkMod.MODID, "geo/entity/sior.geo.json");
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(DeathsDuoReworkMod.MODID, "textures/entity/sior.png");

    @Override
    public ResourceLocation getTextureResource(AbstractSpellCastingMob object) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getModelResource(AbstractSpellCastingMob object) {
        return MODEL;
    }

}