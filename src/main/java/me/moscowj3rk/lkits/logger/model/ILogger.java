package me.moscowj3rk.lkits.logger.model;

import org.bukkit.plugin.java.JavaPlugin;

public interface ILogger<T extends JavaPlugin> {

    void info(Class<?> executorClass, String message);

    void error(Class<?> executorClass, String message);

    void warn(Class<?> executorClass, String message);

    T getPlugin();

    default void error(String message) {
        this.error(null, message);
    }

    default void info(String message) {
        this.info(null, message);
    }

    default void warn(String message) {
        this.warn(null, message);
    }

    default void log(LogLevel logLevel, Class<?> executorClass, String message) {
        switch (logLevel){
            case INFO ->   this.info(executorClass, message);
            case WARN ->   this.warn(executorClass, message);
            case ERROR ->  this.error(executorClass, message);
        }
    }

}
