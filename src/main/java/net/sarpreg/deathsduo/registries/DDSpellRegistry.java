package net.sarpreg.deathsduo.registries;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.sarpreg.deathsduo.DeathsDuoReworkMod;

import java.util.function.Supplier;

public class DDSpellRegistry {
    public static final DeferredRegister<AbstractSpell> SPELLS = DeferredRegister.create(SpellRegistry.SPELL_REGISTRY_KEY, DeathsDuoReworkMod.MODID);

    public static Supplier<AbstractSpell> registerSpell(AbstractSpell spell) {
        return SPELLS.register(spell.getSpellName(), () -> spell);
    }

    public static void register(IEventBus eventBus) {
        SPELLS.register(eventBus);
    }

    // SPELL REGISTRY BELOW
    //public static final Supplier<AbstractSpell> SOULSPEAR_SPELL = registerSpell(new SoulspearSpell());

    // ASH OF WAR REGISTRY BELOW

    //public static final Supplier<AbstractSpell> LIONS_CLAW_COMBAT_ART = registerSpell(new LionsClawCombatArt());
    //public static final Supplier<AbstractSpell> NIHIL_COMBAT_ART = registerSpell(new NihilCombatArt());
}
