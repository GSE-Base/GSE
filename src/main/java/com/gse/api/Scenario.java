package com.gse.api;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;

@Builder(builderClassName = "Builder", toBuilder = true)
@Accessors(fluent = true)
@Getter
@Setter
public class Scenario {
    private String name;
    private final List<EventBundle> sequences = new ArrayList<>();
}
