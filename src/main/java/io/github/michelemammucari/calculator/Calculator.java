package io.github.michelemammucari.calculator;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.util.Optional;

public class Calculator {
    JFrame frame = new JFrame();
    private final JButton somma = new JButton("+");
    private final JButton moltiplicazione = new JButton("*");
    private final JButton sottrazione = new JButton("-");
    private final JButton divisione = new JButton("%");
    private final JTextField tf1 = new JTextField(11);
    private final JTextField tf2 = new JTextField(11);
    private final JTextField tf3 = new JTextField(11);
    private final JLabel messaggio = new JLabel(" ");
    private final JPanel rootpanel = new JPanel(new GridBagLayout());

    public Calculator(){
        tf3.setEditable(false);
        buildLayout();
        frame.setTitle("Calculator");
        frame.setSize(350,300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        rootpanel.setBackground(Color.BLACK); //commento

        frame.add(rootpanel);
        somma.addActionListener(e -> calculate(Operation.ADD));
        sottrazione.addActionListener(e -> calculate(Operation.SUBTRACT));
        moltiplicazione.addActionListener(e -> calculate(Operation.MULTIPLY));
        divisione.addActionListener(e -> calculate(Operation.DIVIDE));
    }

    private void calculate(Operation operation) {
        tf3.setText("");
        messaggio.setText(" ");
        Optional<BigDecimal> n1 = readNumber(tf1);
        if (n1.isEmpty()) {
            return;
        }
        Optional<BigDecimal> n2 = readNumber(tf2);
        if (n2.isEmpty()) {
            return;
        }
        try {
            tf3.setText(DecimalText.format(operation.apply(n1.get(), n2.get())));
        } catch (ArithmeticException e) {
            showError(tf2, "Non si può dividere per zero");
        }
    }

    private Optional<BigDecimal> readNumber(JTextField field) {
        Optional<BigDecimal> number = DecimalText.parse(field.getText());
        if (number.isEmpty()) {
            showError(field, field.getText().isBlank() ? "Inserisci un numero" : "Numero non valido");
        }
        return number;
    }

    private void showError(JTextField field, String text) {
        messaggio.setText(text);
        field.requestFocusInWindow();
        field.selectAll();
    }

    private void buildLayout() {
        addToGrid(tf1, 0, 0, 1);
        addToGrid(tf2, 0, 1, 1);
        addToGrid(tf3, 0, 2, 1);
        messaggio.setForeground(Color.WHITE);
        addToGrid(messaggio, 0, 3, 1);
        addToGrid(somma, 1, 0, 1);
        addToGrid(sottrazione, 2, 0, 1);
        addToGrid(moltiplicazione, 1, 1, 2);
        addToGrid(divisione, 2, 1, 2);
    }

    private void addToGrid(JComponent component, int column, int row, int rowSpan) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = column;
        c.gridy = row;
        c.gridheight = rowSpan;
        c.weightx = 1;
        c.weighty = 1;
        rootpanel.add(component, c);
    }
}
