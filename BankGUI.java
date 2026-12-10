// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/** A Swing dashboard that sends every operation to the existing Bank class. */
public class BankGUI {
    private static final Color NAVY = new Color(10, 22, 40);
    private static final Color NAVY_LIGHT = new Color(18, 34, 68);
    private static final Color BLUE = new Color(30, 77, 140);
    private static final Color PAGE_BACKGROUND = new Color(240, 242, 245);
    private static final Color TEXT = new Color(26, 43, 74);
    private static final Color MUTED = new Color(107, 122, 153);

    private final Bank bank = new Bank();
    private final CardLayout pageLayout = new CardLayout();
    private final JPanel pages = new JPanel(pageLayout);
    private final JLabel pageTitle = new JLabel("Dashboard");
    private final JLabel breadcrumb = new JLabel("Bank Branch / Overview");
    private final JLabel status = new JLabel("Ready");

    private final DefaultTableModel accountModel = createTableModel(
            "Account No", "Holder Name", "Balance (EGP)");
    private final DefaultTableModel queueModel = createTableModel(
            "Position", "Account No", "Request", "Amount (EGP)");
    private final DefaultTableModel transactionModel = createTableModel(
            "Transaction No", "Account No", "Type", "Amount (EGP)", "Status");
    private final DefaultTableModel recentModel = createTableModel(
            "Transaction No", "Account No", "Type", "Amount (EGP)", "Status");

