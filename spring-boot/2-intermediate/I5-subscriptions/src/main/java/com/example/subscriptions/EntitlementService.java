package com.example.subscriptions;

import org.springframework.stereotype.Service;

@Service
public class EntitlementService {

    public int downloadsPerMonth(SubscriptionType type) {
        if (type == SubscriptionType.STANDARD) {
            return 10;
        } else if (type == SubscriptionType.PREMIUM) {
            return 100;
        }
        return 0;
    }

    public boolean offlineAccess(SubscriptionType type) {
        return type.name().equals("PREMIUM");
    }
}
