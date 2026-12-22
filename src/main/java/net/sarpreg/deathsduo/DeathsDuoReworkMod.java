package net.sarpreg.deathsduo;

import com.mojang.logging.LogUtils;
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
import net.sarpreg.deathsduo.config.DDSpellConfigManager;
import net.sarpreg.deathsduo.registries.*;
import net.sarpreg.deathsduo.setup.DDModSetup;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(DeathsDuoReworkMod.MODID)
public class DeathsDuoReworkMod
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "deathsduorework";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public DeathsDuoReworkMod(FMLJavaModLoadingContext context)
    {
        DDModSetup.setup();
        IEventBus modEventBus = context.getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        DDSpellRegistry.register(modEventBus);
        DDMobEffectRegistry.register(modEventBus);
        DDAttributeRegistry.register(modEventBus);
        DDSchoolRegistry.register(modEventBus);
        DDEntityRegistry.register(modEventBus);
        DDItemRegistry.register(modEventBus);
        DDParticleRegistry.register(modEventBus);
        DDSoundRegistry.register(modEventBus);

        MinecraftForge.EVENT_BUS.addListener(this::addServerDataListeners);


        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
    }

    public void addServerDataListeners(AddReloadListenerEvent event) {
        DDSpellConfigManager.INSTANCE = new DDSpellConfigManager();
        event.addListener(DDSpellConfigManager.INSTANCE);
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
        }
    }

    public static ResourceLocation id(@NotNull String path) {
        return ResourceLocation.fromNamespaceAndPath(DeathsDuoReworkMod.MODID, path);
    }
}
