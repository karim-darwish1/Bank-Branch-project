// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/** Simple Swing screens that call Bank for every banking operation. */
public class BankGUI {
    private final Bank bank = new Bank();
    private final DefaultTableModel accountModel = new DefaultTableModel(
            new Object[]{"Account No", "Holder Name", "Balance"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final DefaultTableModel transactionModel = new DefaultTableModel(
            new Object[]{"Transaction No", "Account No", "Type", "Amount", "Status"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private JLabel statusLabel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankGUI().show());
    }

    private void show() {
        JFrame frame = new JFrame("Bank Branch System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 560);
        frame.setLocationRelativeTo(null);

        JLabel title = new JLabel("  BANK BRANCH SYSTEM     Simple branch dashboard");
        title.setOpaque(true);
        title.setBackground(new Color(10, 22, 40));
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(16, 12, 16, 12));

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Admin", adminScreen());
        tabs.addTab("Customer", customerScreen());
        statusLabel = new JLabel("Ready");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        frame.add(title, BorderLayout.NORTH);
        frame.add(tabs, BorderLayout.CENTER);
        frame.add(statusLabel, BorderLayout.SOUTH);
        refreshTables();
        frame.setVisible(true);
    }

    private JPanel adminScreen() {
        JPanel screen = new JPanel(new BorderLayout(8, 8));
        JPanel actions = new JPanel(new GridLayout(2, 3, 8, 8));
        actions.setBorder(BorderFactory.createEmptyBorder(12, 12, 4, 12));
        addButton(actions, "Open account", this::openAccount);
        addButton(actions, "Close account", this::closeAccount);
        addButton(actions, "Serve next", () -> showResult(bank.serveNext()));
        addButton(actions, "Undo", () -> showResult(bank.undo()));
        addButton(actions, "Dashboard", () -> showResult(bank.dashboard()));
        addButton(actions, "Refresh accounts", this::refreshTables);
        JTable accountTable = new JTable(accountModel);
        screen.add(actions, BorderLayout.NORTH);
        screen.add(new JScrollPane(accountTable), BorderLayout.CENTER);
        return screen;
    }

    private JPanel customerScreen() {
        JPanel screen = new JPanel(new BorderLayout(8, 8));
        JPanel actions = new JPanel(new GridLayout(1, 3, 8, 8));
        actions.setBorder(BorderFactory.createEmptyBorder(12, 12, 4, 12));
        addButton(actions, "Join teller line", this::joinLine);
        addButton(actions, "Check balance", this::checkBalance);
        addButton(actions, "Find transaction", this::findTransaction);
        JTable transactionTable = new JTable(transactionModel);
        screen.add(actions, BorderLayout.NORTH);
        screen.add(new JScrollPane(transactionTable), BorderLayout.CENTER);
        return screen;
    }

    private void openAccount() {
        String name = askText("Customer name:");
        if (name != null) showResult(bank.openAccount(name));
    }

    private void closeAccount() {
        Integer number = askPositive("Account number:");
        if (number != null) showResult(bank.closeAccount(number));
    }

    private void joinLine() {
        Integer accountNo = askPositive("Account number:");
        if (accountNo == null) return;
        Object[] types = {"Deposit", "Withdraw"};
        int choice = JOptionPane.showOptionDialog(null, "Choose request type", "Join teller line",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, types, types[0]);
        if (choice < 0) return;
        Integer amount = askPositive("Amount (positive whole number):");
        if (amount == null) return;
        int type = choice == 0 ? Request.DEPOSIT : Request.WITHDRAW;
        showResult(bank.joinLine(accountNo, type, amount));
    }

    private void checkBalance() {
        Integer accountNo = askPositive("Account number:");
        if (accountNo != null) showResult(bank.checkBalance(accountNo));
    }

    private void findTransaction() {
        Object[] methods = {"By account number", "By transaction number"};
        int method = JOptionPane.showOptionDialog(null, "Choose search method", "Find transaction",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, methods, methods[0]);
        if (method < 0) return;
        Integer number = askPositive(method == 0 ? "Account number:" : "Transaction number:");
        if (number == null) return;
        transactionModel.setRowCount(0);
        if (method == 0) {
            Transaction[] results = bank.log.searchByAccount(number);
            for (int i = 0; i < results.length; i++) addTransactionRow(results[i]);
            showResult(results.length == 0 ? "Not found" : results.length + " transaction(s) found");
        } else {
            Transaction result = bank.log.searchByTransactionNo(number);
            if (result == null) showResult("Not found. Comparisons: " + bank.log.getLastComparisons());
            else {
                addTransactionRow(result);
                showResult("Transaction found. Comparisons: " + bank.log.getLastComparisons());
            }
        }
    }

    private String askText(String prompt) {
        String value = JOptionPane.showInputDialog(null, prompt);
        return value == null ? null : value.trim();
    }

    private Integer askPositive(String prompt) {
        String value = askText(prompt);
        if (value == null) return null;
        try {
            int number = Integer.parseInt(value);
            if (number > 0) return number;
        } catch (NumberFormatException ignored) { }
        showResult("Please enter a positive whole number.");
        return null;
    }

    private void refreshTables() {
        accountModel.setRowCount(0);
        Account[] accounts = bank.accounts.toArray();
        for (int i = 0; i < accounts.length; i++) {
            Account account = accounts[i];
            accountModel.addRow(new Object[]{account.getAccountNo(), account.getHolderName(), account.getBalance()});
        }
        transactionModel.setRowCount(0);
        Transaction[] transactions = bank.log.toArray();
        for (int i = 0; i < transactions.length; i++) addTransactionRow(transactions[i]);
    }

    private void addTransactionRow(Transaction transaction) {
        transactionModel.addRow(new Object[]{transaction.getTransactionNo(), transaction.getAccountNo(),
                transaction.typeName(), transaction.getAmount(), transaction.getStatus()});
    }

    private void addButton(JPanel panel, String label, Runnable action) {
        JButton button = new JButton(label);
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private void showResult(String message) {
        JOptionPane.showMessageDialog(null, message, "Bank Branch System", JOptionPane.INFORMATION_MESSAGE);
        if (statusLabel != null) statusLabel.setText(message.replace('\n', ' '));
        refreshTables();
    }
}
