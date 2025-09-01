package ec.edu.espol;
import javax.swing.SwingUtilities;
public class HuffmanJavaApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HuffmanFrame frame = new HuffmanFrame();
            frame.setVisible(true);
        });
    }
}
