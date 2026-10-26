package net.sarpreg.sarpsspells.setup;

import io.redspace.ironsspellbooks.entity.spells.shield.ShieldModel;
import io.redspace.ironsspellbooks.entity.spells.shield.ShieldRenderer;
import io.redspace.ironsspellbooks.entity.spells.thrown_spear.ThrownSpearRenderer;
import io.redspace.ironsspellbooks.item.SpellBook;
import io.redspace.ironsspellbooks.particle.FlameStrikeParticle;
import io.redspace.ironsspellbooks.registries.EntityRegistry;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import io.redspace.ironsspellbooks.registries.ParticleRegistry;
import io.redspace.ironsspellbooks.render.*;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.entity.spells.defend_shield.DefendShieldModel;
import net.sarpreg.sarpsspells.entity.spells.defend_shield.DefendShieldRenderer;
import net.sarpreg.sarpsspells.entity.spells.echo_shard.EchoShardRenderer;
import net.sarpreg.sarpsspells.entity.spells.sculk_mass.SculkMassRenderer;
import net.sarpreg.sarpsspells.entity.spells.sculk_soul.SculkSoulRenderer;
import net.sarpreg.sarpsspells.entity.spells.sculk_spike.SculkSpikeRenderer;
import net.sarpreg.sarpsspells.entity.spells.soulspear.SoulspearRenderer;
import net.sarpreg.sarpsspells.entity.spells.sunlight_lance.SunlightLanceRenderer;
import net.sarpreg.sarpsspells.entity.spells.sunlight_needle.SunlightNeedleRenderer;
import net.sarpreg.sarpsspells.entity.spells.zoltraak.ZoltraakRenderer;
import net.sarpreg.sarpsspells.particle.SculkParticle;
import net.sarpreg.sarpsspells.particle.SoulFireParticle;
import net.sarpreg.sarpsspells.particle.SoulfireSlashParticle;
import net.sarpreg.sarpsspells.particle.SunsparkParticle;
import net.sarpreg.sarpsspells.registries.SarpEntityRegistry;
import net.sarpreg.sarpsspells.registries.SarpItemRegistry;
import net.sarpreg.sarpsspells.registries.SarpMobEffectRegistry;
import net.sarpreg.sarpsspells.registries.SarparticleRegistry;
import net.sarpreg.sarpsspells.render.SChargeSpellLayer;
import net.sarpreg.sarpsspells.render.SEnergySwirlLayer;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

import static io.redspace.ironsspellbooks.render.EnergySwirlLayer.EVASION_TEXTURE;
import static net.sarpreg.sarpsspells.effect.AscendanceEffect.ASCENDANCE_TEXTURE;
import static net.sarpreg.sarpsspells.render.SEnergySwirlLayer.BARRIER_OF_SOULS_TEXTURE;
import static net.sarpreg.sarpsspells.render.SEnergySwirlLayer.LAW_OF_CAUSALITY_TEXTURE;

