// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

import javax.swing.*;

/**
 * Member 7 (BONUS): Swing GUI. Must reuse Bank (no duplicated logic).
 * Run with: java BankGUI
 */
public class BankGUI {
    private Bank bank = new Bank();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankGUI().show());
    }

    private void show() {
        JFrame frame = new JFrame("Bank Branch System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        // TODO: JTabbedPane with Admin tab and Customer tab
        //       Admin: open/close account, serve next, undo, dashboard, accounts table
        //       Customer: join line, check balance, search transactions
        //       Show message dialogs from Bank return values; validate text fields (no crash)
        frame.setVisible(true);
    }
}
