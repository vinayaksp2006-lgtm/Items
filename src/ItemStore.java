import java.util.List;

/**
 * ItemStore interface defines the contract for managing a collection of items and their prices
 */
public interface ItemStore {
    
    /**
     * Add an item to the store
     * @param item the item to add
     */
    void addItem(Item item);

    /**
     * Remove an item from the store by name
     * @param itemName the name of the item to remove
     * @return true if item was removed, false otherwise
     */
    boolean removeItem(String itemName);

    /**
     * Get an item by name
     * @param itemName the name of the item to retrieve
     * @return the Item object, or null if not found
     */
    Item getItem(String itemName);

    /**
     * Get the price of an item
     * @param itemName the name of the item
     * @return the price of the item, or -1 if not found
     */
    double getPrice(String itemName);

    /**
     * Update the price of an existing item
     * @param itemName the name of the item
     * @param newPrice the new price
     * @return true if price was updated, false if item not found
     */
    boolean updatePrice(String itemName, double newPrice);

    /**
     * Get all items in the store
     * @return a list of all items
     */
    List<Item> getAllItems();

    /**
     * Get the total cost of all items
     * @return the sum of all item prices
     */
    double getTotalCost();

    /**
     * Get the number of items in the store
     * @return the count of items
     */
    int getItemCount();

    /**
     * Clear all items from the store
     */
    void clearStore();
}
