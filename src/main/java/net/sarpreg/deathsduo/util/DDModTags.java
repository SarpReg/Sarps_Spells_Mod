package net.sarpreg.deathsduo.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.sarpreg.deathsduo.DeathsDuoReworkMod;

public class DDModTags {
    public static final TagKey<Item> DEATH_FOCUS = ItemTags.create(ResourceLocation.fromNamespaceAndPath(DeathsDuoReworkMod.MODID, "death_focus"));
}
