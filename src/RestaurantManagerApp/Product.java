package RestaurantManagerApp;

public class Product {
    private final int MENU_SPACING = 30;
    private final String RIGHT_JUSTIFIED_PRICE = "%"+MENU_SPACING+".2f";
    private String name;
    private double price;

    private int id = 0;
    private static int count = 0;

    private String locationOnMenu;

    public Product(String name, double price, String locationOnMenu) {
        this.name = name;
        this.price = (price * 100) / 100;
        this.locationOnMenu = locationOnMenu;
        id = count++;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getLocationOnMenu() {
        return locationOnMenu;
    }

    public void setLocationOnMenu(String locationOnMenu) {
        this.locationOnMenu = locationOnMenu;
    }

    @Override
    public String toString() {
        return "id: " + id + "\n" + "Name: " + name + "\n" + "Price: £" + price + "\n" + "Option: " + locationOnMenu;
    }

    public void toMenuString() {
        System.out.printf("%s" + RIGHT_JUSTIFIED_PRICE + "\n", name, price);
    }


}
