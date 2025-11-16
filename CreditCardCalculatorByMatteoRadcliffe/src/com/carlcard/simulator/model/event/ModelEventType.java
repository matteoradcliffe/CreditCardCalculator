package com.carlcard.simulator.model.event;

/**
 * Enumeration of all supported model event types.
 * 
 * ModelEventType values allow listeners to react differently to various
 * changes in the model.
 */

public enum ModelEventType {
    FILE_LOADED,
    SIMULATION_COMPLETED,
    STATEMENT_SELECTED,
    ERROR_OCCURRED
}