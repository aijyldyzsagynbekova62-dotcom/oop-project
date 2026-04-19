# Recipe Ingredient Inventory

## Student
Aizhyldyz Sagynbekova 

## Description
Recipe Ingredient Inventory is a Java-based application designed to manage ingredients used in cooking. The system allows users to add, update, delete, search, and display ingredients while tracking their quantities and expiry dates. It helps users organize kitchen inventory efficiently and reduce food waste by identifying expired items. The project also supports data export and import using CSV files.

## Objectives
- To develop a Java application for managing ingredients
- To store ingredient name, quantity, and expiry date
- To allow adding, updating, deleting, and searching ingredients
- To display all ingredients in the inventory
- To check and identify expired ingredients
- To implement file handling using CSV export and import
- To demonstrate Object-Oriented Programming concepts in Java

## Project Requirement List
1. The system must allow the user to add a new ingredient.
2. The system must store ingredient name, quantity, and expiry date.
3. The system must display all ingredients in the inventory.
4. The system must allow the user to update ingredient details.
5. The system must allow the user to delete an ingredient.
6. The system must check and display expired ingredients.
7. The system must search for an ingredient by name.
8. The system must validate user input.
9. The system must use OOP concepts such as classes and objects.
10. The system must provide a menu-driven console interface.
11. The system must export ingredient data to a CSV file.
12. The system must import ingredient data from a CSV file.

## Documentation

### Algorithms
- Add Ingredient: The user enters ingredient details, and the program creates a new Ingredient object and stores it in the inventory list.
- Update Ingredient: The system finds an ingredient by name and updates its quantity and expiry date.
- Remove Ingredient: The system searches for an ingredient by name and removes it from the inventory list.
- Display Ingredients: The program loops through the ArrayList and displays all stored ingredients.
- Search Ingredient: The system finds and displays an ingredient by its name.
- Check Expired Ingredients: The program compares each expiry date with the current date and identifies expired ingredients.
- Export to CSV: The system writes ingredient data into a CSV file.
- Import from CSV: The system reads ingredient data from a CSV file and restores it into the program.

### Data Structures
- ArrayList: Used to store ingredient objects dynamically.
- Ingredient Class: Represents each ingredient with its attributes.
- LocalDate: Used for storing and comparing expiry dates.

### Functions / Modules Used
- addIngredient()
- displayIngredients()
- updateIngredient()
- removeIngredient()
- searchIngredient()
- checkExpiredIngredients()
- exportToCSV()
- importFromCSV()

### Classes Used
- Ingredient: Stores the name, quantity, and expiry date of one ingredient.
- InventoryManager: Manages all ingredient operations such as add, update, delete, search, export, and import.
- Main: Contains the main method, menu system, and user interaction.

### Challenges Faced
- Handling date input in the correct format.
- Validating user input to prevent runtime errors.
- Managing multiple program functions through a menu-driven interface.
- Implementing file handling for CSV export and import.

## Test Cases and Outputs

### Test Case 1: Add Ingredient
Input:
1  
Milk  
2  
2026-12-20  

Expected Output:
Ingredient added successfully.

### Test Case 2: View Ingredients
Input:
2  

Expected Output:
The program displays all ingredients stored in the inventory.

### Test Case 3: Update Ingredient
Input:
3  
Milk  
3  
2026-12-25  

Expected Output:
Ingredient updated successfully.

### Test Case 4: Remove Ingredient
Input:
4  
Milk  

Expected Output:
Ingredient removed successfully.

### Test Case 5: Search Ingredient
Input:
6  
Sugar  

Expected Output:
The program displays the ingredient details if found, otherwise shows "Ingredient not found."
### Test Case 6: Check Expired Ingredients
Input:
5  

Expected Output:
The program displays expired ingredients or shows "No expired ingredients found."

### Test Case 7: Export to CSV
Input:
7  

Expected Output:
Data exported successfully.

### Test Case 8: Import from CSV
Input:
8  

Expected Output:
Data imported successfully.
## Screenshots
<img width="2560" height="1600" alt="image" src="https://github.com/user-attachments/assets/9a35268b-deef-46e9-90d4-2eeecc1e62bd" />
<img width="2560" height="1600" alt="image" src="https://github.com/user-attachments/assets/ad156832-89c5-4129-99b4-52b5c0f551cd" />
<img width="2560" height="1600" alt="image" src="https://github.com/user-attachments/assets/229d4cbe-55b4-4106-9fda-7deb5a2de288" />
<<img width="1280" height="800" alt="image" src="https://github.com/user-attachments/assets/3be9b7e7-b29c-4960-9030-ddf94e39cb53" />
 width="2560" height="1600" alt="image" src="https://github.com/user-attachments/assets/36aedc34-7115-4596-afd2-187e2503ea13" />
<img width="2560" height="1600" alt="image" src="https://github.com/user-attachments/assets/48d218e1-728e-46da-ba74-a381dab2f001" />
<img width="2560" height="1600" alt="image" src="https://github.com/user-attachments/assets/b5026536-3c7e-4ce6-a9d7-33de641c1358" />
<img width="2560" height="1600" alt="image" src="https://github.com/user-attachments/assets/2f8d2527-11ef-43c5-b786-57647bfd4e75" />

## Presentation
Presentation link: https://docs.google.com/presentation/d/1PAiQHmaV_PIgXYK05eGoW-PMjmH441wg/edit?usp=drivesdk&ouid=113119031661031297145&rtpof=true&sd=true
