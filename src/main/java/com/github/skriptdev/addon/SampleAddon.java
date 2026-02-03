package com.github.skriptdev.addon;

import com.github.skriptdev.skript.api.skript.addon.HySkriptAddon;
import com.github.skriptdev.skript.plugin.Skript;
import com.github.skriptdev.skript.skriptparser.log.SkriptLogger;
import com.github.skriptdev.skript.skriptparser.registration.SkriptRegistration;

public class SampleAddon extends HySkriptAddon {

    private SkriptRegistration reg;

    public SampleAddon(String name) {
        super(name);
    }

    @Override
    public void setup() {
        SkriptLogger logger = Skript.getInstance().getLogger();
        this.reg = new SkriptRegistration(this);
        logger.info("TestAddon loaded");
    }

    @Override
    public void shutdown() {

    }

    @Override
    public SkriptRegistration getSkriptRegistration() {
        return this.reg;
    }

}
