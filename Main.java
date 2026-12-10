// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        while (!Input.isEndOfInput()) {
            System.out.println("\n1 Admin | 2 Customer | 3 Exit");
            System.out.print("Choose: ");
            int choice = Input.readInt();
            if (Input.isEndOfInput()) break;
            if (choice == 1) AdminMenu.show(bank);
            else if (choice == 2) CustomerMenu.show(bank);
            else if (choice == 3) break;
            else { System.out.println("Invalid choice"); Input.pressAnyKey(); }
        }
    }
}
