package io.github.michelemammucari.calculator;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRootPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** The calculator itself: two numbers, four operations and a result. */
public final class CalculatorPanel extends JPanel {

    private static final int PREFERRED_WIDTH = 380;
    private static final int MINIMUM_WIDTH = 300;
    private static final int MAXIMUM_WIDTH = 480;
    private static final float RESULT_FONT_SIZE = 34f;
    private static final float SMALLEST_RESULT_FONT_SIZE = 14f;
    private static final float HINT_FONT_SIZE = 13f;
    private static final String STYLE = "FlatLaf.style";
    private static final String COMPACT = "minimumWidth: 0; margin: 3,6,3,6";
    private static final String BUTTON_TYPE = "JButton.buttonType";

    final NumberField first = new NumberField("Primo numero");
    final NumberField second = new NumberField("Secondo numero");
    final JTextField result = new JTextField(1);
    final JLabel resultLabel = new JLabel("Risultato");
    final JButton copyButton = new JButton("Copia");
    final JButton themeButton = new JButton();
    final Map<Operation, JButton> operationButtons = new EnumMap<>(Operation.class);

    private Theme theme;

    public CalculatorPanel(Theme initialTheme) {
        theme = initialTheme;
        for (Operation operation : Operation.values()) {
            operationButtons.put(operation, createOperationButton(operation));
        }
        configureResult();
        configureThemeButton();

        JPanel column = createColumn();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(8, 24, 24, 24));
        add(Box.createVerticalGlue());
        add(column);
        add(Box.createVerticalGlue());
    }

    @Override
    public void addNotify() {
        super.addNotify();
        makeDefault(Operation.ADD);
    }

    @Override
    public Dimension getMinimumSize() {
        return new Dimension(MINIMUM_WIDTH, super.getPreferredSize().height);
    }

    void calculate(Operation operation) {
        makeDefault(operation);
        first.clearError();
        second.clearError();
        showResult("Risultato", "");

        Optional<BigDecimal> a = first.read();
        Optional<BigDecimal> b = second.read();
        if (a.isEmpty() || b.isEmpty()) {
            (a.isEmpty() ? first : second).focusForCorrection();
            return;
        }
        try {
            String value = DecimalText.format(operation.apply(a.get(), b.get()));
            showResult("%s %s %s =".formatted(
                    DecimalText.format(a.get()), operation.symbol(), DecimalText.format(b.get())), value);
        } catch (ArithmeticException e) {
            second.showError("Non si può dividere per zero");
            second.focusForCorrection();
        }
    }

    /** Highlights the operation and lets Enter repeat it. */
    private void makeDefault(Operation operation) {
        JRootPane root = SwingUtilities.getRootPane(this);
        if (root != null) {
            root.setDefaultButton(operationButtons.get(operation));
        }
    }

    private void showResult(String label, String value) {
        resultLabel.setText(label);
        result.setText(value);
        result.setCaretPosition(0);
        copyButton.setEnabled(!value.isEmpty());
        fitResultFont();
    }

    /** Shrinks long results so that they stay readable without scrolling, as far as possible. */
    private void fitResultFont() {
        if (result.getText().isEmpty()) {
            result.setFont(result.getFont().deriveFont(Font.PLAIN, HINT_FONT_SIZE));
            return;
        }
        Insets insets = result.getInsets();
        int available = result.getWidth() - insets.left - insets.right - 2;
        Font font = result.getFont().deriveFont(Font.BOLD, RESULT_FONT_SIZE);
        int needed = result.getFontMetrics(font).stringWidth(result.getText());
        if (available > 0 && needed > available) {
            float size = (float) Math.floor(RESULT_FONT_SIZE * available / needed);
            font = font.deriveFont(Math.max(SMALLEST_RESULT_FONT_SIZE, size));
        }
        result.setFont(font);
    }

    private JButton createOperationButton(Operation operation) {
        JButton button = new JButton(operation.symbol());
        button.putClientProperty(STYLE, "font: 170%; margin: 6,0,8,0; minimumWidth: 0");
        button.setToolTipText(operation.displayName());
        button.getAccessibleContext().setAccessibleName(operation.displayName());
        button.addActionListener(e -> calculate(operation));
        return button;
    }

    private void configureResult() {
        result.setEditable(false);
        result.setFont(UIManager.getFont("Label.font").deriveFont(Font.BOLD, RESULT_FONT_SIZE));
        result.setBorder(BorderFactory.createEmptyBorder());
        // Fixed, so that the rest of the window stays still when the font changes.
        Dimension size = new Dimension(0, result.getPreferredSize().height);
        result.setPreferredSize(size);
        result.setMinimumSize(size);
        result.putClientProperty("JTextField.placeholderText", "Inserisci i numeri e scegli un'operazione");
        fitResultFont();
        result.setOpaque(false);
        result.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                fitResultFont();
            }
        });
        resultLabel.setLabelFor(result);
        resultLabel.putClientProperty(STYLE, "foreground: $Calculator.secondaryForeground");
        copyButton.putClientProperty(BUTTON_TYPE, "borderless");
        copyButton.putClientProperty(STYLE, COMPACT);
        copyButton.setToolTipText("Copia il risultato");
        copyButton.setEnabled(false);
        copyButton.addActionListener(e -> Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new StringSelection(result.getText()), null));
    }

    private void configureThemeButton() {
        themeButton.setText(theme.opposite().displayName());
        themeButton.putClientProperty(BUTTON_TYPE, "borderless");
        themeButton.putClientProperty(STYLE, COMPACT);
        themeButton.addActionListener(e -> {
            theme = theme.opposite();
            theme.apply();
            themeButton.setText(theme.opposite().displayName());
        });
    }

    private JPanel createColumn() {
        JLabel title = new JLabel("Calcolatrice");
        title.putClientProperty(STYLE, "font: bold 140%");

        JPanel operations = new JPanel(new GridLayout(1, 0, 8, 0));
        operationButtons.values().forEach(operations::add);

        JPanel column = new JPanel(new GridBagLayout());
        addRow(column, row(title, themeButton), 0);
        addRow(column, first, 16);
        addRow(column, second, 10);
        addRow(column, operations, 12);
        addRow(column, row(resultLabel, copyButton), 20);
        addRow(column, result, 2);

        Dimension preferred = column.getPreferredSize();
        column.setPreferredSize(new Dimension(PREFERRED_WIDTH, preferred.height));
        column.setMaximumSize(new Dimension(MAXIMUM_WIDTH, preferred.height));
        column.setAlignmentX(Component.CENTER_ALIGNMENT);
        return column;
    }

    /** A line of text that gives way, when space is short, to the button on its right. */
    private static JPanel row(JLabel label, JButton button) {
        JPanel row = new JPanel(new BorderLayout(8, 0));
        label.setMinimumSize(new Dimension(0, label.getPreferredSize().height));
        row.add(label, BorderLayout.CENTER);
        row.add(button, BorderLayout.LINE_END);
        row.setMinimumSize(new Dimension(0, row.getPreferredSize().height));
        return row;
    }

    private static void addRow(JPanel column, JComponent component, int spaceAbove) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(spaceAbove, 0, 0, 0);
        column.add(component, c);
    }
}
