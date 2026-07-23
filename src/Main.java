/**
 * Main class demonstrating how to use the ItemStore implementation
 */
public class Main {
    public static void main(String[] args) {
        // Create a new ItemStore instance
        ItemStore store = new ItemStoreImpl();

        System.out.println("=== Item Store Management System ===\n");

        // Add some items to the store
        store.addItem(new Item("Milk", 50.00));
        store.addItem(new Item("Bread", 30.00));
        store.addItem(new Item("Butter", 150.00));
        store.addItem(new Item("Eggs", 40.00));
        store.addItem(new Item("Cheese", 200.00));

        // Display all items
        System.out.println("All Items in Store:");
        for (Item item : store.getAllItems()) {
            System.out.println("  " + item);
        }

        // Get total cost
        System.out.println("\nTotal Cost: $" + store.getTotalCost());
        System.out.println("Total Items: " + store.getItemCount());

        // Get price of a specific item
        System.out.println("\nPrice of Milk: $" + store.getPrice("Milk"));
        System.out.println("Price of Butter: $" + store.getPrice("Butter"));

        // Update the price of an item
        System.out.println("\n--- Updating Milk price to 55.00 ---");
        store.updatePrice("Milk", 55.00);
        System.out.println("New Price of Milk: $" + store.getPrice("Milk"));

        // Remove an item
        System.out.println("\n--- Removing Cheese from store ---");
        store.removeItem("Cheese");
        System.out.println("New Total Items: " + store.getItemCount());
        System.out.println("New Total Cost: $" + store.getTotalCost());

        // Display remaining items
        System.out.println("\nRemaining Items:");
        for (Item item : store.getAllItems()) {
            System.out.println("  " + item);
        }
    }
}
