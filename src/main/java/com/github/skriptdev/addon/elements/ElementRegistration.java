package com.github.skriptdev.addon.elements;

import com.github.skriptdev.addon.elements.types.Types;
import com.github.skriptdev.skript.skriptparser.registration.SkriptRegistration;
import com.github.skriptdev.skript.skriptparser.types.TypeManager;

public class ElementRegistration {

    public static void registerElements(SkriptRegistration registration) {

        // TYPES
        // Types need to be registered before your other syntaxes are registered
        Types.register(registration);

        // After creating your types, register them here.
        // This ensures they're available for use in your other syntaxes.
        TypeManager.register(registration);

        // EVENTS

        // EXPRESSIONS

        // CONDITIONS

        // SECTIONS

        // FUNCTIONS
    }

}
