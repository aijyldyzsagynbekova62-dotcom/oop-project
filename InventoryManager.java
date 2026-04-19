import java.time.LocalDate;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.File;
import java.util.Scanner;

public class InventoryManager {
    private ArrayList<Ingredient> ingredients;

    public InventoryManager() {
        ingredients = new ArrayList<>();
    }

    public void addIngredient(String name, double quantity, LocalDate expiryDate) {
        Ingredient ingredient = new Ingredient(name, quantity, expiryDate);
        ingredients.add(ingredient);
        System.out.println("Ingredient added successfully.");
    }

    public void displayIngredients() {
        if (ingredients.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("\n--- Ingredient Inventory ---");
        for (int i = 0; i < ingredients.size(); i++) {
            System.out.println((i + 1) + ". " + ingredients.get(i));
        }
    }

    public void removeIngredient(String name) {
        for (int i = 0; i < ingredients.size(); i++) {
            if (ingredients.get(i).getName().trim().equalsIgnoreCase(name.trim())) {
                ingredients.remove(i);
                System.out.println("Ingredient removed successfully.");
                return;
            }
        }
        System.out.println("Ingredient not found.");
    }

    public void updateIngredient(String name, double newQuantity, LocalDate newExpiryDate) {
        for (Ingredient ingredient : ingredients) {
            if (ingredient.getName().trim().equalsIgnoreCase(name.trim())) {
                ingredient.setQuantity(newQuantity);
                ingredient.setExpiryDate(newExpiryDate);
                System.out.println("Ingredient updated successfully.");
                return;
            }
        }
        System.out.println("Ingredient not found.");
    }

    public void checkExpiredIngredients() {
        boolean found = false;
        System.out.println("\n--- Expired Ingredients ---");

        for (Ingredient ingredient : ingredients) {
            if (ingredient.isExpired()) {
                System.out.println(ingredient);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expired ingredients found.");
        }
    }

    public void searchIngredient(String name) {
        for (Ingredient ingredient : ingredients) {
            if (ingredient.getName().trim().equalsIgnoreCase(name.trim())) {
                System.out.println("Ingredient found:");
                System.out.println(ingredient);
                return;
            }
        }
        System.out.println("Ingredient not found.");
    }

    public void exportToCSV(String fileName) {
        try (PrintWriter writer = new PrintWriter(fileName)) {
            for (Ingredient ingredient : ingredients) {
                writer.println(
                        ingredient.getName() + "," +
                                ingredient.getQuantity() + "," +
                                ingredient.getExpiryDate()
                );
            }
            System.out.println("Data exported successfully.");
        } catch (Exception e) {
            System.out.println("Error exporting data.");
        }
    }

    public void importFromCSV(String fileName) {
        try (Scanner fileScanner = new Scanner(new File(fileName))) {
            ingredients.clear();

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");

                if (parts.length == 3) {
                    String name = parts[0];
                    double quantity = Double.parseDouble(parts[1]);
                    LocalDate date = LocalDate.parse(parts[2]);

                    ingredients.add(new Ingredient(name, quantity, date));
                }
            }
            System.out.println("Data imported successfully.");
        } catch (Exception e) {
            System.out.println("Error importing data.");
        }
    }
}