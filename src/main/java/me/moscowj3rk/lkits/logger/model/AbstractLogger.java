package me.moscowj3rk.lkits.logger.model;

import org.bukkit.plugin.java.JavaPlugin;

public abstract class AbstractLogger<T extends JavaPlugin> implements ILogger<T> {

    private final Class<?> parentClass;

    protected AbstractLogger(Class<?> parentClass) {
        this.parentClass = parentClass;
    }

    public Class<?> getParentClass() {
        return parentClass;
    }
}
