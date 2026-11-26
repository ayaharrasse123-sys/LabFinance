package com.labfinance.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class BudgetCalculator {

    private BudgetCalculator() {}

    public static BigDecimal remaining(
            BigDecimal budget, BigDecimal expenses) {

        return budget.subtract(expenses);
    }

    public static double utilization(
            BigDecimal budget, BigDecimal expenses) {

        if (budget.signum() == 0) {
            return expenses.signum() > 0 ? 100 : 0;
        }

        return expenses.multiply(BigDecimal.valueOf(100))
            .divide(budget, 1, RoundingMode.HALF_UP)
            .doubleValue();
    }

    public static String status(
            BigDecimal budget, BigDecimal expenses) {

        if (expenses.compareTo(budget) > 0)
            return "Over budget";

        if (budget.signum() == 0)
            return "Healthy";

        if (expenses.compareTo(budget) == 0)
            return "Exhausted";

        if (expenses.multiply(BigDecimal.valueOf(100))
            .compareTo(budget.multiply(BigDecimal.valueOf(80))) >= 0)
            return "Warning";

        return "Healthy";
    }
}
