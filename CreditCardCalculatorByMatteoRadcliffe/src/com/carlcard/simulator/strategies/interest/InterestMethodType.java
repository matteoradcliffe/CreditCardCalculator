package com.carlcard.simulator.strategies.interest;

/**
 * Enumeration of supported interest calculation methods.
 * 
 * Each enum constant maps to a concrete InterestCalculationStrategy.
 */

public enum InterestMethodType {
    AVERAGE_DAILY_BALANCE,
    SYNCHRONY_DAILY_COMPOUNDING
}