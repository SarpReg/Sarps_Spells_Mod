package net.sarpreg.deathsduo.registries;

import io.redspace.ironsspellbooks.registries.CreativeTabRegistry;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "sarps_spells", bus = Mod.EventBusSubscriber.Bus.MOD)
public class CreativeTabAdder {

    @SubscribeEvent
    public static void addCreative(BuildCreativeModeTabContentsEvent event) {

        if (event.getTabKey() == CreativeTabRegistry.MATERIALS_TAB.getKey()) {

        }

        if (event.getTabKey() == CreativeTabRegistry.EQUIPMENT_TAB.getKey()) {

        }
    }
}