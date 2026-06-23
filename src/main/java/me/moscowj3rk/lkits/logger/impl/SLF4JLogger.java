package me.moscowj3rk.lkits.logger.impl;

import me.moscowj3rk.lkits.logger.model.AbstractLogger;
import org.bukkit.plugin.java.JavaPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SLF4JLogger<T extends JavaPlugin> extends AbstractLogger<T> {

    private final Logger logger;

    public SLF4JLogger(final Class<?> parentClass) {
        super(parentClass);
        this.logger = LoggerFactory.getLogger(this.getParentClass());
    }

    @Override
    public void info(Class<?> executorClass, String message) {
        this.logger.info("{}{}", executorClass == null ? "" : "(Executor: " + executorClass.getName() + ") ", message);
    }

    @Override
    public void error(Class<?> executorClass, String message) {
        this.logger.error("{}{}", executorClass == null ? "" : "(Executor: " + executorClass.getName() + ") ", message);
    }

    @Override
    public void warn(Class<?> executorClass, String message) {
        this.logger.warn("{}{}", executorClass == null ? "" : "(Executor: " + executorClass.getName() + ") ", message);
    }

    @Override
    public T getPlugin() {
        return null;
    }

    public Logger getLogger() {
        return logger;
    }
}
