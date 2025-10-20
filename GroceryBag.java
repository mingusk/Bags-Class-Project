package com.king;


/**
 * GroceryBag class ADT program
 * @author Sergio King
 */
public class GroceryBag {

    // Implements BagInterface using GroceryItem as the data type
    private BagInterface<GroceryItem> items;

    //Constructor to initialize a GroceryBag
    public GroceryBag() {
        items = new LinkedBag<GroceryItem>();
    }

    //Adds a single item using GroceryItem add function
    //@param anItem - item being added
    //@return - item added
    public boolean add(GroceryItem anItem) {
        return items.add(anItem);
    }

    //Adds copies of an item
    //@param anItem - item to be copied
    //@param count - the amount of times the item will be copied
    //@return - true if item is successfully added
    public boolean add(GroceryItem anItem, int count) {

        boolean success = false;
        for (int i = 1; i <= count; i++) {
            if (items.add(anItem)) {
                success = true;
            }
        }
        return success;
    }

    //Removes an unspecified item
    //@return - removed item
    public GroceryItem remove() {
        return items.remove();
    }

    //Removes a specified item
    //@return - removed item
    public Boolean remove(GroceryItem anItem) {
            return items.remove(anItem);
    }

    //Disiplays all items in bag
    //Converts items to an array, loops through them, and prints them out
    //@param aBag - Bag being displayed
    public void displayItems(GroceryBag aBag) {
        StringBuilder stringBag = new StringBuilder();

        Object[] itemsArray = aBag.items.toArray();

        for (Object item : itemsArray) {
            stringBag.append((GroceryItem)item).append("\n");
        }
        System.out.println(stringBag);
    }

    //Prints a receipting showing each item, subtotal, and total
    //@param aBag - Bag receipt is provided for
    public void receipt(GroceryBag aBag) {
        double subtotal = 0;

        Object[] itemsArray = aBag.items.toArray();
        for (Object item : itemsArray) {
            subtotal += ((GroceryItem) item).getPrice();
        }
        double total = subtotal + (subtotal * .06);

        System.out.println("\nYour Receipt: ");
        displayItems(aBag);
        System.out.printf("Subtotal: $%.2f\nTotal: $%.2f\n", subtotal, total);
    }
}