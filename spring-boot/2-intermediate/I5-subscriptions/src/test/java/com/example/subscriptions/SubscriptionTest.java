package com.example.subscriptions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SubscriptionTest {

    private final PricingService pricing = new PricingService();
    private final EntitlementService entitlements = new EntitlementService();

    @Test
    void pricing() {
        assertThat(pricing.monthlyPrice(SubscriptionType.FREE)).isEqualByComparingTo("0");
        assertThat(pricing.monthlyPrice(SubscriptionType.STANDARD)).isEqualByComparingTo("9.99");
        assertThat(pricing.monthlyPrice(SubscriptionType.PREMIUM)).isEqualByComparingTo("19.99");
    }

    @Test
    void entitlements() {
        assertThat(entitlements.downloadsPerMonth(SubscriptionType.STANDARD)).isEqualTo(10);
        assertThat(entitlements.downloadsPerMonth(SubscriptionType.PREMIUM)).isEqualTo(100);
        assertThat(entitlements.offlineAccess(SubscriptionType.PREMIUM)).isTrue();
    }
}
