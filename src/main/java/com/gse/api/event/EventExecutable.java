package com.gse.api.event;

import com.gse.renderer.ScenarioRenderer;

public abstract class EventExecutable<T extends EventApi> {
    public void execute(T event, ScenarioRenderer renderer) {
    }
}
