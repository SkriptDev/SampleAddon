package com.github.skriptdev.addon.elements.types;

import com.github.skriptdev.skript.skriptparser.registration.SkriptRegistration;
import com.hypixel.hytale.server.core.universe.Universe;

public class Types {

    public static void register(SkriptRegistration reg) {
        // See HySkript's Type registration for better examples
        reg.newType(Universe.class, "universe", "universe@s")
            .name("Universe")
            .description("Represents a universe in Hytale.")
            .examples("some example")
            .since("1.0.0")
            .register();
    }

}
