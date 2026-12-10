// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID
public class AdminMenu {
    public static void show(Bank bank) {
        while (!Input.isEndOfInput()) {
            System.out.println("\nADMIN: 1 Open | 2 Close | 3 View accounts | 4 Serve next"
                    + " | 5 Undo | 6 Dashboard | 7 Back");
            int choice = Input.readInt();
            if (Input.isEndOfInput()) return;
            if (choice == 1) openAccounts(bank);
            else if (choice == 2) closeAccounts(bank);
            else if (choice == 3) { bank.accounts.display(); Input.pressAnyKey(); }
            else if (choice == 4) { System.out.println(bank.serveNext()); Input.pressAnyKey(); }
            else if (choice == 5) { System.out.println(bank.undo()); Input.pressAnyKey(); }
            else if (choice == 6) { System.out.println(bank.dashboard()); Input.pressAnyKey(); }
            else if (choice == 7) return;
            else { System.out.println("Invalid choice"); Input.pressAnyKey(); }
        }
    }
    private static void openAccounts(Bank bank) {
        int again = 1;
        while (again == 1 && !Input.isEndOfInput()) {
            System.out.print("Holder name: ");
            System.out.println(bank.openAccount(Input.readName()));
            if (Input.isEndOfInput()) return;
            System.out.print("Open another account? (1 yes / 0 no): ");
            again = Input.readInt();
            if (again != 0 && again != 1) { System.out.println("Invalid choice"); again = 0; }
        }
    }
    private static void closeAccounts(Bank bank) {
        int again = 1;
        while (again == 1 && !Input.isEndOfInput()) {
            System.out.print("Account number: ");
            int number = Input.readPositiveInt();
            System.out.println(number < 0 ? "Invalid account number" : bank.closeAccount(number));
            if (Input.isEndOfInput()) return;
            System.out.print("Close another account? (1 yes / 0 no): ");
            again = Input.readInt();
            if (again != 0 && again != 1) { System.out.println("Invalid choice"); again = 0; }
        }
    }
}
