package com.carlcard.simulator.model.event;

/**
 * Listener interface for receiving notifications about AccountModel changes.
 * 
 * Implementations are typically views or controllers that need to update
 * in response to model events.
 */

public interface ModelListener {
    void modelChanged(ModelEvent event);
}