package it.polimi.ingsw.lb03.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * A simple logger class that can be used to print messages to the console with different log levels
 * The log level can be set to DEBUG, INFO, WARN or ERROR
 * <p>
 * The logger will print the log level, the current date and time, the class and method name of the caller and the message
 */
public final class Logger {
    public static final Logger log = getInstance();

    public enum LogLevel {
        DEBUG,
        INFO,
        WARN,
        ERROR
    }

    private static final String ANSI_BOLD = "\u001B[1m";
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_ITALIC = "\u001B[3m";

    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_CYAN = "\u001B[36m";
    private static final String ANSI_GRAY = "\u001B[37m";

    private static Logger instance;
    private LogLevel logLevel;
    private String prefix;

    private Logger() {
        logLevel = LogLevel.DEBUG;
    }

    /**
     * Create a new logger with a custom prefix
     * Keep in mind the the log level will be the same as the global log level
     *
     * @param prefix the prefix to use in the log messages
     */
    public Logger(String prefix) {
        logLevel = instance.logLevel;
        this.prefix = prefix;
    }

    private static Logger getInstance() {
        if (instance != null) {
            return instance;
        }
        synchronized (Logger.class) {
            instance = new Logger();
        }
        return instance;
    }

    public void setLogLevel(LogLevel level) {
        logLevel = level;
    }

    /**
     * @return the class and method name of the caller
     */
    private String getCallerInfo() {
        StackTraceElement caller = Thread.currentThread().getStackTrace()[4];
        String className = caller.getClassName();
        String simpleClassName = className.substring(className.lastIndexOf('.') + 1);
        return String.format("%s::%s", simpleClassName, caller.getMethodName());
    }

    private String styleMessage(String message, String color) {
        return color + ANSI_BOLD + message + ANSI_RESET;
    }

    private String formatLog(String level, Object message) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd:HH:mm:ss");
        String formattedDateTime = LocalDateTime.now().format(formatter);
        if (prefix != null) {
            String styledPrefix = ANSI_GRAY + ANSI_ITALIC + prefix + ANSI_RESET;
            return String.format("[%s] [%s] [%s] [%s] %s", level, formattedDateTime, styledPrefix, getCallerInfo(), message);
        }
        return String.format("[%s] [%s] [%s] %s", level, formattedDateTime, getCallerInfo(), message);
    }

    /**
     * Print a debug information message
     * Only prints if the log level is set to DEBUG or lower
     */
    public void Debug(Object message) {
        if (instance.logLevel.ordinal() > LogLevel.DEBUG.ordinal()) {
            return;
        }

        System.out.println(formatLog(styleMessage(LogLevel.DEBUG.toString(), ANSI_CYAN), message));
    }

    /**
     * Print an information message
     * Only prints if the log level is set to INFO or lower
     */
    public void Info(Object message) {
        if (instance.logLevel.ordinal() > LogLevel.INFO.ordinal()) {
            return;
        }

        System.out.println(formatLog(styleMessage(LogLevel.INFO.toString(), ANSI_BLUE), message));
    }

    /**
     * Print a warning message
     * Only prints if the log level is set to WARN or lower
     */
    public void Warn(Object message) {
        if (instance.logLevel.ordinal() > LogLevel.WARN.ordinal()) {
            return;
        }

        System.out.println(formatLog(styleMessage(LogLevel.WARN.toString(), ANSI_YELLOW), message));
    }

    /**
     * Print an error message
     * Only prints if the log level is set to ERROR or lower
     */
    public void Error(Object message) {
        if (instance.logLevel.ordinal() > LogLevel.ERROR.ordinal()) {
            return;
        }

        System.err.println(formatLog(LogLevel.ERROR.toString(), message));
    }
}