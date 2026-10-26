package net.sarpreg.sarpsspells.item.armor;

import io.redspace.ironsspellbooks.entity.armor.CryomancerArmorModel;
import io.redspace.ironsspellbooks.entity.armor.GenericCustomArmorRenderer;
import io.redspace.ironsspellbooks.item.armor.ExtendedArmorMaterials;
import io.redspace.ironsspellbooks.item.armor.ImbuableChestplateArmorItem;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.sarpreg.sarpsspells.entity.armor.SculkMageArmorModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class SculkMageArmorItem extends ImbuableChestplateArmorItem {
    public SculkMageArmorItem(Type slot, Properties settings) {
        super(SarpExtendedArmorMaterials.SCULK_MAGE, slot, settings);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public GeoArmorRenderer<?> supplyRenderer() {
        return new GenericCustomArmorRenderer<>(new SculkMageArmorModel());
    }
}
