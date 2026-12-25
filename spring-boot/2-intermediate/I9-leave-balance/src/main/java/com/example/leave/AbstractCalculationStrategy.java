package com.example.leave;

public abstract class AbstractCalculationStrategy implements CalculationStrategy<Integer> {

    @Override
    public final Integer calculate(CalculationContext context) {
        beforeCalculation(context);
        Integer result = entitledDays(context) - daysUsed(context);
        return afterCalculation(context, result);
    }

    protected void beforeCalculation(CalculationContext context) {
    }

    protected Integer afterCalculation(CalculationContext context, Integer result) {
        return result;
    }

    protected abstract Integer entitledDays(CalculationContext context);

    protected abstract Integer daysUsed(CalculationContext context);
}
