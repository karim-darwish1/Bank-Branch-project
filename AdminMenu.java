// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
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
            again = Input.readChoice("Open another account? (1 yes / 0 no): ", 1, 0);
            if (Input.isEndOfInput()) return;
        }
    }
    private static void closeAccounts(Bank bank) {
        int again = 1;
        while (again == 1 && !Input.isEndOfInput()) {
            System.out.print("Account number: ");
            int number = Input.readPositiveInt();
            System.out.println(number < 0 ? "Invalid account number" : bank.closeAccount(number));
            if (Input.isEndOfInput()) return;
            again = Input.readChoice("Close another account? (1 yes / 0 no): ", 1, 0);
            if (Input.isEndOfInput()) return;
        }
    }
}
