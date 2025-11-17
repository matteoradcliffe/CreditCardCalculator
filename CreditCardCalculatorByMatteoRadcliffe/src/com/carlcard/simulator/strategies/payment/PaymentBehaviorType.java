package com.carlcard.simulator.strategies.payment;

/**
 * Enumeration of supported high-level payment behavior types.
 * 
 * Each enum constant maps to a concrete PaymentStrategy implementation.
 */

public enum PaymentBehaviorType {
    EARLY_TRANSACTOR,
    WALL_STREET_TRANSACTOR,
    LIGHT_REVOLVER,
    HEAVY_REVOLVER
}