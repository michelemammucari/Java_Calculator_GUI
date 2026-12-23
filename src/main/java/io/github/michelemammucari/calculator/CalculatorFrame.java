package io.github.michelemammucari.calculator;

import java.awt.Dimension;
import java.awt.Insets;
import javax.swing.JFrame;
import javax.swing.JRootPane;
import javax.swing.WindowConstants;

/** The main window. */
final class CalculatorFrame extends JFrame {

    CalculatorFrame(Theme theme) {
        super("Calcolatrice");
        // On macOS the title bar takes the color of the content instead of the system appearance.
        // The panel shows the title, because the system could draw it in an unreadable color.
        JRootPane root = getRootPane();
        root.putClientProperty("apple.awt.transparentTitleBar", true);
        root.putClientProperty("apple.awt.windowTitleVisible", false);

        CalculatorPanel panel = new CalculatorPanel(theme);
        setContentPane(panel);
        panel.addPropertyChangeListener("background", e -> setBackground(panel.getBackground()));
        setBackground(panel.getBackground());
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        pack();
        Insets insets = getInsets();
        Dimension minimum = panel.getMinimumSize();
        setMinimumSize(new Dimension(
                minimum.width + insets.left + insets.right,
                minimum.height + insets.top + insets.bottom));
        setLocationRelativeTo(null);
        panel.first.input.requestFocusInWindow();
    }
}
