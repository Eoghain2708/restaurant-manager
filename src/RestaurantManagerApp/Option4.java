package RestaurantManagerApp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Option4 {
    static Scanner s = new Scanner(System.in);
    // option 4: creating an order

    // want to print products out
    // print raw product including id
    // select by id instead of name for speed
    // get product information by id
    // add name of product and price of product into hashmap

    // loop through values of hashmap for total price

    public static int getTableNumber() {
        System.out.println("What is the table number?");
        boolean valid = false;
        int input = 0;
        while (!valid) {
            try {
                input = Integer.parseInt(s.nextLine());
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid table number");
            }
        } return input;
    }

    public static Product getProductById(int id, ArrayList<Product> products) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public static HashMap<String, Double> getOrderItems(ArrayList<Product> products, HashMap<String, Double> orderInfo) {
        Option2.printRawProducts(products);
        while (true) {

            System.out.println("Select the product by its id to add to order, type 'Q' to go back to the menu, type 'done' to finish order");
            String input = s.nextLine();
            if (input.equalsIgnoreCase("q")) {
                Main.renderMenu();
            } else if (input.equalsIgnoreCase("done")) {
                return orderInfo;
            } else {
                try {
                    int id = Integer.parseInt(input);
                    Product p = getProductById(id, products);
                    orderInfo.put(p.getName(), p.getPrice());
                } catch (Exception e) {
                    System.out.println("Error retrieving product");
                    e.printStackTrace();
                }
            }
        }
    }




    public static double getTotalPrice(HashMap<String, Double> items) {
        double total = 0.0;
        for (Double value : items.values()) {
            total += value;
        }
        return total;
    }

    public static Order createOrder(HashMap<String, Double> orderInfo) {
        int tableNumber = getTableNumber();
        double totalPrice = getTotalPrice(orderInfo);

        try { return new Order(tableNumber, totalPrice, orderInfo); } catch (Exception e) { System.out.println("Error creating order"); return null; }
    }
}
