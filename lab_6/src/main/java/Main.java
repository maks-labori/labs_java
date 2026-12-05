
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && "--selftest".equals(args[0])) {
            Catalog.selfTest();
            return;
        }
        SwingUtilities.invokeLater(() -> new StaffWindow().setVisible(true));
    }
}
