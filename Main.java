import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();
        int choice;

        do {
            System.out.println("\n=== Recipe Ingredient Inventory ===");
            System.out.println("1. Add Ingredient");
            System.out.println("2. View Ingredients");
            System.out.println("3. Update Ingredient");
            System.out.println("4. Remove Ingredient");
            System.out.println("5. Check Expired Ingredients");
            System.out.println("6. Search Ingredient");
            System.out.println("7. Export to CSV");
            System.out.println("8. Import from CSV");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                scanner.next();
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ingredient name: ");
                    String addName = scanner.nextLine();

                    System.out.print("Enter quantity: ");
                    while (!scanner.hasNextDouble()) {
                        System.out.print("Invalid input. Enter a number: ");
                        scanner.next();
                    }
                    double addQuantity = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter expiry date (YYYY-MM-DD): ");
                    String addDateInput = scanner.nextLine();

                    try {
                        LocalDate addDate = LocalDate.parse(addDateInput);
                        manager.addIngredient(addName, addQuantity, addDate);
                    } catch (Exception e) {
                        System.out.println("Invalid date format. Please use YYYY-MM-DD.");
                    }
                    break;

                case 2:
                    manager.displayIngredients();
                    break;

                case 3:
                    System.out.print("Enter ingredient name to update: ");
                    String updateName = scanner.nextLine();

                    System.out.print("Enter new quantity: ");
                    while (!scanner.hasNextDouble()) {
                        System.out.print("Invalid input. Enter a number: ");
                        scanner.next();
                    }
                    double newQuantity = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter new expiry date (YYYY-MM-DD): ");
                    String updateDateInput = scanner.nextLine();

                    try {
                        LocalDate newDate = LocalDate.parse(updateDateInput);
                        manager.updateIngredient(updateName, newQuantity, newDate);
                    } catch (Exception e) {
                        System.out.println("Invalid date format. Please use YYYY-MM-DD.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ingredient name to remove: ");
                    String removeName = scanner.nextLine();
                    manager.removeIngredient(removeName);
                    break;

                case 5:
                    manager.checkExpiredIngredients();
                    break;

                case 6:
                    System.out.print("Enter ingredient name to search: ");
                    String searchName = scanner.nextLine();
                    manager.searchIngredient(searchName);
                    break;

                case 7:
                    manager.exportToCSV("data.csv");
                    break;

                case 8:
                    manager.importFromCSV("data.csv");
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        scanner.close();
    }
}