package com.lastnecromancer.particle;

import com.lastnecromancer.LastNecromancer;
import net.minecraft.particle.DefaultParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModParticles {
    public static final DefaultParticleType SOUL_PARTICLE = Registry.register(Registries.PARTICLE_TYPE,
        LastNecromancer.id("soul_particle"), new DefaultParticleType(false));
    public static final DefaultParticleType SHADOW_PARTICLE = Registry.register(Registries.PARTICLE_TYPE,
        LastNecromancer.id("shadow_particle"), new DefaultParticleType(false));
    public static final DefaultParticleType DARK_MAGIC_PARTICLE = Registry.register(Registries.PARTICLE_TYPE,
        LastNecromancer.id("dark_magic_particle"), new DefaultParticleType(false));

    public static void register() {
    }
}
