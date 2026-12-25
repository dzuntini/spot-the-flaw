package com.example.leave;

import org.springframework.stereotype.Service;

@Service
public class LeaveBalanceServiceImpl implements LeaveBalanceService {

    private final CalculationStrategyFactory factory;

    public LeaveBalanceServiceImpl(CalculationStrategyFactory factory) {
        this.factory = factory;
    }

    @Override
    public Integer balance(int daysTaken) {
        CalculationContext context = CalculationContext.builder()
                .type(LeaveType.ANNUAL)
                .parameter("daysTaken", daysTaken)
                .build();
        return factory.get(context.getType()).calculate(context);
    }
}
