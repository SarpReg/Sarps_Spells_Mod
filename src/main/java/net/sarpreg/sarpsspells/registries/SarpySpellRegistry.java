package net.sarpreg.sarpsspells.registries;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.spells.blood.BloodExplosionSpell;
import net.sarpreg.sarpsspells.spells.blood.SanguineEruptionSpell;
import net.sarpreg.sarpsspells.spells.evocation.GallopSpell;
import net.sarpreg.sarpsspells.spells.evocation.SpectralArrowSpell;
import net.sarpreg.sarpsspells.spells.evocation.UpdraftSpell;
import net.sarpreg.sarpsspells.spells.evocation.ZoltraakSpell;
import net.sarpreg.sarpsspells.spells.holy.*;
import net.sarpreg.sarpsspells.spells.ice.SnowgraveSpell;
import net.sarpreg.sarpsspells.spells.melee.basic.LionsClawCombatArt;
import net.sarpreg.sarpsspells.spells.melee.blood.NihilCombatArt;
import net.sarpreg.sarpsspells.spells.sculk.*;

import java.util.function.Supplier;

public class SarpySpellRegistry {
    public static final DeferredRegister<AbstractSpell> SPELLS = DeferredRegister.create(SpellRegistry.SPELL_REGISTRY_KEY, SarpsSpellsMod.MODID);

    public static Supplier<AbstractSpell> registerSpell(AbstractSpell spell) {
        return SPELLS.register(spell.getSpellName(), () -> spell);
    }

    public static void register(IEventBus eventBus) {
        SPELLS.register(eventBus);
    }

    // SPELL REGISTRY BELOW

    //public static final Supplier<AbstractSpell> LEVITATE_SPELL = registerSpell(new LevitateSpell());
    //public static final Supplier<AbstractSpell> EMERGING_TENTACLES_SPELL = registerSpell(new EmergingTentaclesSpell());
    //public static final Supplier<AbstractSpell> HOLY_DAGGER_RAIN_SPELL = registerSpell(new OldHolyDaggerRainSpell());
    //public static final Supplier<AbstractSpell> DIVINE_MANTLE_SPELL = registerSpell(new DivineMantleSpell());
    //public static final Supplier<AbstractSpell> LASER_EYES_SPELL = registerSpell(new LaserEyesSpell());
    //public static final Supplier<AbstractSpell> SUNBURST_SPELL = registerSpell(new SunburstSpell());
    //public static final Supplier<AbstractSpell> WIDESTARFALL_SPELL = registerSpell(new WideStarfallSpell());
    //public static final Supplier<AbstractSpell> SCULKWARD_SPELL = registerSpell(new SculkWardSpell());
    //public static final Supplier<AbstractSpell> BLOOM_OF_SCULK_SPELL = registerSpell(new BloomOfSculkSpell());

    // BLOOD
    public static final Supplier<AbstractSpell> BLOOD_EXPLOSION_SPELL = registerSpell(new BloodExplosionSpell());
    //public static final Supplier<AbstractSpell> SANGUINE_ERUPTION_SPELL = registerSpell(new SanguineEruptionSpell());

    // ENDER
    //public static final Supplier<AbstractSpell> DEFEND_SPELL = registerSpell(new DefendSpell());

    // EVOCATION
    public static final Supplier<AbstractSpell> UPDRAFT_SPELL = registerSpell(new UpdraftSpell());
    //public static final Supplier<AbstractSpell> ZOLTRAAK_SPELL = registerSpell(new ZoltraakSpell());
    //public static final Supplier<AbstractSpell> SPECTRAL_ARROW_SPELL = registerSpell(new SpectralArrowSpell());
    //public static final Supplier<AbstractSpell> GALLOP_SPELL = registerSpell(new GallopSpell());

    // HOLY
    public static final Supplier<AbstractSpell> LAW_OF_CAUSALITY_SPELL = registerSpell(new LawOfCausalitySpell());
    public static final Supplier<AbstractSpell> SUNLIGHT_LANCE_SPELL = registerSpell(new SunlightLanceSpell());
    public static final Supplier<AbstractSpell> SUNLIGHT_NEEDLE_SPELL = registerSpell(new SunlightNeedleSpell());
    //public static final Supplier<AbstractSpell> ANGELIC_ARROW_SPELL = registerSpell(new AngelicArrowSpell());

    // ICE
    public static final Supplier<AbstractSpell> SNOWGRAVE_SPELL = registerSpell(new SnowgraveSpell());

    // SCULK
    public static final Supplier<AbstractSpell> ECHO_SHARD_SPELL = registerSpell(new EchoShardSpell());
    public static final Supplier<AbstractSpell> ECHO_SHOTGUN_SPELL = registerSpell(new EchoShotgunSpell());
    public static final Supplier<AbstractSpell> MASS_OF_SCULK_SPELL = registerSpell(new MassOfSculkSpell());
    public static final Supplier<AbstractSpell> SHRIEK_SPELL = registerSpell(new ShriekSpell());
    public static final Supplier<AbstractSpell> SOUND_STAB_SPELL = registerSpell(new SoundBladeStabSpell());
    //public static final Supplier<AbstractSpell> SONIC_BLINK_SPELL = registerSpell(new SonicBlinkSpell());
    //public static final Supplier<AbstractSpell> SUMMON_WARDEN_SPELL = registerSpell(new SummonWardenSpell());
    public static final Supplier<AbstractSpell> BARRIER_OF_SOULS_SPELL = registerSpell(new BarrierOfSoulsSpell());
    public static final Supplier<AbstractSpell> SOULFIRE_SLASH_SPELL = registerSpell(new SoulfireSlashSpell());
    public static final Supplier<AbstractSpell> SOULSPEAR_SPELL = registerSpell(new SoulspearSpell());

    // ASH OF WAR REGISTRY BELOW

    //public static final Supplier<AbstractSpell> LIONS_CLAW_COMBAT_ART = registerSpell(new LionsClawCombatArt());
    //public static final Supplier<AbstractSpell> NIHIL_COMBAT_ART = registerSpell(new NihilCombatArt());
}
