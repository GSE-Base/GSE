package com.gse.utils.gdx;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;

public class GdxUtils {
    private static boolean IMMERSION_MODE;
    private static int OLD_WIDTH = 1280, OLD_HEIGHT = 720;

    // This is just for full screen, but immerse sounds better.
    public static void toggleImmerseMode() {
        if (IMMERSION_MODE) {
            Gdx.graphics.setUndecorated(false);
            Gdx.graphics.setWindowedMode(OLD_WIDTH, OLD_HEIGHT);
        } else {
            OLD_WIDTH = Gdx.graphics.getWidth();
            OLD_HEIGHT = Gdx.graphics.getHeight();

            Gdx.graphics.setUndecorated(true);
            Graphics.DisplayMode displayMode = Gdx.graphics.getDisplayMode();

            // The height needs to be larger by 1 pixel to stop flicking for some reason....
            Gdx.graphics.setWindowedMode(displayMode.width, displayMode.height + 1);
        }

        IMMERSION_MODE = !IMMERSION_MODE;
    }

    public static boolean isInImmersionMode() {
        return IMMERSION_MODE;
    }
}
