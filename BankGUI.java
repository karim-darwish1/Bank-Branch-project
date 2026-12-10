// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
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
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/** A polished Swing dashboard that uses the existing Bank business logic. */
public class BankGUI {
    private static final Color NAVY = new Color(12, 27, 49);
    private static final Color NAVY_LIGHT = new Color(21, 43, 75);
    private static final Color BLUE = new Color(39, 101, 177);
    private static final Color PAGE_BACKGROUND = new Color(246, 248, 251);
    private static final Color TEXT = new Color(28, 43, 64);
    private static final Color MUTED = new Color(123, 137, 158);
    private static final Color BORDER = new Color(231, 236, 243);
    private static final Color GOLD = new Color(243, 192, 74);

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
    private NavigationButton activeNavigation;
    private NavigationButton transactionSearchNavigation;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankGUI().showWindow());
    }

    private void showWindow() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Swing's default look and feel remains available if the system theme cannot load.
        }

        JFrame frame = new JFrame("Bank Branch System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(1080, 720));
        frame.setSize(1380, 860);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        pages.setBackground(PAGE_BACKGROUND);
        pages.add(createDashboardPage(), "dashboard");
        pages.add(createAccountsPage(), "accounts");
        pages.add(createQueuePage(), "queue");
        pages.add(createTransactionsPage(), "transactions");

        JPanel workspace = new JPanel(new BorderLayout());
        workspace.add(createSidebar(), BorderLayout.WEST);
        workspace.add(createMainArea(), BorderLayout.CENTER);
        frame.add(createHeader(), BorderLayout.NORTH);
        frame.add(workspace, BorderLayout.CENTER);
        frame.add(createStatusBar(), BorderLayout.SOUTH);

        refreshTables();
        frame.setVisible(true);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER),
                BorderFactory.createEmptyBorder(13, 27, 13, 28)));

        JPanel titles = new JPanel(new GridLayout(2, 1, 0, 2));
        titles.setOpaque(false);
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        pageTitle.setForeground(TEXT);
        breadcrumb.setFont(new Font("SansSerif", Font.PLAIN, 12));
        breadcrumb.setForeground(MUTED);
        titles.add(pageTitle);
        titles.add(breadcrumb);
        header.add(titles, BorderLayout.WEST);

        JPanel user = new JPanel(new BorderLayout(10, 0));
        user.setOpaque(false);
        JLabel userName = new JLabel("Ahmed");
        userName.setFont(new Font("SansSerif", Font.BOLD, 13));
        userName.setForeground(TEXT);
        JLabel role = new JLabel("TEAM MEMBER");
        role.setOpaque(true);
        role.setBackground(new Color(232, 240, 251));
        role.setForeground(BLUE);
        role.setFont(new Font("SansSerif", Font.BOLD, 10));
        role.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        user.add(userName, BorderLayout.WEST);
        user.add(role, BorderLayout.EAST);
        header.add(user, BorderLayout.EAST);
        return header;
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(255, 0));

        JPanel brand = new JPanel(new BorderLayout(12, 0));
        brand.setBackground(NAVY_LIGHT);
        brand.setBorder(BorderFactory.createEmptyBorder(18, 19, 18, 12));
        JLabel brandIcon = new JLabel(new LineIcon("bank", 30, new Color(234, 241, 252)));
        JLabel brandText = new JLabel("<html><b style='font-size:15px'>BANK BRANCH</b>"
                + "<br><span style='font-size:10px;color:#B6C6DC'>DATA STRUCTURES PROJECT</span></html>");
        brandText.setForeground(Color.WHITE);
        brand.add(brandIcon, BorderLayout.WEST);
        brand.add(brandText, BorderLayout.CENTER);
        sidebar.add(brand, BorderLayout.NORTH);

        JPanel navigation = new JPanel();
        navigation.setBackground(NAVY);
        navigation.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        navigation.setLayout(new javax.swing.BoxLayout(navigation, javax.swing.BoxLayout.Y_AXIS));
        addSection(navigation, "OVERVIEW");
        addNavigationButton(navigation, "Dashboard", "dashboard", "Dashboard",
                "Bank Branch / Overview", "dashboard");
        addSection(navigation, "ACCOUNTS");
        addNavigationButton(navigation, "Open Account", null, null, null, "add", this::openAccount);
        addNavigationButton(navigation, "Account List", "accounts", "Accounts",
                "Bank Branch / Accounts", "accounts");
        addSection(navigation, "TELLER LINE");
        addNavigationButton(navigation, "Deposit Request", null, null, null, "deposit",
                () -> joinTellerLine(Request.DEPOSIT));
        addNavigationButton(navigation, "Withdraw Request", null, null, null, "withdraw",
                () -> joinTellerLine(Request.WITHDRAW));
        addNavigationButton(navigation, "Teller Queue", "queue", "Teller Queue",
                "Bank Branch / Customer Requests", "queue");
        addNavigationButton(navigation, "Serve Next Customer", null, null, null, "serve",
                () -> showResult(bank.serveNext()));
        addNavigationButton(navigation, "Check Balance", null, null, null, "balance",
                this::checkBalance);
        addSection(navigation, "TRANSACTIONS");
        addNavigationButton(navigation, "Transaction History", "transactions",
                "Transaction History", "Bank Branch / Transactions", "transactions");
        addNavigationButton(navigation, "Find Transaction", null, null, null, "search",
                this::findTransaction);
        JScrollPane navigationScroll = new JScrollPane(navigation);
        navigationScroll.setBorder(BorderFactory.createEmptyBorder());
        navigationScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        navigationScroll.getViewport().setBackground(NAVY);
        sidebar.add(navigationScroll, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(NAVY);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(43, 62, 87)),
                BorderFactory.createEmptyBorder(12, 17, 12, 12)));
        JPanel footerText = new JPanel(new GridLayout(2, 1, 0, 3));
        footerText.setOpaque(false);
        JLabel projectName = new JLabel("Bank Branch System");
        projectName.setForeground(Color.WHITE);
        projectName.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel projectType = new JLabel("Data Structures Project");
        projectType.setForeground(new Color(159, 177, 201));
        projectType.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footerText.add(projectName);
        footerText.add(projectType);
        footer.add(footerText, BorderLayout.CENTER);
        NavigationButton undo = new NavigationButton("Undo Last Transaction", "undo");
        undo.addActionListener(event -> showResult(bank.undo()));
        footer.add(undo, BorderLayout.SOUTH);
        sidebar.add(footer, BorderLayout.SOUTH);
        return sidebar;
    }

    private JPanel createMainArea() {
        JScrollPane scroll = new JScrollPane(pages);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(PAGE_BACKGROUND);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(PAGE_BACKGROUND);
        main.add(scroll, BorderLayout.CENTER);
        return main;
    }

    private JPanel createStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Color.WHITE);
        bar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER));
        JLabel dot = new JLabel("●");
        dot.setForeground(new Color(40, 157, 105));
        dot.setBorder(BorderFactory.createEmptyBorder(0, 18, 0, 7));
        status.setFont(new Font("SansSerif", Font.PLAIN, 11));
        status.setForeground(MUTED);
        bar.add(dot, BorderLayout.WEST);
        bar.add(status, BorderLayout.CENTER);
        return bar;
    }

    private void addSection(JPanel panel, String text) {
        JLabel label = new JLabel(text);
        label.setForeground(new Color(137, 158, 187));
        label.setFont(new Font("SansSerif", Font.BOLD, 10));
        label.setBorder(BorderFactory.createEmptyBorder(16, 11, 7, 5));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(label);
    }

    private void addNavigationButton(JPanel panel, String text, String page,
            String title, String path, String icon) {
        addNavigationButton(panel, text, page, title, path, icon, null);
    }

    private void addNavigationButton(JPanel panel, String text, String page,
            String title, String path, String icon, Runnable action) {
        NavigationButton button = new NavigationButton(text, icon);
        if (page != null && "dashboard".equals(page)) {
            activeNavigation = button;
            button.setActive(true);
        }
        if ("Find Transaction".equals(text)) transactionSearchNavigation = button;
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.addActionListener(event -> {
            if (page != null) showPage(page, title, path, button);
            else action.run();
        });
        panel.add(button);
    }

    private JPanel createDashboardPage() {
        JPanel page = new JPanel();
        page.setLayout(new javax.swing.BoxLayout(page, javax.swing.BoxLayout.Y_AXIS));
        page.setBackground(PAGE_BACKGROUND);
        page.setBorder(BorderFactory.createEmptyBorder(23, 25, 24, 25));

        JPanel welcome = createWelcomeBanner();
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);
        page.add(welcome);
        page.add(javax.swing.Box.createVerticalStrut(17));

        JPanel stats = createStatisticsRow();
        stats.setAlignmentX(Component.LEFT_ALIGNMENT);
        page.add(stats);
        page.add(javax.swing.Box.createVerticalStrut(15));

        JPanel branchStatus = createBranchStatus();
        branchStatus.setAlignmentX(Component.LEFT_ALIGNMENT);
        page.add(branchStatus);
        page.add(javax.swing.Box.createVerticalStrut(17));

        JPanel lower = new JPanel(new GridLayout(1, 2, 18, 0));
        lower.setOpaque(false);
        lower.add(createQuickActions());
        lower.add(createRecentTransactions());
        lower.setAlignmentX(Component.LEFT_ALIGNMENT);
        page.add(lower);
        return page;
    }

    private JPanel createWelcomeBanner() {
        GradientPanel banner = new GradientPanel();
        banner.setLayout(new BorderLayout(18, 0));
        banner.setBorder(BorderFactory.createEmptyBorder(25, 29, 25, 25));
        banner.setPreferredSize(new Dimension(700, 132));
        JPanel greeting = new JPanel(new GridLayout(2, 1, 0, 7));
        greeting.setOpaque(false);
        JLabel welcome = new JLabel("Welcome back, Ahmed");
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("SansSerif", Font.BOLD, 23));
        JLabel subtitle = new JLabel("Your branch overview and customer requests are ready.");
        subtitle.setForeground(new Color(193, 208, 230));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        greeting.add(welcome);
        greeting.add(subtitle);
        banner.add(greeting, BorderLayout.WEST);

        JPanel branchInfo = new JPanel(new GridLayout(2, 1, 0, 6));
        branchInfo.setOpaque(false);
        JLabel branch = new JLabel("BANK BRANCH");
        branch.setForeground(new Color(229, 205, 135));
        branch.setFont(new Font("SansSerif", Font.BOLD, 10));
        branch.setHorizontalAlignment(SwingConstants.RIGHT);
        JLabel project = new JLabel("Data Structures Project");
        project.setForeground(new Color(193, 208, 230));
        project.setFont(new Font("SansSerif", Font.PLAIN, 12));
        project.setHorizontalAlignment(SwingConstants.RIGHT);
        branchInfo.add(branch);
        branchInfo.add(project);
        banner.add(branchInfo, BorderLayout.EAST);
        return banner;
    }

    private JPanel createStatisticsRow() {
        JPanel row = new JPanel(new GridLayout(1, 4, 15, 0));
        row.setOpaque(false);
        String[] labels = {"Total Accounts", "Customers Waiting", "Transactions",
            "Total Balance (EGP)"};
        String[] icons = {"accounts", "queue", "transactions", "money"};
        Color[] colors = {new Color(52, 112, 190), new Color(42, 151, 117),
            new Color(126, 82, 180), new Color(202, 145, 42)};

        for (int i = 0; i < statistics.length; i++) {
            SurfacePanel card = new SurfacePanel(Color.WHITE, 17, true);
            card.setLayout(new BorderLayout(13, 0));
            card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 12));
            JLabel icon = new JLabel(new LineIcon(icons[i], 22, colors[i]));
            icon.setOpaque(true);
            icon.setBackground(new Color(colors[i].getRed(), colors[i].getGreen(),
                    colors[i].getBlue(), 24));
            icon.setHorizontalAlignment(SwingConstants.CENTER);
            icon.setPreferredSize(new Dimension(48, 48));
            JPanel text = new JPanel(new GridLayout(2, 1, 0, 5));
            text.setOpaque(false);
            statistics[i] = new JLabel("0");
            statistics[i].setForeground(TEXT);
            statistics[i].setFont(new Font("SansSerif", Font.BOLD, 23));
            JLabel caption = new JLabel(labels[i]);
            caption.setForeground(MUTED);
            caption.setFont(new Font("SansSerif", Font.PLAIN, 11));
            text.add(statistics[i]);
            text.add(caption);
            card.add(icon, BorderLayout.WEST);
            card.add(text, BorderLayout.CENTER);
            row.add(card);
        }
        return row;
    }

    private JPanel createBranchStatus() {
        SurfacePanel card = new SurfacePanel(Color.WHITE, 15, true);
        card.setLayout(new BorderLayout(16, 0));
        card.setBorder(BorderFactory.createEmptyBorder(15, 19, 15, 19));
        JLabel icon = new JLabel(new LineIcon("queue", 20, BLUE));
        card.add(icon, BorderLayout.WEST);
        branchDetails = new JLabel();
        branchDetails.setForeground(TEXT);
        branchDetails.setFont(new Font("SansSerif", Font.PLAIN, 12));
        card.add(branchDetails, BorderLayout.CENTER);
        return card;
    }

    private JPanel createQuickActions() {
        SurfacePanel card = createCard();
        card.add(createHeading("Quick Actions", "Frequently used branch operations"),
                BorderLayout.NORTH);
        JPanel actions = new JPanel(new GridLayout(0, 1, 0, 10));
        actions.setOpaque(false);
        actions.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));
        actions.add(createActionButton("Open Account", "add", BLUE, this::openAccount));
        actions.add(createActionButton("Deposit Request", "deposit",
                new Color(36, 139, 99), () -> joinTellerLine(Request.DEPOSIT)));
        actions.add(createActionButton("Withdraw Request", "withdraw",
                new Color(197, 137, 38), () -> joinTellerLine(Request.WITHDRAW)));
        actions.add(createActionButton("Serve Next Customer", "serve",
                new Color(112, 75, 165), () -> showResult(bank.serveNext())));
        card.add(actions, BorderLayout.CENTER);
        return card;
    }

    private JPanel createRecentTransactions() {
        SurfacePanel card = createCard();
        card.add(createHeading("Recent Transactions", "Latest branch activity"),
                BorderLayout.NORTH);
        JTable table = createTable(recentModel);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);
        JPanel tableHolder = new JPanel(new BorderLayout());
        tableHolder.setOpaque(false);
        tableHolder.setBorder(BorderFactory.createEmptyBorder(14, 0, 0, 0));
        tableHolder.add(scroll, BorderLayout.CENTER);
        card.add(tableHolder, BorderLayout.CENTER);
        return card;
    }

    private JPanel createAccountsPage() {
        SurfacePanel card = createCard();
        card.add(createHeading("Accounts", "Manage the accounts held at this branch"),
                BorderLayout.NORTH);
        JPanel actions = new JPanel(new GridLayout(1, 2, 10, 0));
        actions.setOpaque(false);
        actions.setBorder(BorderFactory.createEmptyBorder(15, 0, 13, 0));
        actions.add(createActionButton("Open Account", "add", BLUE, this::openAccount));
        actions.add(createActionButton("Close Selected Account", "close",
                new Color(91, 109, 133), this::closeSelectedAccount));
        card.add(actions, BorderLayout.CENTER);
        accountTable = createTable(accountModel);
        JScrollPane tableScroll = createTableScroll(accountTable);
        card.add(tableScroll, BorderLayout.SOUTH);

        JPanel page = createPagePanel();
        page.add(card);
        return page;
    }

    private JPanel createQueuePage() {
        SurfacePanel card = createCard();
        card.add(createHeading("Teller Queue", "Waiting requests are served in FIFO order"),
                BorderLayout.NORTH);
        JPanel actions = new JPanel(new GridLayout(1, 3, 10, 0));
        actions.setOpaque(false);
        actions.setBorder(BorderFactory.createEmptyBorder(15, 0, 13, 0));
        actions.add(createActionButton("Deposit Request", "deposit",
                new Color(36, 139, 99), () -> joinTellerLine(Request.DEPOSIT)));
        actions.add(createActionButton("Withdraw Request", "withdraw",
                new Color(197, 137, 38), () -> joinTellerLine(Request.WITHDRAW)));
        card.add(actions, BorderLayout.CENTER);
        actions.add(createActionButton("Serve Next Customer", "serve", BLUE,
                () -> showResult(bank.serveNext())));
        JTable table = createTable(queueModel);
        table.setAutoCreateRowSorter(false);
        card.add(createTableScroll(table), BorderLayout.SOUTH);

        JPanel page = createPagePanel();
        page.add(card);
        return page;
    }

    private JPanel createTransactionsPage() {
        SurfacePanel card = createCard();
        card.add(createHeading("Transaction History", "Completed and reversed transactions"),
                BorderLayout.NORTH);
        JPanel actions = new JPanel(new GridLayout(1, 1));
        actions.setOpaque(false);
        actions.setBorder(BorderFactory.createEmptyBorder(15, 0, 13, 0));
        actions.add(createActionButton("Find Transaction", "search", BLUE,
                this::findTransaction));
        card.add(actions, BorderLayout.CENTER);
        card.add(createTableScroll(createTable(transactionModel)), BorderLayout.SOUTH);

        JPanel page = createPagePanel();
        page.add(card);
        return page;
    }

    private JPanel createPagePanel() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(PAGE_BACKGROUND);
        page.setBorder(BorderFactory.createEmptyBorder(22, 25, 23, 25));
        return page;
    }

    private SurfacePanel createCard() {
        SurfacePanel card = new SurfacePanel(Color.WHITE, 17, true);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(19, 20, 19, 20));
        return card;
    }

    private JPanel createHeading(String title, String subtitle) {
        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 4));
        heading.setOpaque(false);
        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(TEXT);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setForeground(MUTED);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        heading.add(titleLabel);
        heading.add(subtitleLabel);
        return heading;
    }

    private JButton createActionButton(String text, String icon, Color color, Runnable action) {
        RoundedButton button = new RoundedButton(text, icon, color);
        button.addActionListener(event -> action.run());
        return button;
    }

    private JScrollPane createTableScroll(JTable table) {
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setPreferredSize(new Dimension(700, 420));
        return scroll;
    }

    private JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(36);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(241, 244, 248));
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(new Color(232, 241, 252));
        table.setSelectionForeground(TEXT);
        table.setAutoCreateRowSorter(true);
        table.getTableHeader().setPreferredSize(new Dimension(0, 38));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 11));
        table.getTableHeader().setForeground(MUTED);
        table.getTableHeader().setBackground(new Color(249, 250, 252));
        table.setFillsViewportHeight(true);

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 8));
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
        return table;
    }

    private DefaultTableModel createTableModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private void showPage(String page, String title, String path, NavigationButton selected) {
        if (activeNavigation != null) activeNavigation.setActive(false);
        activeNavigation = selected;
        activeNavigation.setActive(true);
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
        int firstRecent = Math.max(0, allTransactions.length - 5);
        for (int i = 0; i < allTransactions.length; i++) {
            addTransactionRow(transactionModel, allTransactions[i]);
            if (i >= firstRecent) addTransactionRow(recentModel, allTransactions[i]);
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
            String nextText = next == null ? "No customer waiting" : "Account "
                    + next.getAccountNo() + " / " + next.typeName();
            String undoText = undoTop == null ? "None" : "#" + undoTop.getTransactionNo();
            branchDetails.setText("Next in line: " + nextText + "     •     Undo history: "
                    + bank.undoStack.count() + " (top: " + undoText + ")     •     Reversed: "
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
                // Re-prompt after invalid input instead of stopping the operation.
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

        NavigationButton searchNavigation = transactionSearchNavigation == null
                ? activeNavigation : transactionSearchNavigation;
        showPage("transactions", "Transaction History", "Bank Branch / Transactions",
                searchNavigation);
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
        String lowerMessage = message.toLowerCase();
        boolean successful = lowerMessage.contains("success")
                || (lowerMessage.contains("found") && !lowerMessage.startsWith("not found"));
        JOptionPane.showMessageDialog(null, message, "Bank Branch System",
                successful ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
        refreshTables();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Bank Branch System",
                JOptionPane.WARNING_MESSAGE);
    }

    private class NavigationButton extends JButton {
        private boolean active;

        NavigationButton(String text, String iconName) {
            super(text, new LineIcon(iconName, 18, new Color(193, 208, 229)));
            setHorizontalAlignment(SwingConstants.LEFT);
            setIconTextGap(13);
            setForeground(new Color(220, 230, 243));
            setFont(new Font("SansSerif", Font.PLAIN, 12));
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorder(BorderFactory.createEmptyBorder(0, 13, 0, 10));
            setPreferredSize(new Dimension(230, 42));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }

        void setActive(boolean active) {
            this.active = active;
            setForeground(active ? Color.WHITE : new Color(220, 230, 243));
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (active) {
                g.setColor(new Color(36, 91, 157));
                g.fillRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 11, 11);
                g.setColor(GOLD);
                g.fillRoundRect(2, 7, 4, getHeight() - 14, 4, 4);
            } else if (getModel().isRollover()) {
                g.setColor(new Color(24, 43, 68));
                g.fillRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 11, 11);
            }
            g.dispose();
            super.paintComponent(graphics);
        }
    }

    private static class RoundedButton extends JButton {
        private final Color baseColor;

        RoundedButton(String text, String iconName, Color color) {
            super(text, new LineIcon(iconName, 17, Color.WHITE));
            baseColor = color;
            setHorizontalAlignment(SwingConstants.LEFT);
            setIconTextGap(12);
            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 12));
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 12));
            setPreferredSize(new Dimension(200, 43));
            setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color fill = baseColor;
            if (getModel().isPressed()) fill = fill.darker();
            else if (getModel().isRollover()) fill = fill.brighter();
            g.setColor(fill);
            g.fillRoundRect(0, 1, getWidth(), getHeight() - 2, 13, 13);
            g.dispose();
            super.paintComponent(graphics);
        }
    }

    private static class SurfacePanel extends JPanel {
        private final Color surface;
        private final int radius;
        private final boolean shadow;

        SurfacePanel(Color surface, int radius, boolean shadow) {
            this.surface = surface;
            this.radius = radius;
            this.shadow = shadow;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (shadow) {
                g.setColor(new Color(25, 45, 72, 15));
                g.fillRoundRect(1, 4, getWidth() - 3, getHeight() - 5, radius, radius);
            }
            g.setColor(surface);
            g.fillRoundRect(0, 0, getWidth() - 3, getHeight() - 6, radius, radius);
            g.setColor(BORDER);
            g.setStroke(new BasicStroke(1f));
            g.drawRoundRect(0, 0, getWidth() - 3, getHeight() - 6, radius, radius);
            g.dispose();
            super.paintComponent(graphics);
        }
    }

    private static class GradientPanel extends JPanel {
        GradientPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(new Color(18, 33, 57, 20));
            g.fillRoundRect(1, 5, getWidth() - 3, getHeight() - 6, 20, 20);
            g.setClip(new RoundRectangle2D.Float(0, 0, getWidth() - 3, getHeight() - 7, 20, 20));
            g.setPaint(new GradientPaint(0, 0, new Color(12, 27, 49), getWidth(),
                    getHeight(), new Color(28, 62, 104)));
            g.fillRect(0, 0, getWidth(), getHeight());
            g.dispose();
            super.paintComponent(graphics);
        }
    }

    private static class LineIcon implements javax.swing.Icon {
        private final String name;
        private final int size;
        private final Color color;

        LineIcon(String name, int size, Color color) {
            this.name = name;
            this.size = size;
            this.color = color;
        }

        @Override public int getIconWidth() { return size; }
        @Override public int getIconHeight() { return size; }

        @Override
        public void paintIcon(java.awt.Component component, Graphics graphics, int x, int y) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.translate(x, y);
            g.scale(size / 24.0, size / 24.0);
            g.setColor(color);
            g.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            switch (name) {
                case "bank": drawBank(g); break;
                case "dashboard": drawDashboard(g); break;
                case "accounts": drawAccounts(g); break;
                case "queue": drawQueue(g); break;
                case "transactions": drawTransactions(g); break;
                case "money": drawMoney(g); break;
                case "add": drawAdd(g); break;
                case "close": drawClose(g); break;
                case "deposit": drawDeposit(g); break;
                case "withdraw": drawWithdraw(g); break;
                case "balance": drawBalance(g); break;
                case "serve": drawServe(g); break;
                case "search": drawSearch(g); break;
                case "undo": drawUndo(g); break;
                default: drawDashboard(g);
            }
            g.dispose();
        }

        private void drawBank(Graphics2D g) {
            g.drawLine(3, 8, 12, 3); g.drawLine(12, 3, 21, 8); g.drawLine(4, 9, 20, 9);
            g.drawLine(5, 10, 5, 19); g.drawLine(10, 10, 10, 19); g.drawLine(14, 10, 14, 19);
            g.drawLine(19, 10, 19, 19); g.drawLine(3, 20, 21, 20); g.drawLine(2, 22, 22, 22);
        }

        private void drawDashboard(Graphics2D g) {
            g.drawRoundRect(3, 3, 8, 8, 2, 2); g.drawRoundRect(13, 3, 8, 8, 2, 2);
            g.drawRoundRect(3, 13, 8, 8, 2, 2); g.drawRoundRect(13, 13, 8, 8, 2, 2);
        }

        private void drawAccounts(Graphics2D g) {
            g.drawOval(8, 3, 8, 8); g.drawArc(4, 12, 16, 10, 0, 180);
            g.drawOval(2, 7, 5, 5); g.drawArc(1, 14, 8, 7, 0, 180);
        }

        private void drawQueue(Graphics2D g) {
            g.drawLine(4, 5, 20, 5); g.drawLine(4, 12, 20, 12); g.drawLine(4, 19, 20, 19);
            g.fillOval(1, 3, 3, 3); g.fillOval(1, 10, 3, 3); g.fillOval(1, 17, 3, 3);
        }

        private void drawTransactions(Graphics2D g) {
            g.drawRoundRect(4, 3, 16, 18, 3, 3); g.drawLine(8, 8, 16, 8);
            g.drawLine(8, 12, 16, 12); g.drawLine(8, 16, 14, 16);
        }

        private void drawMoney(Graphics2D g) {
            g.drawRoundRect(2, 5, 20, 14, 3, 3); g.drawOval(9, 8, 6, 7);
            g.drawLine(5, 9, 7, 9); g.drawLine(17, 15, 19, 15);
        }

        private void drawAdd(Graphics2D g) {
            g.drawOval(3, 3, 13, 13); g.drawLine(16, 16, 22, 22);
            g.drawLine(9, 6, 9, 13); g.drawLine(6, 9, 13, 9);
        }

        private void drawClose(Graphics2D g) {
            g.drawRoundRect(4, 4, 16, 16, 3, 3); g.drawLine(8, 12, 16, 12);
        }

        private void drawDeposit(Graphics2D g) {
            g.drawLine(12, 20, 12, 4); g.drawLine(7, 9, 12, 4); g.drawLine(17, 9, 12, 4);
            g.drawLine(4, 20, 20, 20);
        }

        private void drawWithdraw(Graphics2D g) {
            g.drawLine(12, 4, 12, 20); g.drawLine(7, 15, 12, 20); g.drawLine(17, 15, 12, 20);
            g.drawLine(4, 4, 20, 4);
        }

        private void drawBalance(Graphics2D g) {
            g.drawRoundRect(3, 4, 18, 16, 3, 3); g.drawLine(3, 9, 21, 9);
            g.drawLine(7, 14, 12, 14); g.drawLine(7, 17, 10, 17);
        }

        private void drawServe(Graphics2D g) {
            g.drawLine(5, 4, 19, 12); g.drawLine(19, 12, 5, 20);
            g.drawLine(5, 4, 5, 20);
        }

        private void drawSearch(Graphics2D g) {
            g.drawOval(3, 3, 13, 13); g.drawLine(14, 14, 21, 21);
        }

        private void drawUndo(Graphics2D g) {
            g.drawArc(4, 5, 16, 14, 35, 285); g.drawLine(4, 5, 4, 11); g.drawLine(4, 5, 10, 5);
        }
    }
}

