package io.github.michelemammucari.calculator;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.math.BigDecimal;
import java.util.Optional;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/** A labelled number input with room for an error message below it. */
final class NumberField extends JPanel {

    private static final String STYLE = "FlatLaf.style";
    private static final String OUTLINE = "JComponent.outline";
    /** Keeps the height of the message line while there is nothing to report. */
    private static final String NO_ERROR = " ";

    final JTextField input = new JTextField(1);
    final JLabel error = new JLabel(NO_ERROR);

    NumberField(String name) {
        super(new BorderLayout(0, 4));
        JLabel label = new JLabel(name);
        label.setLabelFor(input);
        label.putClientProperty(STYLE, "foreground: $Calculator.secondaryForeground");
        input.putClientProperty(STYLE, "font: 140%; margin: 6,10,6,10");
        input.putClientProperty("JTextField.placeholderText", "0");
        error.putClientProperty(STYLE, "font: 92%; foreground: $Calculator.errorForeground");
        error.setMinimumSize(new Dimension(0, error.getPreferredSize().height));
        input.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                clearError();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                clearError();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                clearError();
            }
        });
        add(label, BorderLayout.PAGE_START);
        add(input, BorderLayout.CENTER);
        add(error, BorderLayout.PAGE_END);
    }

    /** The number typed by the user; empty, with the reason shown, if there is none. */
    Optional<BigDecimal> read() {
        Optional<BigDecimal> number = DecimalText.parse(input.getText());
        if (number.isEmpty()) {
            showError(input.getText().isBlank() ? "Inserisci un numero" : "Scrivi un numero, ad esempio 12,5");
        }
        return number;
    }

    void showError(String message) {
        error.setText(message);
        input.putClientProperty(OUTLINE, "error");
        input.getAccessibleContext().setAccessibleDescription(message);
    }

    void clearError() {
        error.setText(NO_ERROR);
        input.putClientProperty(OUTLINE, null);
        input.getAccessibleContext().setAccessibleDescription(null);
    }

    void focusForCorrection() {
        input.requestFocusInWindow();
        input.selectAll();
    }
}
