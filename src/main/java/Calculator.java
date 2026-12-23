import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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

        somma.addActionListener(new ActionListener() {      //pulsante somma
            @Override
            public void actionPerformed(ActionEvent e) {
                String s1 = tf1.getText();
                String s2 = tf2.getText();
                double n1 = Double.parseDouble(s1);
                double n2 = Double.parseDouble(s2);
                double sum = 0.0;
                sum = n1 + n2;
                String result = String.valueOf(sum);
                tf3.setText(result);
            }
        });
        frame.add(rootpanel);
        sottrazione.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s1 = tf1.getText();
                String s2 = tf2.getText();
                double n1 = Double.parseDouble(s1);
                double n2 = Double.parseDouble(s2);
                double sum = 0.0;
                sum = n1 - n2;
                String result = String.valueOf(sum);
                tf3.setText(result);
            }
        });
        moltiplicazione.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s1 = tf1.getText();
                String s2 = tf2.getText();
                double n1 = Double.parseDouble(s1);
                double n2 = Double.parseDouble(s2);
                double sum = 0.0;
                sum = n1 * n2;
                String result = String.valueOf(sum);
                tf3.setText(result);
            }
        });

        divisione.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s1 = tf1.getText();
                String s2 = tf2.getText();
                double n1 = Double.parseDouble(s1);
                double n2 = Double.parseDouble(s2);
                double sum = 0.0;
                sum = n1 / n2;
                String result = String.valueOf(sum);
                tf3.setText(result);
            }
        });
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
