package com.github.skriptdev.addon;

import com.github.skriptdev.skript.plugin.Skript;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

@SuppressWarnings("unused")
public class SampleAddonPlugin extends JavaPlugin {

    private SampleAddon sampleAddon;

    public SampleAddonPlugin(JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        // Do any Hytale mod setup logic here
    }

    @Override
    protected void start() {
        // Register your addon here
        if (!Skript.getInstance().isAcceptingRegistrations()) {
            // If HySkript has already started, you cannot register
            // This shouldn't happen, but it's a safety measure
            return;
        }
        this.sampleAddon = Skript.getInstance().registerAddon(this, SampleAddon.class);
        // HySkript will automatically load your addon when the time is right
    }

    public SampleAddon getAddon() {
        return this.sampleAddon;
    }

}
