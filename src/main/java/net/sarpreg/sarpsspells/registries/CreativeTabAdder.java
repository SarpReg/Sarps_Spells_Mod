package net.sarpreg.sarpsspells.registries;

import io.redspace.ironsspellbooks.registries.CreativeTabRegistry;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.item.CreativeModeTabs;

@Mod.EventBusSubscriber(modid = "sarps_spells", bus = Mod.EventBusSubscriber.Bus.MOD)
public class CreativeTabAdder {

    @SubscribeEvent
    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        // Check if the event matches the existing tab you want to target
        if (event.getTabKey() == CreativeTabRegistry.MATERIALS_TAB.getKey()) {
            // Add your custom item to the tab

            event.accept(SarpItemRegistry.SCULK_KNIGHT_SPAWN_EGG.get());
            event.accept(SarpItemRegistry.SCULK_UPGRADE_ORB.get());
            event.accept(SarpItemRegistry.SCULK_RUNE.get());
        }

        if (event.getTabKey() == CreativeTabRegistry.EQUIPMENT_TAB.getKey()) {
            // Add your custom item to the tab
            event.accept(SarpItemRegistry.SCULK_FLAMBERGE.get());
            event.accept(SarpItemRegistry.SCULK_SPELL_BOOK.get());
            event.accept(SarpItemRegistry.SCULK_MAGE_HELMET.get());
            event.accept(SarpItemRegistry.SCULK_MAGE_CHESTPLATE.get());
            event.accept(SarpItemRegistry.SCULK_MAGE_LEGGINGS.get());
            event.accept(SarpItemRegistry.SCULK_MAGE_BOOTS.get());
        }
    }
}