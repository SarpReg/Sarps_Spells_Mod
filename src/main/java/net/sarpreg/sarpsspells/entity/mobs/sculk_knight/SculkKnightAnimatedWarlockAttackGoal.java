package net.sarpreg.sarpsspells.entity.mobs.sculk_knight;

import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.entity.mobs.goals.WarlockAttackGoal;
import io.redspace.ironsspellbooks.entity.mobs.keeper.KeeperEntity;
import io.redspace.ironsspellbooks.entity.mobs.wizards.GenericAnimatedWarlockAttackGoal;
import io.redspace.ironsspellbooks.network.SyncAnimationPacket;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.setup.PacketDistributor;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Random;

public class SculkKnightAnimatedWarlockAttackGoal extends GenericAnimatedWarlockAttackGoal {
    final SculkKnightEntity keeper;

    public SculkKnightAnimatedWarlockAttackGoal(SculkKnightEntity abstractSpellCastingMob, double pSpeedModifier, int minAttackInterval, int maxAttackInterval) {
        super(abstractSpellCastingMob, pSpeedModifier, minAttackInterval, maxAttackInterval);
        keeper = abstractSpellCastingMob;
        nextAttack = randomizeNextAttack(0);
        this.wantsToMelee = true;
    }

    @Override
    protected float meleeBias() {
        return 0.9f;
    }

    int meleeAnimTimer = -1;
    public SculkKnightEntity.AttackType currentAttack;
    public SculkKnightEntity.AttackType nextAttack;
    public SculkKnightEntity.AttackType queueCombo;
    private boolean hasLunged;
    private boolean hasHitLunge;
    private Vec3 oldLungePos;

    @Override
    public boolean isActing() {
        return super.isActing() || meleeAnimTimer > 0;
    }

    @Override
    public SculkKnightAnimatedWarlockAttackGoal setSpells(List<AbstractSpell> attackSpells, List<AbstractSpell> defenseSpells, List<AbstractSpell> movementSpells, List<AbstractSpell> supportSpells) {
        return (SculkKnightAnimatedWarlockAttackGoal) super.setSpells(attackSpells, defenseSpells, movementSpells, supportSpells);
    }

    @Override
    protected void handleAttackLogic(double distanceSquared) {
        //Handling Animation hit frames
        var meleeRange = meleeRange();
        float distance = Mth.sqrt((float) distanceSquared);
        mob.getLookControl().setLookAt(target);
        if (meleeAnimTimer > 0) {
            //We are currently attacking and are in a melee animation
            forceFaceTarget();
            meleeAnimTimer--;
            if (currentAttack.data.isHitFrame(meleeAnimTimer - 4)) {

                playSwingSound();
            } else if (currentAttack.data.isHitFrame(meleeAnimTimer)) {
                //mob.lookAt(target, 300, 300);
                Vec3 lunge = target.position().subtract(mob.position()).normalize().scale(.55f)/*.add(0, 0.2, 0)*/;
                mob.push(lunge.x, lunge.y, lunge.z);
                if (distance <= meleeRange && Utils.hasLineOfSight(mob.level(), mob, target, true)) {
                    boolean flag = this.mob.doHurtTarget(target);
                    target.invulnerableTime = 0;
                    if (flag) {
                        playImpactSound();
                        if (currentAttack.data.isSingleHit() && ((mob.getRandom().nextFloat() < .75f) || target.isBlocking())) {
                            //Attack again! combos!
                            queueCombo = randomizeNextAttack(0);
                        }
                    }
                }
            }
        } else if (queueCombo != null && target != null && !target.isDeadOrDying()) {
            nextAttack = queueCombo;
            queueCombo = null;
            if (new Random().nextInt() % 4 == 3) {
                doSpellAction();
            } else {
                doMeleeAction();
            }
        } else if (meleeAnimTimer == 0) {
            //Reset animations/attack
            nextAttack = randomizeNextAttack(distance);
            resetMeleeAttackInterval(distanceSquared);
            meleeAnimTimer = -1;
        } else {
            //Handling attack delay
            if (distance < meleeRange) {
                if (hasLineOfSight && --this.meleeAttackDelay == 0) {
                    if (new Random().nextInt() % 3 == 2 && keeper.teleportCooldown == 0) {
                        doSpellAction();
                    } else {
                        doMeleeAction();
                    }
                } else if (this.meleeAttackDelay < 0) {
                    resetMeleeAttackInterval(distanceSquared);
                }
            } else if (--this.meleeAttackDelay < 0) {
                //Always keep the clock running, eventually he'll lunge to close distance. Otherwise he can be kited incredibly easily
                resetMeleeAttackInterval(distanceSquared);
                nextAttack = randomizeNextAttack(distance);
            }
        }
    }

    private SculkKnightEntity.AttackType randomizeNextAttack(float distance) {
        //Lunge is the last enum. If we are close, no need to lunge. if we are far, we favor lunging
        var meleeRange = meleeRange();
        int i;
        if (distance < meleeRange * 1.5f) {
            i = SculkKnightEntity.AttackType.values().length - 1;
        } else {
            i = SculkKnightEntity.AttackType.values().length;
        }
        return SculkKnightEntity.AttackType.values()[mob.getRandom().nextInt(i)];
    }


    private void forceFaceTarget() {
        if (hasLunged)
            return;
        double d0 = target.getX() - mob.getX();
        double d1 = target.getZ() - mob.getZ();
        float yRot = (float) (Mth.atan2(d1, d0) * (double) (180F / (float) Math.PI)) - 90.0F;
        mob.setYBodyRot(yRot);
        mob.setYHeadRot(yRot);
        mob.setYRot(yRot);
    }

    @Override
    protected void doMeleeAction() {
        //anim duration
        currentAttack = nextAttack;
        if (currentAttack != null) {
            this.mob.swing(InteractionHand.MAIN_HAND);
            meleeAnimTimer = currentAttack.data.lengthInTicks;
            hasLunged = false;
            hasHitLunge = false;
            PacketDistributor.sendToPlayersTrackingEntity(keeper, new SyncAnimationPacket<>(currentAttack.toString(), keeper));
        }
    }

    @Override
    protected void doMovement(double distanceSquared) {
        var meleeRange = meleeRange();
        if (target.isDeadOrDying()) {
            this.mob.getNavigation().stop();
        } else if (mob.getRandom().nextFloat() < .25f && distanceSquared > meleeRange * meleeRange * 2.5f && keeper.teleportCooldown == 0) {
            doSpellAction();
            keeper.teleportCooldown = 240;
        } else if (distanceSquared > meleeRange * meleeRange) {
            this.mob.getNavigation().moveTo(this.target, this.speedModifier * 1.3f);
        }
    }

    @Override
    public boolean canContinueToUse() {
        return super.canContinueToUse() || meleeAnimTimer > 0;
    }

    @Override
    public void stop() {
        super.stop();
        this.meleeAnimTimer = -1;
        this.queueCombo = null;
    }

    public void playSwingSound() {
        mob.playSound(SoundRegistry.KEEPER_SWING.get(), 1, Mth.randomBetweenInclusive(mob.getRandom(), 9, 13) * .1f);
    }

    public void playImpactSound() {
        mob.playSound(SoundRegistry.KEEPER_SWORD_IMPACT.get(), 1, Mth.randomBetweenInclusive(mob.getRandom(), 9, 13) * .1f);
    }
}
