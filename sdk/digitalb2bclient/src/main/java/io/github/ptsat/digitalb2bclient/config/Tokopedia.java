package io.github.ptsat.digitalb2bclient.config;

import java.util.concurrent.TimeUnit;

public class Tokopedia {

    private static volatile int connectTimeout = ConfigBuilder.DEFAULT_CONNECT_TIMEOUT;
    private static volatile int readTimeout = ConfigBuilder.DEFAULT_READ_TIMEOUT;
    private static volatile int maxConnectionPool = ConfigBuilder.DEFAULT_MAX_CONNECTION_POOL_SIZE;
    private static volatile int keepAliveDuration = ConfigBuilder.DEFAULT_KEEP_ALIVE_DURATION;
    private static volatile int writeTimeout = ConfigBuilder.DEFAULT_WRITE_TIMEOUT;
    private static volatile TimeUnit httpClientTimeUnit;

    public static int getConnectTimeout() {
        return (connectTimeout < -1) ? ConfigBuilder.DEFAULT_CONNECT_TIMEOUT : connectTimeout;
    }

    public static int getReadTimeout() {
        return (readTimeout < -1) ? ConfigBuilder.DEFAULT_READ_TIMEOUT : readTimeout;
    }

    public static int getMaxConnectionPool() {
        return (maxConnectionPool < -1) ? ConfigBuilder.DEFAULT_MAX_CONNECTION_POOL_SIZE : maxConnectionPool;
    }

    public static int getKeepAliveDuration() {
        return (keepAliveDuration < -1) ? ConfigBuilder.DEFAULT_KEEP_ALIVE_DURATION : keepAliveDuration;
    }

    public static int getWriteTimeout() {
        return (writeTimeout < -1) ? ConfigBuilder.DEFAULT_WRITE_TIMEOUT : writeTimeout;
    }

    public static TimeUnit getHttpClientTimeUnit() {
        return (httpClientTimeUnit != null) ? httpClientTimeUnit : TimeUnit.SECONDS;
    }

    public static void setConnectTimeout(int timeout) {
        connectTimeout = timeout;
    }

    public static void setReadTimeout(int timeout) {
        readTimeout = timeout;
    }

    public static void setMaxConnectionPool(int connectionPool) {
        maxConnectionPool = connectionPool;
    }

    public static void setKeepAliveDuration(int aliveDuration) {
        keepAliveDuration = aliveDuration;
    }

    public static void setWriteTimeout(int timeout) {
        writeTimeout = timeout;
    }

    public static void setHttpClientTimeUnit(TimeUnit timeUnit) {
        httpClientTimeUnit = timeUnit;
    }
}
