package net.sarpreg.sarpsspells.registries;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sarpreg.sarpsspells.SarpsSpellsMod;


public class SarpySoundRegistry {
    private static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, SarpsSpellsMod.MODID);

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }

    public static RegistryObject<SoundEvent> SUNLIGHT_LANCE_CAST = registerSoundEvent("sunlight_lance_cast");
    public static RegistryObject<SoundEvent> SUNLIGHT_LANCE_STRIKE = registerSoundEvent("sunlight_lance_strike");
    public static RegistryObject<SoundEvent> SUNLIGHT_LANCE_LAUNCH = registerSoundEvent("sunlight_lance_launch");
    public static RegistryObject<SoundEvent> LAW_OF_CAUSALITY_PREPARE = registerSoundEvent("law_of_causality_prepare");
    public static RegistryObject<SoundEvent> LAW_OF_CAUSALITY_CAST = registerSoundEvent("law_of_causality_cast");
    public static RegistryObject<SoundEvent> SUNLIGHT_NEEDLE_CAST = registerSoundEvent("sunlight_needle_cast");
    public static RegistryObject<SoundEvent> SUNLIGHT_NEEDLE_STRIKE = registerSoundEvent("sunlight_needle_strike");


    private static RegistryObject<SoundEvent> registerSoundEvent(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, name)));
    }
}
