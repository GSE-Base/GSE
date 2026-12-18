package com.gse;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Graphics;
import com.badlogic.gdx.utils.ScreenUtils;
import com.gse.utils.gdx.GdxUtils;
import com.gse.utils.thingl.ThinGLExtended;
import net.raphimc.thingl.ThinGL;

public class MainRenderer extends Game {
    public MainRenderer(Screen screen, boolean immerse) {
        setScreen(screen);

        if (immerse && !GdxUtils.isInImmersionMode()) {
            GdxUtils.toggleImmerseMode();
        }
    }

    @Override
    public void create() {
        long windowHandle = ((Lwjgl3Graphics) Gdx.graphics).getWindow().getWindowHandle();

        // Setup ThinGL, since we use this library for the main rendering logic.
        new ThinGLExtended(windowHandle);
        ThinGL.config().setRestoreVertexArrayBinding(true);
        ThinGL.config().setRestoreProgramBinding(true);
    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0, 1, true);
        super.render();
    }
}
