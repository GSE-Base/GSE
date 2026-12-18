package com.gse.renderer;

import com.gse.api.EventBundle;
import com.gse.api.Scenario;
import com.gse.utils.gdx.ExtendableScreen;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ScenarioRenderer extends ExtendableScreen {
    private final Queue<EventBundle> sequences = new ConcurrentLinkedQueue<>();

    public ScenarioRenderer(Scenario scenario) {
        this.sequences.addAll(scenario.sequences());
    }
}
