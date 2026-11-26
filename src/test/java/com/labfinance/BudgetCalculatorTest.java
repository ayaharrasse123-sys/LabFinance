package com.labfinance;

import com.labfinance.util.BudgetCalculator;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BudgetCalculatorTest {

    private BigDecimal money(String value) {
        return new BigDecimal(value);
    }

    @Test
    void testRemainingBudget() {
        assertEquals(
            money("70000"),
            BudgetCalculator.remaining(
                money("100000"), money("30000"))
        );
    }

    @Test
    void testUtilization() {
        assertEquals(
            30.0,
            BudgetCalculator.utilization(
                money("100000"), money("30000")),
            0.001
        );
    }

    @Test
    void testHealthyBudget() {
        assertEquals("Healthy",
            BudgetCalculator.status(
                money("100000"), money("50000")));
    }

    @Test
    void testWarningThreshold() {
        assertEquals("Warning",
            BudgetCalculator.status(
                money("100000"), money("80000")));
    }

    @Test
    void testExhaustedBudget() {
        assertEquals("Exhausted",
            BudgetCalculator.status(
                money("100000"), money("100000")));
    }

    @Test
    void testOverBudget() {
        assertEquals("Over budget",
            BudgetCalculator.status(
                money("100000"), money("110000")));
    }

    @Test
    void testZeroBudget() {
        assertEquals(0.0,
            BudgetCalculator.utilization(
                money("0"), money("0")),
            0.001);
    }

    @Test
    void testNegativeBalance() {
        assertEquals(
            money("-10000"),
            BudgetCalculator.remaining(
                money("100000"), money("110000"))
        );
    }
}
