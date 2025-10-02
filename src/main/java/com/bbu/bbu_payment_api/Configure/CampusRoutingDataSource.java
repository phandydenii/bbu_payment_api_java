package com.bbu.bbu_payment_api.Configure;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

public class CampusRoutingDataSource extends AbstractRoutingDataSource {
    private static final ThreadLocal<String> contextHolder = new ThreadLocal<>();

    public static void setCampusKey(String key) {
        contextHolder.set(key);
    }

    public static void clear() {
        contextHolder.remove();
    }

    @Override
    protected Object determineCurrentLookupKey() {
        return contextHolder.get();
    }
}