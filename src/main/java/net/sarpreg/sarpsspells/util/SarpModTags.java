package net.sarpreg.sarpsspells.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.sarpreg.sarpsspells.SarpsSpellsMod;

public class SarpModTags {
    public static final TagKey<Item> SCULK_FOCUS = ItemTags.create(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sculk_focus"));
    public static final TagKey<EntityType<?>> SCULK_ALLIES = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sculk_allies"));
}
