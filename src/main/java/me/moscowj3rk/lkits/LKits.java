package me.moscowj3rk.lkits;

import me.moscowj3rk.lkits.logger.LoggerFactory;
import me.moscowj3rk.lkits.logger.impl.SLF4JLogger;
import org.bukkit.plugin.java.JavaPlugin;

public final class LKits extends JavaPlugin {

    private SLF4JLogger<?> logger;

    @Override
    public void onEnable() {
        this.logger = LoggerFactory.builderSLF4J().build(this.getClass(), true);

    }

    @Override
    public void onDisable() {
        LoggerFactory.unregisterAll();
    }

    public SLF4JLogger<?> getLogger2() {
        return logger;
    }
}
