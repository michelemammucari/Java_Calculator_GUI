package io.github.michelemammucari.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import javax.swing.JButton;
import javax.swing.JRootPane;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Drives the interface without opening a window. */
class CalculatorPanelTest {

    private CalculatorPanel panel;
    private JRootPane root;

    @BeforeEach
    void createPanel() {
        Theme.DARK.apply();
        panel = new CalculatorPanel(Theme.DARK);
        root = new JRootPane();
        root.setContentPane(panel);
    }

    @ParameterizedTest
    @CsvSource({"ADD, 9.5, 7.5 + 2 =", "SUBTRACT, 5.5, 7.5 − 2 =", "MULTIPLY, 15, 7.5 × 2 =", "DIVIDE, 3.75, 7.5 ÷ 2 ="})
    void showsTheResultOfEachButton(Operation operation, String result, String expression) {
        calculate("7,5", operation, "2");

        assertEquals(result, panel.result.getText());
        assertEquals(expression, panel.resultLabel.getText());
        assertTrue(panel.copyButton.isEnabled());
    }

    @Test
    void replacesTheOldResultWithAnErrorNextToEachWrongField() {
        calculate("1", Operation.ADD, "2");
        calculate("abc", Operation.ADD, "");

        assertEquals("", panel.result.getText());
        assertFalse(panel.copyButton.isEnabled());
        assertEquals("Scrivi un numero, ad esempio 12,5", panel.first.error.getText());
        assertEquals("Inserisci un numero", panel.second.error.getText());
        assertEquals("Inserisci un numero", panel.second.input.getAccessibleContext().getAccessibleDescription());
    }

    @Test
    void explainsThatDividingByZeroIsImpossible() {
        calculate("5", Operation.DIVIDE, "0");

        assertEquals("", panel.result.getText());
        assertEquals("Non si può dividere per zero", panel.second.error.getText());
    }

    @Test
    void clearsTheErrorWhileTheUserTypes() {
        calculate("abc", Operation.ADD, "2");
        panel.first.input.setText("1");

        assertTrue(panel.first.error.getText().isBlank());
    }

    @Test
    void enterRepeatsTheLastOperation() {
        calculate("6", Operation.MULTIPLY, "7");

        JButton defaultButton = root.getDefaultButton();
        assertSame(panel.operationButtons.get(Operation.MULTIPLY), defaultButton);
        panel.second.input.setText("8");
        defaultButton.doClick(0);
        assertEquals("48", panel.result.getText());
    }

    @Test
    void switchesThemeWithoutLosingTheResult() {
        calculate("6", Operation.MULTIPLY, "7");
        panel.themeButton.doClick(0);

        assertEquals("Tema scuro", panel.themeButton.getText());
        assertEquals("42", panel.result.getText());
    }

    @Test
    void namesTheControlsForScreenReaders() {
        assertEquals("Primo numero", panel.first.input.getAccessibleContext().getAccessibleName());
        assertEquals("Secondo numero", panel.second.input.getAccessibleContext().getAccessibleName());
        assertEquals("Risultato", panel.result.getAccessibleContext().getAccessibleName());
        assertEquals("Divisione",
                panel.operationButtons.get(Operation.DIVIDE).getAccessibleContext().getAccessibleName());
    }

    private void calculate(String a, Operation operation, String b) {
        panel.first.input.setText(a);
        panel.second.input.setText(b);
        panel.operationButtons.get(operation).doClick(0);
    }
}
