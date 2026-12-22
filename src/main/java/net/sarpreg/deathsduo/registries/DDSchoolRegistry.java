package net.sarpreg.deathsduo.registries;

import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.SchoolType;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sarpreg.deathsduo.DeathsDuoReworkMod;
import net.sarpreg.deathsduo.damage.DDDamageTypes;
import net.sarpreg.deathsduo.util.DDModTags;

import javax.annotation.Nullable;
import java.util.List;

public class DDSchoolRegistry extends SchoolRegistry {
    private static final DeferredRegister<SchoolType> AAS_SCHOOLS = DeferredRegister.create(SCHOOL_REGISTRY_KEY, DeathsDuoReworkMod.MODID);

    public static void register(IEventBus eventBus)
    {
        AAS_SCHOOLS.register(eventBus);
    }

    private static RegistryObject<SchoolType> registerSchool(SchoolType schoolType) {
        return AAS_SCHOOLS.register(schoolType.getId().getPath(), () -> schoolType);
    }

    public static SchoolType getSchool(ResourceLocation resourceLocation) {
        return REGISTRY.get().getValue(resourceLocation);
    }
    /*public static final ResourceKey<Registry<SchoolType>> SCHOOL_REGISTRY_KEY = ResourceKey.createRegistryKey(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "schools"));
    private static final DeferredRegister<SchoolType> SARP_SCHOOLS = DeferredRegister.create(SCHOOL_REGISTRY_KEY, SarpsSpellsMod.MODID);
    //public static final Supplier<IForgeRegistry<SchoolType>> REGISTRY = SARP_SCHOOLS.makeRegistry(() -> new RegistryBuilder<SchoolType>().disableSaving().disableOverrides());

    /**
     * Register registry objects
     * /
    public static void register(IEventBus eventBus) {
        SARP_SCHOOLS.register(eventBus);
    }

    private static RegistryObject<SchoolType> registerSchool(SchoolType schoolType) {
        return SARP_SCHOOLS.register(schoolType.getId().getPath(), () -> schoolType);
    }

    public static SchoolType getSchool(ResourceLocation resourceLocation) {
        return REGISTRY.get().getValue(resourceLocation);
    }
    */

    public static final ResourceLocation DEATH_RESOURCE = DeathsDuoReworkMod.id("sculk");


    public static final RegistryObject<SchoolType> DEATH = registerSchool(new SchoolType(
            DEATH_RESOURCE,
            DDModTags.DEATH_FOCUS,
            Component.translatable("school.sarps_spells.death").withStyle(Style.EMPTY.withColor(0x330206)),
            DDAttributeRegistry.DEATH_SPELL_POWER,
            DDAttributeRegistry.DEATH_MAGIC_RESIST,
            SoundRegistry.EVOCATION_CAST,
            DDDamageTypes.DEATH_MAGIC,
            false,
            false
    ));

    @Nullable
    public static SchoolType getSchoolFromFocus(ItemStack focusStack) {
        for (SchoolType school : REGISTRY.get()) {
            if (school.isFocus(focusStack)) {
                return school;
            }
        }
        return null;
    }

    public static List<SchoolType> getSchoolsFromFocus(ItemStack focusStack) {
        return REGISTRY.get().getValues().stream().filter(school -> school.isFocus(focusStack)).toList();
    }


}
