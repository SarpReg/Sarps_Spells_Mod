package net.sarpreg.sarpsspells.event;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.entity.mobs.SummonedWarden;
import net.sarpreg.sarpsspells.entity.mobs.sculk_knight.SculkKnightEntity;
import net.sarpreg.sarpsspells.entity.spells.sculk_soul.SculkSoulEntity;
import net.sarpreg.sarpsspells.entity.spells.sculk_tendril.SculkTendril;
import net.sarpreg.sarpsspells.registries.SarpEntityRegistry;

@Mod.EventBusSubscriber(modid = SarpsSpellsMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(SarpEntityRegistry.SCULK_TENDRIL.get(), SculkTendril.createAttributes().build());
        event.put(SarpEntityRegistry.SUMMONED_WARDEN.get(), SummonedWarden.createAttributes().build());
        event.put(SarpEntityRegistry.SCULK_SOUL.get(), SculkSoulEntity.prepareAttributes().build());
        event.put(SarpEntityRegistry.SCULK_KNIGHT.get(), SculkKnightEntity.prepareAttributes().build());
    }
}
