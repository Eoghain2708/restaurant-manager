package RestaurantManagerApp;

import java.util.ArrayList;

public class Option5 {
    public static void printProducts(ArrayList<Product> products) {
        for (Product p : products) {
            p.toMenuString();
        }
    }
}
