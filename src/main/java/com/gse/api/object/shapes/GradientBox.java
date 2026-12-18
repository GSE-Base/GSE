package com.gse.api.object.shapes;

import com.gse.api.object.ObjectApi;
import net.lenni0451.commons.color.Color;

public record GradientBox(float width, float height, Color color1, Color color2) implements ObjectApi {
}
