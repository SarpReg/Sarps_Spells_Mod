package net.sarpreg.sarpsspells.entity.mobs.sculk_knight;

import net.minecraft.resources.ResourceLocation;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import software.bernie.geckolib.model.GeoModel;

public class SculkKnightModel extends GeoModel<SculkKnight> {
    private final ResourceLocation model = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "geo/entity/sculk_knight.geo.json");
    private final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "textures/entity/sculk_knight.png");
    private final ResourceLocation animations = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "animations/entity/sculk_knight.animation.json");

    @Override
    public ResourceLocation getModelResource(SculkKnight animatable) {
        return model;
    }

    @Override
    public ResourceLocation getTextureResource(SculkKnight animatable) {
        return texture;
    }

    @Override
    public ResourceLocation getAnimationResource(SculkKnight animatable) {
        return animations;
    }
}
