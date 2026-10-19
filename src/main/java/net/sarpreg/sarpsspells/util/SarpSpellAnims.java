package net.sarpreg.sarpsspells.util;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import io.redspace.ironsspellbooks.api.util.AnimationHolder;
import net.minecraft.resources.ResourceLocation;
import net.sarpreg.sarpsspells.SarpsSpellsMod;

public class SarpSpellAnims {
    public static ResourceLocation ANIMATION_RESOURCE = ResourceLocation.fromNamespaceAndPath(SarpsSpellsMod.MODID, "animation");

    public static final AnimationHolder ANIMATION_LIONS_CLAW = new AnimationHolder(SarpsSpellsMod.id("lionsclaw"), true);
    public static final AnimationHolder ANIMATION_LIONS_CLAW_END = new AnimationHolder(SarpsSpellsMod.id("lionsclaw_end"), true);
    public static final AnimationHolder ANIMATION_NIHIL_PREPARE = new AnimationHolder(SarpsSpellsMod.id("nihil_prepare"), true);
    public static final AnimationHolder ANIMATION_NIHIL_CAST = new AnimationHolder(SarpsSpellsMod.id("nihil_cast"), true);
    public static final AnimationHolder ANIMATION_LAW_OF_REGRESSION_CAST = new AnimationHolder(SarpsSpellsMod.id("law_of_regression_cast"), true);
    public static final AnimationHolder ANIMATION_LAW_OF_REGRESSION_PREPARE = new AnimationHolder(SarpsSpellsMod.id("law_of_regression_prepare"), true);
    public static final AnimationHolder ANIMATION_SOUND_STAB_CAST = new AnimationHolder(SarpsSpellsMod.id("sound_stab_cast"), true);
    public static final AnimationHolder ANIMATION_SOUND_STAB_PREPARE = new AnimationHolder(SarpsSpellsMod.id("sound_stab_prepare"), true);


}
