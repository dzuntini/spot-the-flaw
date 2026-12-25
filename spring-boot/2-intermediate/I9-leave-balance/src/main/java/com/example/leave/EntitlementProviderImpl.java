package com.example.leave;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EntitlementProviderImpl implements EntitlementProvider {

    @Value("${leave.entitlement.annual:25}")
    private Integer annualEntitlement;

    @Override
    public Integer entitlements(LeaveType type) {
        return annualEntitlement;
    }
}
