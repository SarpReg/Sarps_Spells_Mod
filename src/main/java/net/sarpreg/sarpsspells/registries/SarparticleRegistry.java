package net.sarpreg.sarpsspells.registries;

import com.mojang.serialization.Codec;
import io.redspace.ironsspellbooks.IronsSpellbooks;
import io.redspace.ironsspellbooks.particle.*;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sarpreg.sarpsspells.SarpsSpellsMod;
import net.sarpreg.sarpsspells.particle.AirBlastwaveParticleOptions;
import net.sarpreg.sarpsspells.particle.MeleeStrikeParticleOptions;
import net.sarpreg.sarpsspells.particle.SoulfireSlashParticleOptions;

import java.util.function.Supplier;


public class SarparticleRegistry {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, SarpsSpellsMod.MODID);

    public static void register(IEventBus eventBus) {
        PARTICLE_TYPES.register(eventBus);
    }

    /*
    To Create Particle:
    - textures + json
    - particle class
    - register it here
    - add it to particle helper
    - register it in client setup
     */

    public static final Supplier<SimpleParticleType> SUNSPARK_PARTICLE = PARTICLE_TYPES.register("sunspark", () -> new SimpleParticleType(false));
    public static final Supplier<ParticleType<MeleeStrikeParticleOptions>> MELEE_STRIKE_PARTICLE = PARTICLE_TYPES.register("melee_strike", () -> new ParticleType<>(true, MeleeStrikeParticleOptions.DESERIALIZER) {
        public Codec<MeleeStrikeParticleOptions> codec() {
            return MeleeStrikeParticleOptions.CODEC;
        }
    });

    public static final Supplier<SimpleParticleType> STARFALL_SMOKE_PARTICLE = PARTICLE_TYPES.register("starfall_smoke", () -> new SimpleParticleType(true));

    public static final RegistryObject<ParticleType<AirBlastwaveParticleOptions>> AIR_BLASTWAVE_PARTICLE = PARTICLE_TYPES.register("air_blastwave", () -> new ParticleType<AirBlastwaveParticleOptions>(true, AirBlastwaveParticleOptions.DESERIALIZER) {
        public Codec<AirBlastwaveParticleOptions> codec() {
            return AirBlastwaveParticleOptions.CODEC;
        }
    });

    public static final Supplier<SimpleParticleType> SCULK_PARTICLE = PARTICLE_TYPES.register("sculk_particle", () -> new SimpleParticleType(false));

    public static final Supplier<ParticleType<SoulfireSlashParticleOptions>> SOULFIRE_SLASH_PARTICLE = PARTICLE_TYPES.register("soulfire_slash", () -> new ParticleType<>(true, SoulfireSlashParticleOptions.DESERIALIZER) {
        public Codec<SoulfireSlashParticleOptions> codec() {
            return SoulfireSlashParticleOptions.CODEC;
        }
    });

    public static final Supplier<SimpleParticleType> SOULFIRE_PARTICLE = PARTICLE_TYPES.register("soul_fire", () -> new SimpleParticleType(false));
    public static final Supplier<SimpleParticleType> BRIGHTSOUL_PARTICLE = PARTICLE_TYPES.register("bright_sculk_soul", () -> new SimpleParticleType(false));
}
