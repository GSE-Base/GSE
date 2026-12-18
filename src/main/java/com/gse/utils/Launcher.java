package com.gse.utils;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.gse.MainRenderer;

// Immerse is just full screen, but it sounds cleaner :D
public class Launcher {
    public static MainRenderer WINDOW;

    public static void launch(Screen screen) {
        launch(screen, false);
    }

    public static void launch(Screen screen, boolean immerse) {
        Lwjgl3ApplicationConfiguration configuration = new Lwjgl3ApplicationConfiguration();
        configuration.setTitle("General Scenario Engine");
        configuration.setWindowedMode(1280, 720);
        configuration.setWindowSizeLimits(1280, 720, -1, -1);

        WINDOW = new MainRenderer(screen, immerse);
        new Lwjgl3Application(WINDOW, configuration);
    }
}