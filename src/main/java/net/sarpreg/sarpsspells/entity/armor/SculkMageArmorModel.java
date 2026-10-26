package net.sarpreg.sarpsspells.entity.armor;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import io.redspace.ironsspellbooks.item.armor.CryomancerArmorItem;
import net.minecraft.resources.ResourceLocation;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.item.armor.SculkMageArmorItem;
import software.bernie.geckolib.model.DefaultedItemGeoModel;

public class SculkMageArmorModel extends DefaultedItemGeoModel<SculkMageArmorItem> {

    public SculkMageArmorModel() {
        super(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, ""));
    }

    @Override
    public ResourceLocation getModelResource(SculkMageArmorItem object) {
        return ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "geo/sculk_mage_armor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(SculkMageArmorItem object) {
        return ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "textures/armor/sculk_mage_armor.png");
    }

    @Override
    public ResourceLocation getAnimationResource(SculkMageArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "animations/sculk_mage_armor.animation.json");
    }
}