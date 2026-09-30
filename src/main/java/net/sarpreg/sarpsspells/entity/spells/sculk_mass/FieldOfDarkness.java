package net.sarpreg.sarpsspells.entity.spells.sculk_mass;

import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.entity.spells.AoeEntity;
import io.redspace.ironsspellbooks.registries.EntityRegistry;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.sarpreg.sarpsspells.registries.SarpEntityRegistry;
import net.sarpreg.sarpsspells.util.SarparticleHelper;

import java.util.Optional;

public class FieldOfDarkness extends AoeEntity {

    public FieldOfDarkness(EntityType<? extends Projectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        reapplicationDelay = 1;
    }

    public FieldOfDarkness(Level level) {
        this(SarpEntityRegistry.DARK_FIELD.get(), level);
    }

    @Override
    public void applyEffect(LivingEntity target) {
        if (DamageSources.isFriendlyFireBetween(this.getOwner(), target)) {
            target.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 1));
        }
    }

    @Override
    public float getParticleCount() {
        return 0.2f * getRadius();
    }

    @Override
    protected float particleYOffset() {
        return .25f;
    }

    @Override
    protected float getParticleSpeedModifier() {
        return 1.4f;
    }

    @Override
    public Optional<ParticleOptions> getParticle() {
        return Optional.empty();
    }

    public void ambientParticles() {
        if (!level().isClientSide)
            return;
        for (int i = 0; i<5; i++) {
            ambientParticles(SarparticleHelper.SCULK_TENTACLE_FOG);
        }
    }
}
