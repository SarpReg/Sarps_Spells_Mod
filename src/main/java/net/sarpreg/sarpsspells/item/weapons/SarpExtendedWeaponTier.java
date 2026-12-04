package net.sarpreg.sarpsspells.item.weapons;

import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import io.redspace.ironsspellbooks.item.weapons.ExtendedWeaponTier;
import io.redspace.ironsspellbooks.item.weapons.IronsWeaponTier;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.sarpreg.sarpsspells.registries.SarpttributeRegistry;

import java.util.function.Supplier;

import static java.util.stream.Stream.empty;

public class SarpExtendedWeaponTier implements Tier, IronsWeaponTier {

    public static ExtendedWeaponTier SANGUINE_TRIDENT = new ExtendedWeaponTier(9051, 9, -2.9f, 9, /*BlockTags.INCORRECT_FOR_DIAMOND_TOOL,*/ () -> Ingredient.of(Items.DIAMOND), new AttributeContainer(AttributeRegistry.CAST_TIME_REDUCTION, .15, AttributeModifier.Operation.MULTIPLY_BASE), new AttributeContainer(AttributeRegistry.BLOOD_SPELL_POWER, .1, AttributeModifier.Operation.MULTIPLY_BASE));
    public static ExtendedWeaponTier SCULK_BOSS_GREATSWORD = new ExtendedWeaponTier(9051, 12, -3f, 11, /*BlockTags.INCORRECT_FOR_DIAMOND_TOOL,*/ () -> Ingredient.of(Items.NETHERITE_INGOT), new AttributeContainer(SarpttributeRegistry.SCULK_MAGIC_RESIST, .15, AttributeModifier.Operation.MULTIPLY_BASE));

    public static ExtendedWeaponTier HOLY_SUMMONED_MACE = new ExtendedWeaponTier(50, 8, -2.7f, 0, () -> Ingredient.of(Items.COMMAND_BLOCK), new AttributeContainer(AttributeRegistry.HOLY_SPELL_POWER, .05, AttributeModifier.Operation.MULTIPLY_BASE));

    public static ExtendedWeaponTier SCULK_FLAMBERGE = new ExtendedWeaponTier(2546, 10, -2.7f, 8, /*BlockTags.INCORRECT_FOR_NETHERITE_TOOL,*/ () -> Ingredient.of(Items.NETHERITE_SCRAP), new AttributeContainer(()->Attributes.ARMOR, 2, AttributeModifier.Operation.ADDITION));

    int uses;
    float damage;
    float speed;
    int enchantmentValue;
    TagKey<Block> incorrectBlocksForDrops;
    Supplier<Ingredient> repairIngredient;
    AttributeContainer[] attributes;

    public SarpExtendedWeaponTier(int uses, float damage, float speed, int enchantmentValue, /*TagKey<Block> incorrectBlocksForDrops,*/ Supplier<Ingredient> repairIngredient, AttributeContainer... attributes) {
        this.uses = uses;
        this.damage = damage;
        this.speed = speed;
        this.enchantmentValue = enchantmentValue;
//        this.incorrectBlocksForDrops = incorrectBlocksForDrops;
        this.repairIngredient = repairIngredient;
        this.attributes = attributes;
    }

    public SarpExtendedWeaponTier(int uses, float damage, float speed, int enchantmentValue, /*TagKey<Block> incorrectBlocksForDrops,*/ Supplier<Ingredient> repairIngredient) {
        this.uses = uses;
        this.damage = damage;
        this.speed = speed;
        this.enchantmentValue = enchantmentValue;
//        this.incorrectBlocksForDrops = incorrectBlocksForDrops;
        this.repairIngredient = repairIngredient;
        this.attributes = attributes;
    }

    @Override
    public int getUses() {
        return uses;
    }

    @Override
    public float getSpeed() {
        return speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return damage;
    }

    @Override
    public int getLevel() {
        return 0;
    }

    @Override
    public int getEnchantmentValue() {
        return enchantmentValue;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient.get();
    }

    @Override
    public AttributeContainer[] getAdditionalAttributes() {
        return this.attributes;
    }
}
