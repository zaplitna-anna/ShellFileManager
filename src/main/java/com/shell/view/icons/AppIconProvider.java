package com.shell.view.icons;

import java.util.Objects;

import javafx.scene.image.Image;
import javafx.stage.Stage;

public final class AppIconProvider {

    private static final Image APP_ICON = new Image(
            Objects.requireNonNull(
                    AppIconProvider.class.getResourceAsStream(
                            "/icons/shell-icon.png"
                    ),
                    "Не знайдено іконку програми Shell."
            )
    );

    private AppIconProvider() {
    }

    public static void applyTo(Stage stage) {
        stage.getIcons().setAll(APP_ICON);
    }
}