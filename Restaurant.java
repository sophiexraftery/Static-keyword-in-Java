public class Restaurant 
{
    private String name;
    private String address;

    private MenuItem menuItem1;
    private MenuItem menuItem2;
    private MenuItem menuItem3;

    private double total = 0.0;
    public static final double TAX_RATE = 0.075; // 7.5% tax

    // Constructor
    public Restaurant(String name, String address) 
    {
        this.name = name;
        this.address = address;
    }

    // Add menu item to restaurant
    public void addMenuItem(MenuItem item) 
    {
        if (menuItem1 == null) 
        {
            menuItem1 = item;
        }
        else if (menuItem2 == null) 
        {
            menuItem2 = item;
        }
        else if (menuItem3 == null) 
        {
            menuItem3 = item;
        }
        else 
        {
            System.out.println("Error: Menu can only have 3 items. Cannot add " + item.getName());
        }
    }

    // Order a menu item
    public void order(MenuItem item) 
    {
        total += item.getPrice();
    }

    // Print total including tax
    public void printTotal() 
    {
        double taxAmount = total * TAX_RATE;
        double finalTotal = total + taxAmount;

        System.out.println("- - - RESTAURANT BILL - - -");
        System.out.printf("MENU ITEMS PRICE: %.2f\n", total);
        System.out.printf("Plus TAX: %.3f\n", taxAmount);
        System.out.println("----------------------------");
        System.out.printf("TOTAL BILL: %.2f\n", finalTotal);
    }
}