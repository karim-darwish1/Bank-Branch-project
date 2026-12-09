// Member 6: application entry point and main menu.
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n========== BANK BRANCH SYSTEM ==========");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = Input.readInt();

            if (choice == 1) {
                AdminMenu.show(bank);
            } else if (choice == 2) {
                CustomerMenu.show(bank);
            } else if (choice == 3) {
                System.out.println("Thank you for using Bank Branch System.");
                break;
            } else {
                System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                Input.pressAnyKey();
            }
        }
    }
}
