package com.gse.api.object.image;

import com.gse.utils.FileInfo;
import lombok.Builder;
import net.lenni0451.commons.color.Color;

@Builder(toBuilder = true, builderClassName = "Builder")
public record AnimatedImage(FileInfo file, long start, boolean loop, Color color, int width, int height) {
}