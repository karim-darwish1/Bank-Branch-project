// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

/** Optional Swing interface; all banking rules remain in Bank. */
public class BankGUI {
    private final Bank bank = new Bank();
    private final JTextArea output = new JTextArea();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankGUI().show());
    }
    private void show() {
        JFrame frame = new JFrame("Bank Branch System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 520);
        output.setEditable(false);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Admin", adminPanel());
        tabs.addTab("Customer", customerPanel());
        frame.add(tabs, BorderLayout.NORTH);
        frame.add(new JScrollPane(output), BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    private JPanel adminPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 6, 6));
        add(panel, "Open account", () -> {
            String name = ask("Holder name:");
            if (name != null) showResult(bank.openAccount(name));
        });
        add(panel, "Close account", () -> {
            Integer no = askPositive("Account number:");
            if (no != null) showResult(bank.closeAccount(no));
        });
        add(panel, "View accounts", () -> {
            showResult(bank.accounts.toDisplayString());
        });
        add(panel, "Serve next", () -> showResult(bank.serveNext()));
        add(panel, "Undo", () -> showResult(bank.undo()));
        add(panel, "Dashboard", () -> showResult(bank.dashboard()));
        return panel;
    }
    private JPanel customerPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 6, 6));
        add(panel, "Join teller line", () -> {
            Integer no = askPositive("Account number:");
            if (no == null) return;
            String[] options = {"Deposit", "Withdraw"};
            int selected = JOptionPane.showOptionDialog(null, "Transaction type", "Join line",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
            if (selected < 0) return;
            Integer amount = askPositive("Positive whole amount:");
            if (amount != null) showResult(bank.joinLine(no,
                    selected == 0 ? Request.DEPOSIT : Request.WITHDRAW, amount));
        });
        add(panel, "Check balance", () -> {
            Integer no = askPositive("Account number:");
            if (no != null) showResult(bank.checkBalance(no));
        });
        add(panel, "Find transaction", () -> {
            String[] options = {"By account number", "By transaction number"};
            int selected = JOptionPane.showOptionDialog(null, "Search method", "Find transaction",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
            if (selected < 0) return;
            Integer number = askPositive(selected == 0 ? "Account number:" : "Transaction number:");
            if (number == null) return;
            if (selected == 0) {
                Transaction[] found = bank.log.searchByAccount(number);
                if (found.length == 0) showResult("Not found");
                else for (int i = 0; i < found.length; i++) showResult(found[i].toString());
            } else {
                Transaction found = bank.log.searchByTransactionNo(number);
                showResult((found == null ? "Not found" : found.toString())
                        + "\nComparisons: " + bank.log.getLastComparisons());
            }
        });
        return panel;
    }
    private void add(JPanel panel, String label, Runnable action) {
        JButton button = new JButton(label);
        button.addActionListener(event -> action.run());
        panel.add(button);
    }
    private String ask(String prompt) {
        String value = JOptionPane.showInputDialog(null, prompt);
        return value == null ? null : value.trim();
    }
    private Integer askPositive(String prompt) {
        String value = ask(prompt);
        if (value == null) return null;
        try {
            int number = Integer.parseInt(value);
            if (number > 0) return number;
        } catch (NumberFormatException ignored) { }
        showResult("Enter a positive whole number.");
        return null;
    }
    private void showResult(String message) {
        output.append(message + "\n\n");
        output.setCaretPosition(output.getDocument().getLength());
    }
}
