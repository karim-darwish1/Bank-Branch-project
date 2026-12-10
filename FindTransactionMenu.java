// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID
public class FindTransactionMenu {
    public static void show(Bank bank) {
        while (!Input.isEndOfInput()) {
            System.out.println("\nFIND: 1 By account (linear) | 2 By transaction (binary) | 3 Back");
            int choice = Input.readInt();
            if (Input.isEndOfInput() || choice == 3) return;
            if (choice == 1) {
                System.out.print("Account number: ");
                int number = Input.readPositiveInt();
                if (number < 0) System.out.println("Invalid account number");
                else {
                    Transaction[] found = bank.log.searchByAccount(number);
                    if (found.length == 0) System.out.println("Not found");
                    else for (int i = 0; i < found.length; i++) System.out.println(found[i]);
                }
                Input.pressAnyKey();
            } else if (choice == 2) {
                System.out.print("Transaction number: ");
                int number = Input.readPositiveInt();
                if (number < 0) System.out.println("Invalid transaction number");
                else {
                    Transaction found = bank.log.searchByTransactionNo(number);
                    System.out.println(found == null ? "Not found" : found);
                    System.out.println("Comparisons: " + bank.log.getLastComparisons());
                }
                Input.pressAnyKey();
            } else { System.out.println("Invalid choice"); Input.pressAnyKey(); }
        }
    }
}
