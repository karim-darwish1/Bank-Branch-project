// Member 6: transaction search menu.
public class FindTransactionMenu {
    public static void show(Bank bank) {
        while (true) {
            System.out.println("\n========== FIND TRANSACTION ==========");
            System.out.println("1. Search by Account Number (Linear Search)");
            System.out.println("2. Search by Transaction Number (Binary Search)");
            System.out.println("3. Back");
            System.out.print("Choose: ");

            int choice = Input.readInt();

            if (choice == 1) {
                System.out.print("Enter account number: ");
                int accountNo = Input.readPositiveInt();

                if (accountNo == -1) {
                    System.out.println("Invalid account number. Enter a positive number.");
                } else {
                    Transaction[] results = bank.log.searchByAccount(accountNo);

                    if (results.length == 0) {
                        System.out.println("No transactions found for account " + accountNo + ".");
                    } else {
                        System.out.println("\nTransactions for account " + accountNo + ":");
                        for (int i = 0; i < results.length; i++) {
                            System.out.println(results[i]);
                        }
                    }
                }
                Input.pressAnyKey();

            } else if (choice == 2) {
                System.out.print("Enter transaction number: ");
                int transactionNo = Input.readPositiveInt();

                if (transactionNo == -1) {
                    System.out.println("Invalid transaction number. Enter a positive number.");
                } else {
                    Transaction result = bank.log.searchByTransactionNo(transactionNo);

                    if (result == null) {
                        System.out.println("Transaction not found.");
                    } else {
                        System.out.println("\nTransaction found:");
                        System.out.println(result);
                    }

                    System.out.println("Binary Search Comparisons: "
                            + bank.log.getLastComparisons());
                }
                Input.pressAnyKey();

            } else if (choice == 3) {
                return;

            } else {
                System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                Input.pressAnyKey();
            }
        }
    }
}
