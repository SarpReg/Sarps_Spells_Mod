package net.sarpreg.sarpsspells.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import io.redspace.ironsspellbooks.entity.mobs.abstract_spell_casting_mob.AbstractSpellCastingMob;
import io.redspace.ironsspellbooks.player.ClientMagicData;
import io.redspace.ironsspellbooks.util.DefaultBipedBoneIdents;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.sarpreg.sarpsspells.entity.spells.soulspear.SoulspearRenderer;
import net.sarpreg.sarpsspells.entity.spells.sound_blade.SoundBladeRenderer;
import net.sarpreg.sarpsspells.entity.spells.sunlight_lance.SunlightLanceRenderer;
import net.sarpreg.sarpsspells.registries.SarpySpellRegistry;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
import software.bernie.geckolib.util.RenderUtils;

public class SChargeSpellLayer {
    public static class Vanilla<T extends LivingEntity, M extends HumanoidModel<T>> extends RenderLayer<T, M> {

        public Vanilla(RenderLayerParent<T, M> pRenderer) {
            super(pRenderer);
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource bufferSource, int pPackedLight, T entity, float pLimbSwing, float pLimbSwingAmount, float pPartialTick, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
            var syncedSpellData = ClientMagicData.getSyncedSpellData(entity);
            if (!syncedSpellData.isCasting()) {
                return;
            }
            var spellId = syncedSpellData.getCastingSpellId();
            poseStack.pushPose();
            this.getParentModel().translateToHand(HumanoidArm.RIGHT, poseStack);
            handleRender(poseStack, bufferSource, pPackedLight, entity, spellId, false);
            poseStack.popPose();
        }
    }

    private static <T extends LivingEntity> void handleRender(PoseStack poseStack, MultiBufferSource bufferSource, int pPackedLight, T entity, String spellId, boolean offhand) {
        /*if (spellId.equals(SarpySpellRegistry.SOUND_STAB_SPELL.get().getSpellId())) {
            poseStack.translate((double) ((float) (offhand ? -1 : 1) / 32.0F) - .125, .5, 0);
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            SoundBladeRenderer.renderModel(poseStack, bufferSource, 0);
        } else*/ if (spellId.equals(SarpySpellRegistry.SUNLIGHT_LANCE_SPELL.get().getSpellId())) {
            poseStack.translate((double) ((float) (offhand ? -1 : 1) / 32.0F) - .125, .5, 0);
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            SunlightLanceRenderer.renderModel(poseStack, bufferSource, entity.tickCount);
        } else if (spellId.equals(SarpySpellRegistry.SOULSPEAR_SPELL.get().getSpellId())) {
            poseStack.translate((double) ((float) (offhand ? -1 : 1) / 32.0F) - .125, .5, 0);
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            SoulspearRenderer.renderModel(poseStack, bufferSource, entity.tickCount / 8);
        }
    }

    public static class Geo extends GeoRenderLayer<AbstractSpellCastingMob> {
        public Geo(GeoEntityRenderer<AbstractSpellCastingMob> entityRenderer) {
            super(entityRenderer);
        }

        @Override
        public void render(PoseStack poseStack, AbstractSpellCastingMob entity, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
            var syncedSpellData = ClientMagicData.getSyncedSpellData(entity);
            var spellId = syncedSpellData.getCastingSpellId();
            var hand = bakedModel.getBone(DefaultBipedBoneIdents.RIGHT_HAND_BONE_IDENT).get();
            var arm = bakedModel.getBone("right_arm").get();
            poseStack.pushPose();
            RenderUtils.translateToPivotPoint(poseStack, arm);
            RenderUtils.rotateMatrixAroundBone(poseStack, arm);
            RenderUtils.translateAwayFromPivotPoint(poseStack, arm);

//            RenderUtils.translateToPivotPoint(poseStack, hand);
//            RenderUtils.rotateMatrixAroundBone(poseStack, hand);
//            RenderUtils.translateAwayFromPivotPoint(poseStack, hand);
            poseStack.translate(-(arm.getPivotX() - hand.getPivotX()) / 16f, (arm.getPivotY() - hand.getPivotY()) / 16f, (arm.getPivotZ() - hand.getPivotZ()) / 16f);

            handleRender(poseStack, bufferSource, packedLight, entity, spellId, false);

            poseStack.popPose();
        }
    }
}
