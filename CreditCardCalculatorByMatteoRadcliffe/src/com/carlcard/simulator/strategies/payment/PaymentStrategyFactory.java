package com.carlcard.simulator.strategies.payment;

/**
 * Factory for creating PaymentStrategy instances from a PaymentBehaviorType.
 * 
 * Centralizes the mapping from configuration to concrete strategy classes,
 * simplifying controller and model code.
 */

public final class PaymentStrategyFactory {

    private PaymentStrategyFactory() {
        // prevent instantiation
    }

    public static PaymentStrategy create(PaymentBehaviorType type) {
        switch (type) {
            case EARLY_TRANSACTOR:
                return new EarlyTransactorStrategy();
            case WALL_STREET_TRANSACTOR:
                return new WallStreetTransactorStrategy();
            case LIGHT_REVOLVER:
                return new LightRevolverStrategy();
            case HEAVY_REVOLVER:
                return new HeavyRevolverStrategy();
            default:
                throw new IllegalArgumentException("Unknown PaymentBehaviorType: " + type);
        }
    }
}