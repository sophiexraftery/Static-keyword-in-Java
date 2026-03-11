public class Exercise11
{
    public static void main(String[] args) 
    {
        // Create a restaurant
        Restaurant myRestaurant = new Restaurant("My Restaurant", "123 Main St.");

        // Create menu items
        MenuItem item1 = new MenuItem("Spaghetti", 10.99);
        MenuItem item2 = new MenuItem("Chicken Alfredo", 12.99);
        MenuItem item3 = new MenuItem("Caesar Salad", 8.99);

        // Add items to the restaurant menu
        myRestaurant.addMenuItem(item1);
        myRestaurant.addMenuItem(item2);
        myRestaurant.addMenuItem(item3);

        // Order items
        myRestaurant.order(item1);
        myRestaurant.order(item2);
        myRestaurant.order(item3);

        // Print total bill
        myRestaurant.printTotal();
    }
}