package com.gse.utils.math;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@AllArgsConstructor
@Accessors(fluent = true)
@Getter
@Setter
public class Vec3 {
    public static Vec3 ZERO = new Vec3(0, 0, 0);

    private float x, y, z;
}
