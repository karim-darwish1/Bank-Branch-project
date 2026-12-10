// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID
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
                System.out.print("1 Deposit | 2 Withdraw: ");
                int choice = Input.readInt();
                int type = choice == 1 ? Request.DEPOSIT : choice == 2 ? Request.WITHDRAW : -1;
                if (type < 0) System.out.println("Invalid transaction type");
                else {
                    System.out.print("Positive whole amount: ");
                    int amount = Input.readPositiveInt();
                    System.out.println(amount < 0 ? "Invalid amount" : bank.joinLine(number, type, amount));
                }
            }
            if (Input.isEndOfInput()) return;
            System.out.print("Make another request? (1 yes / 0 no): ");
            again = Input.readInt();
            if (again != 0 && again != 1) { System.out.println("Invalid choice"); again = 0; }
        }
    }
}
