package com.example.subscriptions;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private final PricingService pricingService;
    private final EntitlementService entitlementService;

    public SubscriptionController(PricingService pricingService, EntitlementService entitlementService) {
        this.pricingService = pricingService;
        this.entitlementService = entitlementService;
    }

    @GetMapping("/{type}")
    public Map<String, Object> describe(@PathVariable SubscriptionType type) {
        String label = switch (type) {
            case FREE -> "Discovery";
            case STANDARD -> "Standard";
            case PREMIUM -> "Premium";
            default -> "Unknown";
        };
        return Map.of(
                "label", label,
                "price", pricingService.monthlyPrice(type),
                "downloads", entitlementService.downloadsPerMonth(type),
                "offline", entitlementService.offlineAccess(type));
    }
}