    private final JLabel[] statistics = new JLabel[4];
    private JLabel branchDetails;
    private JTable accountTable;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankGUI().showWindow());
    }

    private void showWindow() {
        JFrame frame = new JFrame("Bank Branch System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(1000, 680));
        frame.setSize(1240, 800);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        pages.setBackground(PAGE_BACKGROUND);
        pages.add(createDashboardPage(), "dashboard");
        pages.add(createAccountsPage(), "accounts");
        pages.add(createQueuePage(), "queue");
        pages.add(createTransactionsPage(), "transactions");

        frame.add(createSidebar(), BorderLayout.WEST);
        frame.add(createHeader(), BorderLayout.NORTH);
        frame.add(pages, BorderLayout.CENTER);

        status.setForeground(MUTED);
        status.setFont(new Font("SansSerif", Font.PLAIN, 12));
        status.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        frame.add(status, BorderLayout.SOUTH);

        refreshTables();
        frame.setVisible(true);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(235, 0));

        JLabel brand = new JLabel("  BANK BRANCH\n  BRANCH MANAGEMENT");
        brand.setOpaque(true);
        brand.setBackground(NAVY_LIGHT);
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("SansSerif", Font.BOLD, 16));
        brand.setBorder(BorderFactory.createEmptyBorder(22, 12, 22, 8));
        sidebar.add(brand, BorderLayout.NORTH);

        JPanel navigation = new JPanel(new GridLayout(0, 1));
        navigation.setBackground(NAVY);
        addSection(navigation, "OVERVIEW");
        addNavigationButton(navigation, "Dashboard", "dashboard", "Dashboard",
                "Bank Branch / Overview");
        addSection(navigation, "BRANCH OPERATIONS");
        addNavigationButton(navigation, "Open Account", null, null, null, this::openAccount);
        addNavigationButton(navigation, "Account List", "accounts", "Account List",
                "Bank Branch / Accounts");
        addNavigationButton(navigation, "Teller Queue", "queue", "Teller Queue",
                "Bank Branch / Customer Requests");
        addNavigationButton(navigation, "Deposit Request", null, null, null,
                () -> joinTellerLine(Request.DEPOSIT));
        addNavigationButton(navigation, "Withdraw Request", null, null, null,
                () -> joinTellerLine(Request.WITHDRAW));
        addNavigationButton(navigation, "Check Balance", null, null, null, this::checkBalance);
        addNavigationButton(navigation, "Serve Next Customer", null, null, null,
                () -> showResult(bank.serveNext()));
        addSection(navigation, "HISTORY");
        addNavigationButton(navigation, "Transaction History", "transactions",
                "Transaction History", "Bank Branch / Transactions");
        addNavigationButton(navigation, "Find Transaction", null, null, null,
                this::findTransaction);
        sidebar.add(new JScrollPane(navigation), BorderLayout.CENTER);

        JPanel footer = new JPanel(new GridLayout(0, 1));
        footer.setBackground(NAVY);
        JLabel footerText = new JLabel("  Data Structures Project");
        footerText.setForeground(new Color(190, 200, 220));
        footer.add(footerText);
        addNavigationButton(footer, "Undo Last Transaction", null, null, null,
                () -> showResult(bank.undo()));
        sidebar.add(footer, BorderLayout.SOUTH);
        return sidebar;
    }

    private void addSection(JPanel panel, String text) {
        JLabel label = new JLabel("  " + text);
        label.setForeground(MUTED);
        label.setFont(new Font("SansSerif", Font.BOLD, 10));
        label.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 5));
        panel.add(label);
    }

    private void addNavigationButton(JPanel panel, String text, String page,
            String title, String path) {
        addNavigationButton(panel, text, page, title, path, null);
    }

    private void addNavigationButton(JPanel panel, String text, String page,
            String title, String path, Runnable action) {
        JButton button = new JButton("  " + text);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setForeground(new Color(220, 228, 240));
        button.setBackground(NAVY);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 8));
        button.addActionListener(event -> {
            if (page != null) showPage(page, title, path);
            else action.run();
        });
        panel.add(button);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(13, 24, 13, 24));

        JPanel titles = new JPanel(new GridLayout(2, 1));
        titles.setOpaque(false);
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 19));
        pageTitle.setForeground(TEXT);
        breadcrumb.setForeground(MUTED);
        titles.add(pageTitle);
        titles.add(breadcrumb);
        header.add(titles, BorderLayout.WEST);

        JLabel branchTag = new JLabel("LOCAL BRANCH");
        branchTag.setForeground(BLUE);
        branchTag.setFont(new Font("SansSerif", Font.BOLD, 11));
        header.add(branchTag, BorderLayout.EAST);
        return header;
    }

    private JPanel createDashboardPage() {
        JPanel page = createPagePanel();

        JPanel welcome = new JPanel(new BorderLayout());
        welcome.setBackground(NAVY);
        welcome.setBorder(BorderFactory.createEmptyBorder(22, 26, 22, 26));
        JLabel welcomeText = new JLabel("<html><b style='font-size:18px;color:white'>"
                + "Welcome to Bank Branch</b><br><span style='color:#A8B8D8'>"
                + "Manage accounts and serve customer requests from one place."
                + "</span></html>");
        welcome.add(welcomeText, BorderLayout.WEST);
        page.add(welcome);

        JPanel stats = new JPanel(new GridLayout(1, 4, 14, 0));
        stats.setOpaque(false);
        String[] captions = {"Total Accounts", "Customers Waiting", "Transactions",
            "Total Balance (EGP)"};
        for (int i = 0; i < statistics.length; i++) {
            JPanel card = createCard();
            statistics[i] = new JLabel("0");
            statistics[i].setFont(new Font("SansSerif", Font.BOLD, 23));
            statistics[i].setForeground(TEXT);
            JLabel caption = new JLabel(captions[i]);
            caption.setForeground(MUTED);
            card.add(statistics[i]);
            card.add(caption);
            stats.add(card);
        }
        page.add(stats);

        branchDetails = new JLabel();
        branchDetails.setOpaque(true);
        branchDetails.setBackground(Color.WHITE);
        branchDetails.setBorder(BorderFactory.createEmptyBorder(15, 18, 15, 18));
        page.add(branchDetails);

        JPanel lower = new JPanel(new GridLayout(1, 2, 18, 0));
        lower.setOpaque(false);

        JPanel quickActions = createCard();
        quickActions.add(createHeading("Quick Actions", "Frequently used branch operations"));
        addActionButton(quickActions, "Open Account", BLUE, this::openAccount);
        addActionButton(quickActions, "Deposit Request", new Color(26, 122, 74),
                () -> joinTellerLine(Request.DEPOSIT));
        addActionButton(quickActions, "Withdraw Request", new Color(190, 130, 20),
                () -> joinTellerLine(Request.WITHDRAW));
        addActionButton(quickActions, "Serve Next Customer", new Color(112, 48, 150),
                () -> showResult(bank.serveNext()));

        JPanel recentCard = createCard();
        recentCard.add(createHeading("Recent Transactions", "Latest branch activity"));
        JTable recentTable = createTable(recentModel);
        recentCard.add(new JScrollPane(recentTable));
        lower.add(quickActions);
        lower.add(recentCard);
        page.add(lower);
        return page;
    }

    private JPanel createAccountsPage() {
        JPanel page = createPagePanel();
        JPanel card = createCard();
        card.add(createHeading("Accounts", "All open accounts at this branch"));
        addActionButton(card, "Open Account", BLUE, this::openAccount);
        addActionButton(card, "Close Selected Account", new Color(90, 105, 130),
                this::closeSelectedAccount);
        accountTable = createTable(accountModel);
        card.add(new JScrollPane(accountTable));
        page.add(card);
        return page;
    }

    private JPanel createQueuePage() {
        JPanel page = createPagePanel();
        JPanel card = createCard();
        card.add(createHeading("Teller Queue", "Requests are displayed in first-in, first-out order"));
        addActionButton(card, "Serve Next Customer", BLUE, () -> showResult(bank.serveNext()));
        JTable queueTable = createTable(queueModel);
        queueTable.setAutoCreateRowSorter(false);
        card.add(new JScrollPane(queueTable));
        page.add(card);
        return page;
    }

    private JPanel createTransactionsPage() {
        JPanel page = createPagePanel();
        JPanel card = createCard();
        card.add(createHeading("Transaction History", "Completed and reversed transactions"));
        addActionButton(card, "Find Transaction", BLUE, this::findTransaction);
        card.add(new JScrollPane(createTable(transactionModel)));
        page.add(card);
        return page;
    }

    private JPanel createPagePanel() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 16));
        panel.setBackground(PAGE_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));
        return panel;
    }

    private JPanel createCard() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 9));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 226, 237)),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)));
        return panel;
    }

    private JLabel createHeading(String title, String subtitle) {
        return new JLabel("<html><b style='font-size:14px;color:#1A2B4A'>" + title
                + "</b><br><span style='color:#6B7A99'>" + subtitle + "</span></html>");
    }

    private JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setForeground(TEXT);
        table.setAutoCreateRowSorter(true);
        table.getTableHeader().setBackground(new Color(248, 249, 252));
        table.getTableHeader().setForeground(MUTED);
        return table;
    }

    private void addActionButton(JPanel panel, String text, Color color, Runnable action) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.addActionListener(event -> action.run());
        panel.add(button);
    }

    private DefaultTableModel createTableModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private void showPage(String page, String title, String path) {
        pageTitle.setText(title);
        breadcrumb.setText(path);
        pageLayout.show(pages, page);
        refreshTables();
    }

    private void refreshTables() {
        accountModel.setRowCount(0);
        Account[] allAccounts = bank.accounts.toArray();
        for (int i = 0; i < allAccounts.length; i++) {
            Account account = allAccounts[i];
            accountModel.addRow(new Object[]{account.getAccountNo(), account.getHolderName(),
                account.getBalance()});
        }

        queueModel.setRowCount(0);
        Request[] waiting = bank.line.toArray();
        for (int i = 0; i < waiting.length; i++) {
            Request request = waiting[i];
            queueModel.addRow(new Object[]{i + 1, request.getAccountNo(), request.typeName(),
                request.getAmount()});
        }

        transactionModel.setRowCount(0);
        recentModel.setRowCount(0);
        Transaction[] allTransactions = bank.log.toArray();
        int recentStart = Math.max(0, allTransactions.length - 5);
        for (int i = 0; i < allTransactions.length; i++) {
            addTransactionRow(transactionModel, allTransactions[i]);
            if (i >= recentStart) addTransactionRow(recentModel, allTransactions[i]);
        }

        if (statistics[0] != null) {
            statistics[0].setText(String.valueOf(bank.accounts.count()));
            statistics[1].setText(String.valueOf(bank.line.count()));
            statistics[2].setText(String.valueOf(bank.log.count()));
            statistics[3].setText(String.valueOf(bank.accounts.getTotalMoney()));
        }
        if (branchDetails != null) {
            Request next = bank.line.peek();
            Transaction undoTop = bank.undoStack.peek();
            String nextText = next == null ? "None" : "Account " + next.getAccountNo()
                    + " / " + next.typeName();
            String undoText = undoTop == null ? "None" : "#" + undoTop.getTransactionNo();
            branchDetails.setText("Next in teller line: " + nextText
                    + "     |     Undo history: " + bank.undoStack.count()
                    + " (top: " + undoText + ")     |     Reversed: "
                    + bank.log.getReversedCount());
        }
    }

    private void addTransactionRow(DefaultTableModel model, Transaction transaction) {
        model.addRow(new Object[]{transaction.getTransactionNo(), transaction.getAccountNo(),
            transaction.typeName(), transaction.getAmount(), transaction.getStatus()});
    }

    private void openAccount() {
        String name = askName();
        if (name != null) showResult(bank.openAccount(name));
    }

    private String askName() {
        while (true) {
            String name = JOptionPane.showInputDialog(null, "Customer name:",
                    "Open Account", JOptionPane.QUESTION_MESSAGE);
            if (name == null) return null;
            name = name.trim();
            if (!name.isEmpty()) return name;
            showError("Enter a customer name.");
        }
    }

    private Integer askPositiveNumber(String prompt) {
        while (true) {
            String value = JOptionPane.showInputDialog(null, prompt,
                    "Bank Branch System", JOptionPane.QUESTION_MESSAGE);
            if (value == null) return null;
            try {
                int number = Integer.parseInt(value.trim());
                if (number > 0) return number;
            } catch (NumberFormatException ignored) {
                // Show the same prompt again so invalid input does not stop the operation.
            }
            showError("Enter a positive whole number.");
        }
    }

    private void closeSelectedAccount() {
        int row = accountTable.getSelectedRow();
        if (row < 0) {
            showError("Select an account first.");
            return;
        }
        int modelRow = accountTable.convertRowIndexToModel(row);
        int accountNo = (Integer) accountModel.getValueAt(modelRow, 0);
        showResult(bank.closeAccount(accountNo));
    }

    private void joinTellerLine(int type) {
        Integer accountNo = askPositiveNumber("Account number:");
        if (accountNo == null) return;
        Integer amount = askPositiveNumber("Amount (positive whole number):");
        if (amount != null) showResult(bank.joinLine(accountNo, type, amount));
    }

    private void checkBalance() {
        Integer accountNo = askPositiveNumber("Account number:");
        if (accountNo == null) return;
        String result = bank.checkBalance(accountNo);
        status.setText(result);
        if ("Account not found".equals(result)) showError(result);
        else JOptionPane.showMessageDialog(null, result, "Account Balance",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void findTransaction() {
        String[] choices = {"Account number", "Transaction number"};
        String choice = (String) JOptionPane.showInputDialog(null, "Search by:",
                "Find Transaction", JOptionPane.QUESTION_MESSAGE, null, choices, choices[0]);
        if (choice == null) return;
        Integer number = askPositiveNumber(choice + ":");
        if (number == null) return;

        showPage("transactions", "Transaction History", "Bank Branch / Transactions");
        transactionModel.setRowCount(0);
        if (choices[0].equals(choice)) {
            Transaction[] found = bank.log.searchByAccount(number);
            showResult(found.length == 0 ? "Not found"
                    : found.length + " transaction(s) found by account number");
            transactionModel.setRowCount(0);
            for (int i = 0; i < found.length; i++) addTransactionRow(transactionModel, found[i]);
        } else {
            Transaction found = bank.log.searchByTransactionNo(number);
            if (found == null) {
                showResult("Not found. Comparisons: " + bank.log.getLastComparisons());
            } else {
                showResult("Transaction found. Comparisons: " + bank.log.getLastComparisons());
                transactionModel.setRowCount(0);
                addTransactionRow(transactionModel, found);
            }
        }
    }

    private void showResult(String message) {
        status.setText(message.replace('\n', ' '));
        if (message.toLowerCase().contains("success") || message.toLowerCase().contains("found")) {
            JOptionPane.showMessageDialog(null, message, "Bank Branch System",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            showError(message);
        }
        refreshTables();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Bank Branch System",
                JOptionPane.WARNING_MESSAGE);
    }
}

