package io.github.michelemammucari.calculator;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;

/** The two looks of the application; their colors live in the {@code themes} resource folder. */
public enum Theme {
    DARK("Tema scuro"),
    LIGHT("Tema chiaro");

    static {
        FlatLaf.registerCustomDefaultsSource(Theme.class.getPackageName() + ".themes");
    }

    private final String displayName;

    Theme(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }

    public Theme opposite() {
        return this == DARK ? LIGHT : DARK;
    }

    /** Applies the theme, also to the windows that are already open. */
    public void apply() {
        if (this == DARK) {
            FlatDarkLaf.setup();
        } else {
            FlatLightLaf.setup();
        }
        FlatLaf.updateUI();
    }
}
