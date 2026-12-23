import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.SwingUtilities;

public class main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatDarkLaf.setup();
            new Calculator().frame.setVisible(true);
        });
    }
}
