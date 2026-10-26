package net.sarpreg.sarpsspells.registries;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.HealthBoostMobEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.effect.*;

public class SarpMobEffectRegistry {
    public static final DeferredRegister<MobEffect> MOB_EFFECT_DEFERRED_REGISTER = DeferredRegister.create(Registries.MOB_EFFECT, SarpsSpellsMod.MODID);

    public static void register(IEventBus eventBus) {
        MOB_EFFECT_DEFERRED_REGISTER.register(eventBus);
    }

    public static final RegistryObject<MobEffect> UPDRAFT = MOB_EFFECT_DEFERRED_REGISTER.register("updraft", () -> new UpdraftEffect(MobEffectCategory.BENEFICIAL, 0xecf0ef));
    public static final RegistryObject<MobEffect> SNOWGRAVE_CAST = MOB_EFFECT_DEFERRED_REGISTER.register("snowgrave_cast", () -> new SnowgraveCastEffect(MobEffectCategory.NEUTRAL, 0xffffff));
    public static final RegistryObject<MobEffect> ASCENDANCE = MOB_EFFECT_DEFERRED_REGISTER.register("ascendance", () -> new AscendanceEffect(MobEffectCategory.BENEFICIAL, 0xffffff));
    public static final RegistryObject<MobEffect> OCCULT_MARK = MOB_EFFECT_DEFERRED_REGISTER.register("occult_mark", () -> new OccultMarkEffect(MobEffectCategory.HARMFUL, 0x701908));
    public static final RegistryObject<MobEffect> DIVINE_MANTLE = MOB_EFFECT_DEFERRED_REGISTER.register("divine_mantle", () -> new DivineMantleEffect(MobEffectCategory.BENEFICIAL, 0xf0e067));
    public static final RegistryObject<MobEffect> MIST_FORM = MOB_EFFECT_DEFERRED_REGISTER.register("mist_form", () -> new MistFormEffect(MobEffectCategory.BENEFICIAL, 0xffffff));
    public static final RegistryObject<MobEffect> LAW_OF_CAUSALITY = MOB_EFFECT_DEFERRED_REGISTER.register("law_of_causality", () -> new MistFormEffect(MobEffectCategory.BENEFICIAL, 0xf5e38c));
    public static final RegistryObject<MobEffect> BARRIER_OF_SOULS = MOB_EFFECT_DEFERRED_REGISTER.register("barrier_of_souls", () -> new BarrierOfSoulsEffect(MobEffectCategory.BENEFICIAL, 0x01a7ac));
    public static final RegistryObject<MobEffect> SOUL_SEAR = MOB_EFFECT_DEFERRED_REGISTER.register("soul_sear", () -> new SoulSearEffect(MobEffectCategory.HARMFUL, 0x01a7ac)
            .addAttributeModifier(Attributes.MAX_HEALTH, SarpsSpellsMod.id("mobeffect_soulsear"), -2, AttributeModifier.Operation.ADDITION).cast());
}
