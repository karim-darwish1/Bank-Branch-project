// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

/** Member 6: console menus (Screens 1-12). Uses Bank for logic and Input for validation. */
public class Main {
    static Bank bank = new Bank();

    public static void main(String[] args) {
        while (true) {
            System.out.println("1 Admin | 2 Customer | 3 Exit");
            int choice = Input.readInt();
            if (choice == 1) adminMenu();
            else if (choice == 2) customerMenu();
            else if (choice == 3) break;
            else { System.out.println("Invalid choice"); Input.pressAnyKey(); }
        }
    }

    static void adminMenu() {
        // TODO: Screen 2 -> open, close, view all, serve next, undo, dashboard, back
        //       call bank.openAccount / closeAccount / serveNext / undo / dashboard and print the result
    }

    static void customerMenu() {
        // TODO: Screen 9 -> join line, check balance, find transaction, back
    }

    static void findTransactionMenu() {
        // TODO: by account (bank.log.searchByAccount, linear)
        //       by transaction no (bank.log.searchByTransactionNo, binary + getLastComparisons)
    }
}
