package com.example.leave;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LeaveBalanceServiceTest {

    @Autowired
    private LeaveBalanceService service;

    @Test
    void subtractsDaysTaken() {
        assertThat(service.balance(10)).isEqualTo(15);
    }
}
