package net.sarpreg.sarpsspells;

import com.mojang.logging.LogUtils;
import io.redspace.ironsspellbooks.api.config.SpellConfigManager;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.sarpreg.sarpsspells.config.SarpSpellConfigManager;
import net.sarpreg.sarpsspells.entity.spells.sculk_tendril.SculkTendrilRenderer;
import net.sarpreg.sarpsspells.registries.*;
import net.sarpreg.sarpsspells.setup.SModSetup;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(net.sarpreg.sarpsspells.SarpsSpellsMod.MODID)
public class SarpsSpellsMod
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "sarps_spells";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public SarpsSpellsMod(FMLJavaModLoadingContext context)
    {
        SModSetup.setup();
        IEventBus modEventBus = context.getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(SarpUpgradeOrbTypeRegistry::registerDatapackRegistries);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        SarpySpellRegistry.register(modEventBus);
        SarpMobEffectRegistry.register(modEventBus);
        SarpttributeRegistry.register(modEventBus);
        SarpySchoolRegistry.register(modEventBus);
        SarpEntityRegistry.register(modEventBus);
        SarpItemRegistry.register(modEventBus);
        SarparticleRegistry.register(modEventBus);
        SarpySoundRegistry.register(modEventBus);

        MinecraftForge.EVENT_BUS.addListener(this::addServerDataListeners);


        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
    }

    public void addServerDataListeners(AddReloadListenerEvent event) {
        SarpSpellConfigManager.INSTANCE = new SarpSpellConfigManager();
        event.addListener(SarpSpellConfigManager.INSTANCE);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            EntityRenderers.register(SarpEntityRegistry.SCULK_TENDRIL.get(), SculkTendrilRenderer::new);
        }
    }

    public static ResourceLocation id(@NotNull String path) {
        return ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, path);
    }
}
