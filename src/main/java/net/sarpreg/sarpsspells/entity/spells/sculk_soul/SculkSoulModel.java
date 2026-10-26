package net.sarpreg.sarpsspells.entity.spells.sculk_soul;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import net.minecraft.resources.ResourceLocation;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import software.bernie.geckolib.model.GeoModel;

public class SculkSoulModel extends GeoModel<SculkSoulEntity> {
    public static final ResourceLocation modelResource = ResourceLocation.fromNamespaceAndPath(IronsSpellbooks.MODID, "geo/wisp.geo.json");
    public static final ResourceLocation textureResource = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "textures/entity/sculk_soul.png");
    public static final ResourceLocation animationResource = ResourceLocation.fromNamespaceAndPath(IronsSpellbooks.MODID, "animations/wisp.animation.json");


    @Override
    public ResourceLocation getModelResource(SculkSoulEntity object) {
        return modelResource;
    }

    @Override
    public ResourceLocation getTextureResource(SculkSoulEntity object) {
        return textureResource;
    }

    @Override
    public ResourceLocation getAnimationResource(SculkSoulEntity animatable) {
        return animationResource;
    }
}
