package me.moscowj3rk.lkits.logger;

import me.moscowj3rk.lkits.logger.impl.SLF4JLogger;
import me.moscowj3rk.lkits.logger.model.ILogger;
import org.slf4j.Logger;

import java.util.HashSet;
import java.util.Set;

public final class LoggerFactory {

    public static Logger FACTORY_LOGGER = org.slf4j.LoggerFactory.getLogger("LoggerFactory");
    public static Set<ILogger<?>> BUILT_LOGGERS = new HashSet<>();

    public static void unregisterLogger(ILogger<?> logger) {
        if (!BUILT_LOGGERS.contains(logger)) return;
        BUILT_LOGGERS.remove(logger);
        FACTORY_LOGGER.info("Unregistered logger: {}", logger);
    }

    public static void unregisterAll() {
        BUILT_LOGGERS.forEach(LoggerFactory::unregisterLogger);
    }

    public static SLF4JBuilder builderSLF4J() {
        return new SLF4JBuilder();
    }

    public static class SLF4JBuilder {
        public SLF4JLogger<?> build(Class<?> clazz, boolean register) {
            final SLF4JLogger<?> logger = new SLF4JLogger<>(clazz);
            if (register) LoggerFactory.BUILT_LOGGERS.add(logger);
            LoggerFactory.FACTORY_LOGGER.info("Built new logger: {}, register: {}", logger.getClass(), register);
            return logger;
        }
    }
}
