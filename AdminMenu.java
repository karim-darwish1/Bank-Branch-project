// Member 6: admin console menu.
public class AdminMenu {
    public static void show(Bank bank) {
        while (true) {
            System.out.println("\n=============== ADMIN MENU ===============");
            System.out.println("1. Open Account");
            System.out.println("2. Close Account");
            System.out.println("3. View All Accounts");
            System.out.println("4. Serve Next Customer");
            System.out.println("5. Undo Last Transaction");
            System.out.println("6. Dashboard");
            System.out.println("7. Back");
            System.out.print("Choose: ");

            int choice = Input.readInt();

            if (choice == 1) {
                System.out.print("Enter customer name: ");
                String name = Input.readName();
                if (name == null) {
                    System.out.println("Name cannot be empty.");
                } else {
                    System.out.println(bank.openAccount(name));
                }
                Input.pressAnyKey();

            } else if (choice == 2) {
                System.out.print("Enter account number: ");
                int accountNo = Input.readPositiveInt();
                if (accountNo == -1) {
                    System.out.println("Invalid account number. Enter a positive number.");
                } else {
                    System.out.println(bank.closeAccount(accountNo));
                }
                Input.pressAnyKey();

            } else if (choice == 3) {
                System.out.println("\n----------- ALL ACCOUNTS -----------");
                bank.accounts.display();
                Input.pressAnyKey();

            } else if (choice == 4) {
                System.out.println(bank.serveNext());
                Input.pressAnyKey();

            } else if (choice == 5) {
                System.out.println(bank.undo());
                Input.pressAnyKey();

            } else if (choice == 6) {
                System.out.println("\n--------------- DASHBOARD ---------------");
                System.out.println(bank.dashboard());
                Input.pressAnyKey();

            } else if (choice == 7) {
                return;

            } else {
                System.out.println("Invalid choice. Please enter a number from 1 to 7.");
                Input.pressAnyKey();
            }
        }
    }
}
