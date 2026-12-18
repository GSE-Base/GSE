package com.gse.api.object.shapes;

import com.gse.api.object.ObjectApi;
import net.lenni0451.commons.color.Color;

public record Circle(float radius, Color color, boolean outlineOnly) implements ObjectApi {
}
