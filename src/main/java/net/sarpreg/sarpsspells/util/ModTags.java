package net.sarpreg.sarpsspells.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.sarpreg.sarpsspells.SarpsSpellsMod;

public class ModTags {
    public static final TagKey<Item> SCULK_FOCUS = ItemTags.create(ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "sculk_focus"));
}
