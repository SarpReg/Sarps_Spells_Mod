package net.sarpreg.deathsduo.event;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.sarpreg.deathsduo.DeathsDuoReworkMod;
import net.sarpreg.deathsduo.registries.DDEntityRegistry;

@Mod.EventBusSubscriber(modid = DeathsDuoReworkMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
    }
}
