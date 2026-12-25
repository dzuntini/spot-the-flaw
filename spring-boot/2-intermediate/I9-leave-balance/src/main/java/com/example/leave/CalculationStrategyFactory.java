package com.example.leave;

import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class CalculationStrategyFactory {

    private final List<CalculationStrategy<Integer>> strategies;

    public CalculationStrategyFactory(List<CalculationStrategy<Integer>> strategies) {
        this.strategies = strategies;
    }

    public CalculationStrategy<Integer> get(LeaveType type) {
        return strategies.stream()
                .filter(strategy -> strategy.supports(type))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No strategy for " + type));
    }
}
