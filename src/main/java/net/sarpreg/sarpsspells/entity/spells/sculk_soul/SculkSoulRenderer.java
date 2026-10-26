package net.sarpreg.sarpsspells.entity.spells.sculk_soul;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class SculkSoulRenderer extends GeoEntityRenderer<SculkSoulEntity> {
    public static final ResourceLocation textureLocation = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "textures/entity/sculk_soul.png");

    public SculkSoulRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new SculkSoulModel());
        this.shadowRadius = 0.3f;
    }

    @Override
    public ResourceLocation getTextureLocation(SculkSoulEntity animatable) {
        return textureLocation;
    }

    @Override
    public RenderType getRenderType(SculkSoulEntity animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.energySwirl(texture, 0, 0);
    }
}
