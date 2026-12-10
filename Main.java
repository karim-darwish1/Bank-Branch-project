// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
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
