import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class Calculator {
    JFrame frame = new JFrame();
    private final JButton somma = new JButton("+");
    private final JButton moltiplicazione = new JButton("*");
    private final JButton sottrazione = new JButton("-");
    private final JButton divisione = new JButton("%");
    private final JTextField tf1 = new JTextField(11);
    private final JTextField tf2 = new JTextField(11);
    private final JTextField tf3 = new JTextField(11);
    private final JPanel rootpanel = new JPanel(new GridBagLayout());

    public Calculator(){
        buildLayout();
        frame.setTitle("Calculator");
        frame.setSize(350,300);
        rootpanel.setBackground(Color.BLACK); //commento

        frame.add(rootpanel);
        somma.addActionListener(e -> calculate(Operation.ADD));
        sottrazione.addActionListener(e -> calculate(Operation.SUBTRACT));
        moltiplicazione.addActionListener(e -> calculate(Operation.MULTIPLY));
        divisione.addActionListener(e -> calculate(Operation.DIVIDE));
    }

    private void calculate(Operation operation) {
        BigDecimal n1 = DecimalText.parse(tf1.getText()).orElseThrow();
        BigDecimal n2 = DecimalText.parse(tf2.getText()).orElseThrow();
        tf3.setText(DecimalText.format(operation.apply(n1, n2)));
    }

    private void buildLayout() {
        addToGrid(tf1, 0, 0, 1);
        addToGrid(tf2, 0, 1, 1);
        addToGrid(tf3, 0, 2, 1);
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
