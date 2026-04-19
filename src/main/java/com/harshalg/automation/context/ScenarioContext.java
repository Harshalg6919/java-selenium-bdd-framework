package com.harshalg.automation.context;

import java.util.HashMap;
import java.util.Map;

/**
 * Shared state for a single scenario. Cucumber PicoContainer DI injects this
 * into each step definition class, giving all steps in one scenario access
 * to the same instance. Used for cross-step data passing (e.g. auth token
 * from AuthSteps consumed by BookingSteps).
 */
public class ScenarioContext {

    private final Map<String, Object> data = new HashMap<>();

    public void set(String key, Object value) {
        data.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) data.get(key);
    }

    public boolean has(String key) {
        return data.containsKey(key);
    }

    public void clear() {
        data.clear();
    }
}
