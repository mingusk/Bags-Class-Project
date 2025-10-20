package com.king;

/**
 * GroceryBagDriver class to test GroceryBag methods
 */
public class GroceryBagDriver {
    public static void main(String[] args) {

        //Creates new GroceryBag
        GroceryBag newBag = new GroceryBag();

        //Multiple GroceryItem object creations
        GroceryItem Bread = new GroceryItem("Bread", "Produce", 3.00);
        GroceryItem Milk = new GroceryItem("Milk", "Dairy", 3.50);
        GroceryItem Banana = new GroceryItem("Banana", "Produce", .50);
        GroceryItem TP = new GroceryItem("Toilet Paper", "Supplies", 1.00);
        GroceryItem Water = new GroceryItem("Water", "Produce", 1.00);
        GroceryItem Candy = new GroceryItem("Candy", "Produce", 3.00);
        GroceryItem Fish = new GroceryItem("Fish", "Produce", 15.00);
        GroceryItem Waffles = new GroceryItem("Waffles", "Produce", 8.00);

        //Adds a single item to GroceryBag
        newBag.add(Bread);
        newBag.add(Water);
        newBag.add(Candy);
        newBag.add(Waffles);

        //Adds a number of items to GroceryBag
        newBag.add(Fish, 2);
        newBag.add(Banana, 3);
        newBag.add(TP, 5);
        newBag.add(Milk, 2);

        //Displays bag items
        newBag.displayItems(newBag);

        //Removes unspecified bag item
        newBag.remove();

        //Removes specified bag item (Milk)
        newBag.remove(Milk);

        //Prints receipt for GroceryBag
        newBag.receipt(newBag);
    }

}