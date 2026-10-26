package net.sarpreg.sarpsspells.util;

import io.redspace.ironsspellbooks.particle.FogParticleOptions;
import io.redspace.ironsspellbooks.particle.SparkParticleOptions;
import io.redspace.ironsspellbooks.registries.ParticleRegistry;
import net.minecraft.core.particles.ParticleOptions;
import net.sarpreg.sarpsspells.registries.SarparticleRegistry;
import org.joml.Vector3f;

public class SarparticleHelper {
    public static final ParticleOptions SUNSPARK = SarparticleRegistry.SUNSPARK_PARTICLE.get();
    public static final ParticleOptions STARFALL_SMOKE = SarparticleRegistry.STARFALL_SMOKE_PARTICLE.get();
    public static final ParticleOptions SCULK_TENTACLE_FOG = new FogParticleOptions(new Vector3f(0.0f, 0.075f, .13f), .4f);
    public static final ParticleOptions BLOOD_FOG = new FogParticleOptions(new Vector3f(0.7f, 0.075f, .075f), .6f);
    public static final ParticleOptions SCULK_PARTICLE = SarparticleRegistry.SCULK_PARTICLE.get();
    public static final ParticleOptions SOUL_FIRE = SarparticleRegistry.SOULFIRE_PARTICLE.get();

}
