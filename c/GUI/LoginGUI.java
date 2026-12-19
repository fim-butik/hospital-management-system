package GUI;

import javax.swing.SwingUtilities;

/** Starts the local demo without a login screen or stored credentials. */
public final class LoginGUI {
    private LoginGUI() {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MenuGUI::new);
    }
}
