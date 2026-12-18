package com.gse.api.object.image;

import com.gse.utils.FileInfo;
import net.lenni0451.commons.color.Color;

public record Image(FileInfo file, Color color, int width, int height) {
}