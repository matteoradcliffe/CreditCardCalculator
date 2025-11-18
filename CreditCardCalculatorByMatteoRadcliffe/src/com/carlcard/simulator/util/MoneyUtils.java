package com.carlcard.simulator.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Utility class for money-related helper methods.
 * 
 * MoneyUtils centralizes rounding, formatting, and monetary calculations
 * to ensure consistent financial behavior across the application.
 */

public final class MoneyUtils {

    private MoneyUtils() {
        // prevent instantiation
    }

    public static BigDecimal roundToCents(BigDecimal value) {
        if (value == null) return BigDecimal.ZERO;
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    public static String formatCurrency(BigDecimal value) {
        if (value == null) return "$0.00";
        NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.US);
        return formatter.format(roundToCents(value));
    }
}