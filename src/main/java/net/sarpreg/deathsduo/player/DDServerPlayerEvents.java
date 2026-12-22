package net.sarpreg.deathsduo.player;

import io.redspace.ironsspellbooks.api.entity.IMagicEntity;
import io.redspace.ironsspellbooks.api.events.SpellOnCastEvent;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import org.jline.utils.Log;

@EventBusSubscriber
public class DDServerPlayerEvents {

    @SubscribeEvent
    public static void onLivingIncomingDamage(LivingAttackEvent event) {
        var livingEntity = event.getEntity();
        if ((livingEntity instanceof ServerPlayer) || (livingEntity instanceof IMagicEntity)) {

        }
    }

    @SubscribeEvent
    public static void onSpellCast(SpellOnCastEvent event) {
        if (event.getEntity() != null) {
            if (event.getSpellId() == SpellRegistry.ABYSSAL_SHROUD_SPELL.getId().toString()) {
                Log.error(SpellRegistry.ABYSSAL_SHROUD_SPELL.getId().toString());
                event.getEntity().removeEffect(MobEffectRegistry.ABYSSAL_SHROUD.get());
            }
        }
    }

    @SubscribeEvent
    public static void onProjectileImpact(ProjectileImpactEvent event) {
        if (event.getRayTraceResult() instanceof EntityHitResult entityHitResult) {
            var victim = entityHitResult.getEntity();
            if (victim instanceof IMagicEntity || victim instanceof Player) {
                var livingEntity = (LivingEntity) victim;

            }
        }
    }

    @SubscribeEvent
    public static void onBeforeDamageTaken(LivingDamageEvent event) {
        var livingEntity = event.getEntity();
        /*if (event.getSource().is(ISSDamageTypes.BLOOD_MAGIC) && event.getSource().getEntity() instanceof LivingEntity livingAttacker) {
            if (livingAttacker.getItemBySlot(EquipmentSlot.MAINHAND).is(SarpItemRegistry.SANGUINE_TRIDENT.get()) && (!(livingAttacker instanceof Player player) || !player.getCooldowns().isOnCooldown(SarpItemRegistry.SANGUINE_TRIDENT.get()))) {
                OccultMarkEffect.addOccultMarkStack(livingEntity, livingAttacker);
//                if (livingAttacker instanceof Player player) {
//                    player.getCooldowns().addCooldown(ItemRegistry.INFERNAL_SORCERER_CHESTPLATE.get(), Utils.applyCooldownReduction(InfernalSorcererArmorItem.COOLDOWN_TICKS, player));
//                }
            }
        }*/
    }
}
