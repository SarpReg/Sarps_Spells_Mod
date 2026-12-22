package net.sarpreg.deathsduo.registries;

import io.redspace.ironsspellbooks.api.attribute.MagicPercentAttribute;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.sarpreg.deathsduo.DeathsDuoReworkMod;


@Mod.EventBusSubscriber(modid = DeathsDuoReworkMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DDAttributeRegistry {

    private static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(ForgeRegistries.ATTRIBUTES, DeathsDuoReworkMod.MODID);

    public static void register(IEventBus eventBus) {
        ATTRIBUTES.register(eventBus);
    }

    public static final RegistryObject<Attribute> DEATH_MAGIC_RESIST = newResistanceAttribute("death");
    public static final RegistryObject<Attribute> COMBATART_MAGIC_RESIST = newResistanceAttribute("combatart");

    public static final RegistryObject<Attribute> DEATH_SPELL_POWER = newPowerAttribute("death");
    public static final RegistryObject<Attribute> COMBATART_SPELL_POWER = newPowerAttribute("combatart");

    @SubscribeEvent
    public static void modifyEntityAttributes(EntityAttributeModificationEvent e) {
        e.getTypes().forEach(entity -> ATTRIBUTES.getEntries().forEach(attribute -> e.add(entity, attribute.get())));
    }

    private static RegistryObject<Attribute> newResistanceAttribute(String id) {
        return (RegistryObject<Attribute>) ATTRIBUTES.register(id + "_magic_resist", () -> (new MagicPercentAttribute("attribute.sarps_spells." + id + "_magic_resist", 1.0D, -100, 100).setSyncable(true)));
    }

    private static RegistryObject<Attribute> newPowerAttribute(String id) {
        return ATTRIBUTES.register(id + "_spell_power", () -> (new MagicPercentAttribute("attribute.sarps_spells." + id + "_spell_power", 1.0D, -100, 100).setSyncable(true)));
    }
}