@EventBusSubscriber(modid = SarpsSpellsMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class SClientSetup {
    @SubscribeEvent
    public static void registerDimensionEffects(RegisterDimensionSpecialEffectsEvent event) {
        //event.register(SarpsSpellsMod.id("pocket_dimension"), new PocketDimensionEffects());
    }

    @SubscribeEvent
    public static void registerDyeables(RegisterColorHandlersEvent.Item event) {
        /*// Wizard Armor (default blue)
        BiFunction<ItemStack, Integer, Integer> imlazy = (stack, defaultColor) -> {
            CompoundTag compoundtag = stack.hasTag() ? stack.getTagElement("display") : null;
            return compoundtag != null && compoundtag.contains("color", 99) ? compoundtag.getInt("color") : defaultColor;
        };
        event.register(
                (stack, layer) -> layer > 0 ? -1 : imlazy.apply(stack, 0xFFb8e5f3),
                ItemRegistry.WIZARD_BOOTS.get(), ItemRegistry.WIZARD_LEGGINGS.get(), ItemRegistry.WIZARD_CHESTPLATE.get(), ItemRegistry.WIZARD_HELMET.get(), ItemRegistry.WIZARD_HAT.get());
        // Netherite Armor (default red)
        event.register(
                (stack, layer) -> layer > 0 ? -1 : imlazy.apply(stack, 0xFF8c4141),
                ItemRegistry.NETHERITE_MAGE_BOOTS.get(), ItemRegistry.NETHERITE_MAGE_LEGGINGS.get(), ItemRegistry.NETHERITE_MAGE_CHESTPLATE.get(), ItemRegistry.NETHERITE_MAGE_HELMET.get());

         */
    }

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        LayerDefinition energyOverlayLayer = LayerDefinition.create(HumanoidModel.createMesh(new CubeDeformation(0.5F), 0.0F), 64, 64);
        event.registerLayerDefinition(SEnergySwirlLayer.Vanilla.ENERGY_LAYER, () -> energyOverlayLayer);

        event.registerLayerDefinition(DefendShieldModel.LAYER_LOCATION, DefendShieldModel::createBodyLayer);
       /* //LayerDefinition basicHumanLayer = LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 64, 64);

        //See LayerDefinitions.createRoots
        LayerDefinition energyOverlayLayer = LayerDefinition.create(HumanoidModel.createMesh(new CubeDeformation(0.5F), 0.0F), 64, 64);
        LayerDefinition outerLayer = LayerDefinition.create(HumanoidModel.createMesh(LayerDefinitions.OUTER_ARMOR_DEFORMATION, 0.0F), 64, 32);
        LayerDefinition innerLayer = LayerDefinition.create(HumanoidModel.createMesh(LayerDefinitions.INNER_ARMOR_DEFORMATION, 0.0F), 64, 32);

        event.registerLayerDefinition(ShieldModel.LAYER_LOCATION, ShieldModel::createBodyLayer);
        event.registerLayerDefinition(AcidOrbRenderer.MODEL_LAYER_LOCATION, AcidOrbRenderer::createBodyLayer);
        event.registerLayerDefinition(GustRenderer.MODEL_LAYER_LOCATION, GustRenderer::createBodyLayer);
        event.registerLayerDefinition(RayOfFrostRenderer.MODEL_LAYER_LOCATION, RayOfFrostRenderer::createBodyLayer);
        event.registerLayerDefinition(EldritchBlastRenderer.MODEL_LAYER_LOCATION, EldritchBlastRenderer::createBodyLayer);
        event.registerLayerDefinition(FireballRenderer.MODEL_LAYER_LOCATION, FireballRenderer::createBodyLayer);
        event.registerLayerDefinition(FireboltRenderer.MODEL_LAYER_LOCATION, FireboltRenderer::createBodyLayer);
        event.registerLayerDefinition(GuidingBoltRenderer.MODEL_LAYER_LOCATION, GuidingBoltRenderer::createBodyLayer);
        event.registerLayerDefinition(IcicleRenderer.MODEL_LAYER_LOCATION, IcicleRenderer::createBodyLayer);
        event.registerLayerDefinition(ShieldTrimModel.LAYER_LOCATION, ShieldTrimModel::createBodyLayer);
        event.registerLayerDefinition(AngelWingsModel.ANGEL_WINGS_LAYER, AngelWingsModel::createLayer);
        event.registerLayerDefinition(EnergySwirlLayer.Vanilla.ENERGY_LAYER, () -> energyOverlayLayer);
        event.registerLayerDefinition(BallLightningRenderer.MODEL_LAYER_LOCATION, BallLightningRenderer::createBodyLayer);
        event.registerLayerDefinition(SkullProjectileRenderer.MODEL_LAYER_LOCATION, SkullProjectileRenderer::createBodyLayer);
        event.registerLayerDefinition(ArmorCapeLayer.ARMOR_CAPE_LAYER, ArmorCapeLayer::createBodyLayer);
        event.registerLayerDefinition(IceSpikeRenderer.IceSpikeModel.LAYER_LOCATION, IceSpikeRenderer.IceSpikeModel::createBodyLayer);
        event.registerLayerDefinition(IceTombRenderer.IceTombModel.LAYER_LOCATION, IceTombRenderer.IceTombModel::createBodyLayer);
        event.registerLayerDefinition(PyriumStaffHeadModel.LAYER_LOCATION, PyriumStaffHeadModel::createBodyLayer);
        event.registerLayerDefinition(PyriumStaffOrbModel.LAYER_LOCATION, PyriumStaffOrbModel::createBodyLayer);*/
    }

    @SubscribeEvent
    public static void registerMenuScreen(FMLClientSetupEvent event) {
        /*MenuScreens.register(MenuRegistry.INSCRIPTION_TABLE_MENU.get(), InscriptionTableScreen::new);
        MenuScreens.register(MenuRegistry.SCROLL_FORGE_MENU.get(), ScrollForgeScreen::new);
        MenuScreens.register(MenuRegistry.ARCANE_ANVIL_MENU.get(), ArcaneAnvilScreen::new);*/
    }

    @SubscribeEvent
    public static void replaceRenderers(EntityRenderersEvent.RegisterRenderers event) {
       /* event.registerEntityRenderer(EntityType.SMALL_FIREBALL, (context) -> new ReplacedFireballRenderer(context, 0.75f, .75f));
        event.registerEntityRenderer(EntityType.FIREBALL, (context) -> new ReplacedFireballRenderer(context, 1.25f, 3f));*/
    }

    @SubscribeEvent
    public static void registerRenderers(final EntityRenderersEvent.AddLayers event) {
        addLayerToPlayerSkin(event, "default");
        addLayerToPlayerSkin(event, "slim");
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void addLayerToPlayerSkin(EntityRenderersEvent.AddLayers event, String skinName) {
        EntityRenderer<? extends Player> render = event.getSkin(skinName);
        if (render instanceof LivingEntityRenderer livingRenderer) {
            livingRenderer.addLayer(new SChargeSpellLayer.Vanilla<>(livingRenderer));
            livingRenderer.addLayer(new SEnergySwirlLayer.Vanilla(livingRenderer, BARRIER_OF_SOULS_TEXTURE, SarpMobEffectRegistry.BARRIER_OF_SOULS));
            livingRenderer.addLayer(new SEnergySwirlLayer.Vanilla(livingRenderer, LAW_OF_CAUSALITY_TEXTURE, SarpMobEffectRegistry.LAW_OF_CAUSALITY));
        }



    /*.valu((entityType)->{
            if(entityType. instanceof EntityType<LivingEntity> livingType)
            if(event.getRenderer(entityType) instanceof EntityRenderer<? extends LivingEntity> livingRenderer)
                livingRenderer.addlayer
        });*/
//        EntityRenderer<? extends LivingEntity> genericRender = event.getRenderer()
        //EntityRenderer<? extends AbstractSpellCastingMob> renderer = event.getRenderer(EntityRegistry.PYROMANCER.get());
    }



    @SubscribeEvent
    public static void rendererRegister(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(SarpEntityRegistry.SUNLIGHT_LANCE_PROJECTILE.get(), SunlightLanceRenderer::new);
        event.registerEntityRenderer(EntityRegistry.THROWN_SPEAR.get(), ThrownSpearRenderer::new);
        event.registerEntityRenderer(SarpEntityRegistry.SUNLIGHT_NEEDLE.get(), SunlightNeedleRenderer::new);
        event.registerEntityRenderer(SarpEntityRegistry.SCULK_SPIKE.get(), SculkSpikeRenderer::new);
        event.registerEntityRenderer(SarpEntityRegistry.SCULK_MASS.get(), SculkMassRenderer::new);

        event.registerEntityRenderer(SarpEntityRegistry.DARK_FIELD.get(), NoopRenderer::new);
        event.registerEntityRenderer(SarpEntityRegistry.ZOLTRAAK.get(), ZoltraakRenderer::new);
        event.registerEntityRenderer(SarpEntityRegistry.ECHO_SHARD_PROJECTILE.get(), EchoShardRenderer::new);
        event.registerEntityRenderer(SarpEntityRegistry.SUMMONED_WARDEN.get(), WardenRenderer::new);
        event.registerEntityRenderer(SarpEntityRegistry.SCULK_SOUL.get(), SculkSoulRenderer::new);
        event.registerEntityRenderer(SarpEntityRegistry.SOULSPEAR.get(), SoulspearRenderer::new);
        event.registerEntityRenderer(SarpEntityRegistry.DEFEND_SHIELD_ENTITY.get(), DefendShieldRenderer::new);

    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(SarparticleRegistry.SUNSPARK_PARTICLE.get(), SunsparkParticle.Provider::new);
        event.registerSpriteSet(SarparticleRegistry.SCULK_PARTICLE.get(), SculkParticle.Provider::new);
        event.registerSpriteSet(SarparticleRegistry.SOULFIRE_SLASH_PARTICLE.get(), SoulfireSlashParticle.Provider::new);
        event.registerSpriteSet(SarparticleRegistry.SOULFIRE_PARTICLE.get(), SoulFireParticle.Provider::new);
        event.registerSpriteSet(SarparticleRegistry.BRIGHTSOUL_PARTICLE.get(), SoulFireParticle.Provider::new);
    }

    @SubscribeEvent
    public static void clientSetup(final FMLClientSetupEvent e) {

        SarpItemRegistry.getSarpsItems().stream().filter(item -> item.get() instanceof SpellBook).forEach((item) -> CuriosRendererRegistry.register(item.get(), SpellBookCurioRenderer::new));

        //Item Properties
       /* e.enqueueWork(() -> {
            // Allow use of attack damage attribute in client spell tooltips
            Attributes.ATTACK_DAMAGE.setSyncable(true);
            // Instantiate client side abstraction
            MinecraftInstanceHelper.instance = new IMinecraftInstanceHelper() {
                @Nullable
                @Override
                public Player player() {
                    return Minecraft.getInstance().player;
                }
            };
            // Register Item Properties
            ItemProperties.register(ItemRegistry.WAYWARD_COMPASS.get(), ResourceLocation.withDefaultNamespace("angle"),
                    new CompassItemPropertyFunction((level, itemStack, entity) -> WaywardCompass.getCatacombsLocation(entity, itemStack.getOrCreateTag())));
            ItemProperties.register(ItemRegistry.AUTOLOADER_CROSSBOW.get(), ResourceLocation.withDefaultNamespace("pull"), (itemStack, clientLevel, livingEntity, i) -> CrossbowItem.isCharged(itemStack) ? 0.0F : AutoloaderCrossbow.getLoadingTicks(itemStack) / (float) AutoloaderCrossbow.getChargeDuration(itemStack));
            ItemProperties.register(ItemRegistry.AUTOLOADER_CROSSBOW.get(), ResourceLocation.withDefaultNamespace("pulling"), (itemStack, clientLevel, livingEntity, i) -> AutoloaderCrossbow.isLoading(itemStack) && !CrossbowItem.isCharged(itemStack) ? 1.0F : 0.0F);
            ItemProperties.register(ItemRegistry.AUTOLOADER_CROSSBOW.get(), ResourceLocation.withDefaultNamespace("charged"), (itemStack, clientLevel, livingEntity, i) -> livingEntity != null && CrossbowItem.isCharged(itemStack) ? 1.0F : 0.0F);
            ItemProperties.register(ItemRegistry.AUTOLOADER_CROSSBOW.get(), ResourceLocation.withDefaultNamespace("firework"), (itemStack, clientLevel, livingEntity, i) -> livingEntity != null && CrossbowItem.isCharged(itemStack) && CrossbowItem.containsChargedProjectile(itemStack, Items.FIREWORK_ROCKET) ? 1.0F : 0.0F);
            ItemProperties.register(ItemRegistry.WIZARD_HELMET.get(), IronsSpellbooks.id("hat"), (itemStack, clientLevel, livingEntity, i)
                    -> ClothingVariantHelper.getClothingVariantOrElse(itemStack, "").equals("hat") ? 1.0f : 0f);

            ItemProperties.register(ItemRegistry.TWILIGHT_GALE.get(), ResourceLocation.withDefaultNamespace("throwing"), (p_234996_, p_234997_, p_234998_, p_234999_) -> p_234998_ != null && p_234998_.isUsingItem() && p_234998_.getUseItem() == p_234996_ ? 1.0F : 0.0F
            );
            // Register Fog mob effects
            FogRenderer.MOB_EFFECT_FOG.add(new PlanarSightEffect.EcholocationBlindnessFogFunction());
            // Register Curio renderers for vanilla spellbooks
            ItemRegistry.getIronsItems().stream().filter(item -> item.get() instanceof SpellBook).forEach((item) -> CuriosRendererRegistry.register(item.get(), SpellBookCurioRenderer::new));
            // Init player animation stuff
            AnimationHelper.initializePlayerAnimationFactory();
        });*/


    }

    @SubscribeEvent
    public static void registerSpecialModels(ModelEvent.RegisterAdditional event) {
       /* for (SchoolType schoolType : SchoolRegistry.REGISTRY.get().getValues()) {
            event.register((AffinityRingRenderer.getAffinityRingModelLocation(schoolType)));
            event.register((ScrollModel.getScrollModelLocation(schoolType)));
        }
        event.register((IronsSpellbooks.id("item/template_open_spell_book_model")));
        event.register((IronsSpellbooks.id("item/pyrium_staff_haft")));
        event.register((IronsSpellbooks.id("item/fiery_dagger")));
        event.register((IronsSpellbooks.id("item/stone_scythe")));*/
    }

    @SubscribeEvent
    public static void replaceItemModels(ModelEvent.ModifyBakingResult event) {
        /*var key = new ModelResourceLocation(IronsSpellbooks.id("scroll"), "inventory");
        BakedModel model = event.getModels().get(key);
        IronsSpellbooks.LOGGER.debug("replaceItemModels {}: {}", key, model.getClass());
        event.getModels().computeIfPresent(key, (k, oldModel) -> new ScrollModel(oldModel, event.getModelBakery()));
        event.getModels().computeIfPresent(IronsSpellbooks.id("item/fiery_dagger"), (k, oldModel) -> new SpectralItemModel(oldModel));*/
    }
}

