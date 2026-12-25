package com.example.documents;

public final class TenantContext {

    private static final InheritableThreadLocal<String> CURRENT = new InheritableThreadLocal<>();

    private TenantContext() {
    }

    public static void set(String tenant) {
        CURRENT.set(tenant);
    }

    public static String current() {
        String tenant = CURRENT.get();
        if (tenant == null) {
            throw new IllegalStateException("No current tenant");
        }
        return tenant;
    }
}
