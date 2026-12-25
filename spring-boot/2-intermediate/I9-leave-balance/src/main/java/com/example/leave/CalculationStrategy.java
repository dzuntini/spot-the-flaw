package com.example.leave;

public interface CalculationStrategy<R extends Number> {

    boolean supports(LeaveType type);

    R calculate(CalculationContext context);
}
