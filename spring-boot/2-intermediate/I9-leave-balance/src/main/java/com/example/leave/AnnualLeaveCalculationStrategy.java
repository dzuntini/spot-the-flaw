package com.example.leave;

import org.springframework.stereotype.Component;

@Component
public class AnnualLeaveCalculationStrategy extends AbstractCalculationStrategy {

    private final EntitlementProvider entitlementProvider;

    public AnnualLeaveCalculationStrategy(EntitlementProvider entitlementProvider) {
        this.entitlementProvider = entitlementProvider;
    }

    @Override
    public boolean supports(LeaveType type) {
        return type == LeaveType.ANNUAL;
    }

    @Override
    protected Integer entitledDays(CalculationContext context) {
        return entitlementProvider.entitlements(context.getType());
    }

    @Override
    protected Integer daysUsed(CalculationContext context) {
        return context.parameter("daysTaken");
    }
}
