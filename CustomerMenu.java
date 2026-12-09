// Member 6: customer console menu.
public class CustomerMenu {
    public static void show(Bank bank) {
        while (true) {
            System.out.println("\n============== CUSTOMER MENU ==============");
            System.out.println("1. Join Teller Line");
            System.out.println("2. Check Balance");
            System.out.println("3. Find Transaction");
            System.out.println("4. Back");
            System.out.print("Choose: ");

            int choice = Input.readInt();

            if (choice == 1) {
                System.out.print("Enter account number: ");
                int accountNo = Input.readPositiveInt();

                if (accountNo == -1) {
                    System.out.println("Invalid account number. Enter a positive number.");
                    Input.pressAnyKey();
                    continue;
                }

                System.out.println("\nChoose transaction type:");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.print("Choose: ");
                int typeChoice = Input.readInt();

                int type;
                if (typeChoice == 1) {
                    type = Request.DEPOSIT;
                } else if (typeChoice == 2) {
                    type = Request.WITHDRAW;
                } else {
                    System.out.println("Invalid transaction type.");
                    Input.pressAnyKey();
                    continue;
                }

                System.out.print("Enter amount: ");
                int amount = Input.readPositiveInt();

                if (amount == -1) {
                    System.out.println("Invalid amount. Enter a positive number.");
                } else {
                    System.out.println(bank.joinLine(accountNo, type, amount));
                }
                Input.pressAnyKey();

            } else if (choice == 2) {
                System.out.print("Enter account number: ");
                int accountNo = Input.readPositiveInt();

                if (accountNo == -1) {
                    System.out.println("Invalid account number. Enter a positive number.");
                } else {
                    System.out.println(bank.checkBalance(accountNo));
                }
                Input.pressAnyKey();

            } else if (choice == 3) {
                FindTransactionMenu.show(bank);

            } else if (choice == 4) {
                return;

            } else {
                System.out.println("Invalid choice. Please enter a number from 1 to 4.");
                Input.pressAnyKey();
            }
        }
    }
}
