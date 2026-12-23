package io.github.michelemammucari.calculator;

import javax.swing.SwingUtilities;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        // Must be set before AWT starts: it is the name shown in the macOS menu bar.
        System.setProperty("apple.awt.application.name", "Calcolatrice");
        SwingUtilities.invokeLater(() -> {
            Theme.DARK.apply();
            new CalculatorFrame(Theme.DARK).setVisible(true);
        });
    }
}
