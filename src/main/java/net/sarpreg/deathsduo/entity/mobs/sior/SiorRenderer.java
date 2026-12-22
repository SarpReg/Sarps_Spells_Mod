package net.sarpreg.deathsduo.entity.mobs.sior;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.redspace.ironsspellbooks.entity.mobs.abstract_spell_casting_mob.AbstractSpellCastingMob;
import io.redspace.ironsspellbooks.entity.mobs.abstract_spell_casting_mob.AbstractSpellCastingMobRenderer;
import io.redspace.ironsspellbooks.entity.mobs.wizards.fire_boss.FireBossEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.sarpreg.deathsduo.entity.mobs.ofydd.OfyddEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public class SiorRenderer extends AbstractSpellCastingMobRenderer {

    public SiorRenderer(EntityRendererProvider.Context context) {
        super(context, new SiorModel());
    }

    @Override
    public void preRender(PoseStack poseStack, AbstractSpellCastingMob animatable, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
        float scale = animatable instanceof SiorEntity fireBoss ? fireBoss.sca : 1;
        poseStack.scale(scale, scale, scale);
    }
}
