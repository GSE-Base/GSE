package com.gse.api.object.shapes;

import com.gse.api.object.ObjectApi;
import net.lenni0451.commons.color.Color;

public record Box(float width, float height, Color color, boolean outlineOnly) implements ObjectApi {
}
