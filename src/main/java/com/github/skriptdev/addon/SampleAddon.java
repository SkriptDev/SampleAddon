package com.github.skriptdev.addon;

import com.github.skriptdev.addon.elements.ElementRegistration;
import com.github.skriptdev.skript.api.skript.addon.HySkriptAddon;
import com.github.skriptdev.skript.plugin.Skript;
import com.github.skriptdev.skript.skriptparser.log.SkriptLogger;
import com.github.skriptdev.skript.skriptparser.registration.SkriptRegistration;

public class SampleAddon extends HySkriptAddon {

    private static SampleAddon INSTANCE;
    private SkriptRegistration reg;

    /**
     * Constructor for addon.
     * You will need to override but don't set the name yourself.
     * This is done internally from your manifest.
     *
     * @param name Name of addon
     */
    public SampleAddon(String name) {
        super(name);
        INSTANCE = this;
    }

    /**
     * This will run when your addon starts loading,
     * right after HySkript itself registers everything,
     * but before variables/scripts are loaded.
     */
    @Override
    public void setup() {
        SkriptLogger logger = Skript.getInstance().getLogger();
        logger.info("Loading SampleAddon");

        // You will need a new registration to register your syntaxes.
        this.reg = new SkriptRegistration(this, logger);

        // Start registering your elements.
        // You don't have to do this in another class,
        // But it helps with organization.
        ElementRegistration.registerElements(this.reg);

        logger.info("SampleAddon loaded");
    }

    @Override
    public void finishedLoading() {
        // This is called after HySkript has loaded everything (Optional).
        // This is a good place to start up any necessary services or tasks.
    }

    @Override
    public void shutdown() {
        // Called when HySkript is shutting down.
        // Good time to clean up whatever you need to.
        INSTANCE = null;
    }

    @Override
    public SkriptRegistration getSkriptRegistration() {
        // Make sure to return your registration here so
        // HySkript can finish registering your elements.
        return this.reg;
    }

    public static SampleAddon getInstance() {
        return INSTANCE;
    }

}
