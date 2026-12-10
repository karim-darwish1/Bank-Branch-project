// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
public class FindTransactionMenu {
    public static void show(Bank bank) {
        while (!Input.isEndOfInput()) {
            System.out.println("\nFIND: 1 By account (linear) | 2 By transaction (binary)");
            int choice = Input.readInt();
            if (Input.isEndOfInput()) return;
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
                return;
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
                return;
            } else { System.out.println("Invalid choice"); Input.pressAnyKey(); }
        }
    }
}
