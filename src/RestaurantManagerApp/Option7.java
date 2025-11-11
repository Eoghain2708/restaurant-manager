package RestaurantManagerApp;

import java.util.ArrayList;

public class Option7 {
    public static void printOrders(ArrayList<Order> orders) {
        for (Order o : orders) {
            System.out.println(o.toString());
        }
    }
}
