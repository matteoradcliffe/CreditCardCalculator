package com.carlcard.simulator.model.event;

import java.util.Objects;

/**
 * Event object describing a change in the AccountModel.
 * 
 * ModelEvent carries the event type and optional payload so views and
 * controllers can react to model updates.
 */

public final class ModelEvent {

    private final ModelEventType type;
    private final Object payload;

    public ModelEvent(ModelEventType type, Object payload) {
        this.type = Objects.requireNonNull(type, "type cannot be null");
        this.payload = payload;
    }

    public ModelEventType getType() {
        return type;
    }

    public Object getPayload() {
        return payload;
    }
}