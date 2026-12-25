package com.example.leave;

import java.util.HashMap;
import java.util.Map;

public class CalculationContext {

    private final LeaveType type;
    private final Map<String, Object> parameters;

    private CalculationContext(Builder builder) {
        this.type = builder.type;
        this.parameters = builder.parameters;
    }

    public LeaveType getType() { return type; }

    @SuppressWarnings("unchecked")
    public <T> T parameter(String key) {
        return (T) parameters.get(key);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private LeaveType type;
        private final Map<String, Object> parameters = new HashMap<>();

        public Builder type(LeaveType type) {
            this.type = type;
            return this;
        }

        public Builder parameter(String key, Object value) {
            parameters.put(key, value);
            return this;
        }

        public CalculationContext build() {
            return new CalculationContext(this);
        }
    }
}
