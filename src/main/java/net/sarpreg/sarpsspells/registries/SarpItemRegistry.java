package net.sarpreg.sarpsspells.registries;

import io.redspace.ironsspellbooks.api.item.weapons.ExtendedSwordItem;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.item.*;
import io.redspace.ironsspellbooks.item.weapons.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.item.armor.SculkMageArmorItem;
import net.sarpreg.sarpsspells.item.weapons.SarpExtendedWeaponTier;

import java.util.Collection;
import java.util.function.Function;

public class SarpItemRegistry {

    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, SarpsSpellsMod.MODID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    //public static final RegistryObject<Item> SPELL_BOOK = ITEMS.register("spell_book", SpellBook::new);
    /**
     * Spell items
     */

    public static final RegistryObject<Item> SCULK_SPELL_BOOK = registerItem("sculk_spell_book", (properties) -> new SpellBook(12, properties.stacksTo(1).rarity(Rarity.UNCOMMON).fireResistant())
            .withSpellbookAttributes(new AttributeContainer(SarpttributeRegistry.SCULK_SPELL_POWER, .10, AttributeModifier.Operation.MULTIPLY_BASE), new AttributeContainer(AttributeRegistry.MAX_MANA, 200, AttributeModifier.Operation.ADDITION)));
    //public static final RegistryObject<Item> SANGUINE_TRIDENT = ITEMS.register("sanguine_halberd", () -> new SanguineTridentItem(SarpExtendedWeaponTier.SANGUINE_TRIDENT, ItemPropertiesHelper.equipment().rarity(Rarity.EPIC)/*.attributes(ExtendedSwordItem.createAttributes(ExtendedWeaponTier.SPELLBREAKER))*/, SpellDataRegistryHolder.of(new SpellDataRegistryHolder((RegistryObject<AbstractSpell>) SarpySpellRegistry.NIHIL_COMBAT_ART, 1))));
    //public static final RegistryObject<Item> SCULK_BOSS_GREATSWORD = ITEMS.register("sculk_boss_greatsword", () -> new SculkBossGreatswordItem(SarpExtendedWeaponTier.SCULK_BOSS_GREATSWORD, ItemPropertiesHelper.equipment().rarity(Rarity.EPIC)/*.attributes(ExtendedSwordItem.createAttributes(ExtendedWeaponTier.SPELLBREAKER))*/, SpellDataRegistryHolder.of(new SpellDataRegistryHolder((RegistryObject<AbstractSpell>) SarpySpellRegistry.MASS_OF_SCULK_SPELL, 10))));
    //public static final RegistryObject<Item> HOLY_SUMMONED_MACE = ITEMS.register("holy_summoned_mace", () -> new ExtendedSwordItem(SarpExtendedWeaponTier.HOLY_SUMMONED_MACE, ItemPropertiesHelper.equipment().rarity(Rarity.COMMON)/*.attributes(ExtendedSwordItem.createAttributes(ExtendedWeaponTier.SPELLBREAKER))*/));
    //public static final RegistryObject<Item> HOLY_SUMMONED_MACE = ITEMS.register("holy_summoned_mace", () -> new MagicSwordItem(SarpExtendedWeaponTier.HOLY_SUMMONED_MACE, ItemPropertiesHelper.equipment().rarity(Rarity.UNCOMMON)/*.attributes(ExtendedSwordItem.createAttributes(ExtendedWeaponTier.SPELLBREAKER))*/, SpellDataRegistryHolder.of(new SpellDataRegistryHolder(SpellRegistry.COUNTERSPELL_SPELL, 1))));

    public static final RegistryObject<Item> SCULK_RUNE = registerItem("sculk_rune", Item::new);

    public static final RegistryObject<Item> SCULK_UPGRADE_ORB = registerItem("sculk_upgrade_orb", (properties) -> new UpgradeOrbItem(properties.rarity(Rarity.UNCOMMON).fireResistant(), SarpUpgradeOrbTypeRegistry.SCULK_SPELL_POWER));

    public static final RegistryObject<Item> SCULK_MAGE_HELMET = registerItem("sculk_mage_helmet", (properties) -> new SculkMageArmorItem(ArmorItem.Type.HELMET, properties.stacksTo(1)/*.durability(ArmorItem.Type.HELMET.getDurability(37))*/));
    public static final RegistryObject<Item> SCULK_MAGE_CHESTPLATE = registerItem("sculk_mage_chestplate", (properties) -> new SculkMageArmorItem(ArmorItem.Type.CHESTPLATE, properties.stacksTo(1)/*.durability(ArmorItem.Type.CHESTPLATE.getDurability(37))*/));
    public static final RegistryObject<Item> SCULK_MAGE_LEGGINGS = registerItem("sculk_mage_leggings", (properties) -> new SculkMageArmorItem(ArmorItem.Type.LEGGINGS, properties.stacksTo(1)/*.durability(ArmorItem.Type.LEGGINGS.getDurability(37))*/));
    public static final RegistryObject<Item> SCULK_MAGE_BOOTS = registerItem("sculk_mage_boots", (properties) -> new SculkMageArmorItem(ArmorItem.Type.BOOTS, properties.stacksTo(1)/*.durability(ArmorItem.Type.BOOTS.getDurability(37))*/));


    public static final RegistryObject<Item> SCULK_FLAMBERGE = registerItem("sculk_flamberge", (properties) -> new ExtendedSwordItem(SarpExtendedWeaponTier.SCULK_FLAMBERGE, properties.rarity(Rarity.EPIC).fireResistant()/*.attributes(ExtendedSwordItem.createAttributes(ExtendedWeaponTier.DECREPIT_FLAMBERGE))*/));


    public static final RegistryObject<ForgeSpawnEggItem> SCULK_KNIGHT_SPAWN_EGG = registerItem("sculk_knight_spawn_egg", (properties) -> new ForgeSpawnEggItem(SarpEntityRegistry.SCULK_KNIGHT, 0x052a32, 0x29dfeb, properties.stacksTo(64)));

    private static <T extends Item> RegistryObject<T> registerItem(String name, Function<Item.Properties, T> itemFactory) {
        return ITEMS.register(name, () -> itemFactory.apply(new Item.Properties()));
    }

    public static Collection<RegistryObject<Item>> getSarpsItems() {
        return ITEMS.getEntries();
    }
}
