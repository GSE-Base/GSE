package com.gse.api;

import com.gse.api.event.EventApi;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class EventBundle {
    private final long time; // How long this bundle have to wait before running the bundled events.
    private final List<EventApi> events = new ArrayList<>();
}
