// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
public class CustomerMenu {
    public static void show(Bank bank) {
        while (!Input.isEndOfInput()) {
            System.out.println("\nCUSTOMER: 1 Join line | 2 Check balance | 3 Find transaction | 4 Back");
            int choice = Input.readInt();
            if (Input.isEndOfInput()) return;
            if (choice == 1) joinLine(bank);
            else if (choice == 2) {
                System.out.print("Account number: ");
                int number = Input.readPositiveInt();
                System.out.println(number < 0 ? "Invalid account number" : bank.checkBalance(number));
                Input.pressAnyKey();
            } else if (choice == 3) FindTransactionMenu.show(bank);
            else if (choice == 4) return;
            else { System.out.println("Invalid choice"); Input.pressAnyKey(); }
        }
    }
    private static void joinLine(Bank bank) {
        int again = 1;
        while (again == 1 && !Input.isEndOfInput()) {
            System.out.print("Account number: ");
            int number = Input.readPositiveInt();
            if (number < 0) System.out.println("Invalid account number");
            else {
                int choice = Input.readChoice("1 Deposit | 2 Withdraw: ", 1, 2);
                if (Input.isEndOfInput()) return;
                int type = choice == 1 ? Request.DEPOSIT : Request.WITHDRAW;
                System.out.print("Positive whole amount: ");
                int amount = Input.readPositiveInt();
                System.out.println(amount < 0 ? "Invalid amount" : bank.joinLine(number, type, amount));
            }
            if (Input.isEndOfInput()) return;
            again = Input.readChoice("Make another request? (1 yes / 0 no): ", 1, 0);
            if (Input.isEndOfInput()) return;
        }
    }
}
