package RestaurantManagerApp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

//test
public class Main {
    public static Scanner s = new Scanner(System.in);
    private static ArrayList<Product> products = new ArrayList<Product>();
    private static ArrayList<Reservation> reservations = new ArrayList<Reservation>();

    private static ArrayList<Order> orders = new ArrayList<Order>();



    public static void main(String[] args) {
        renderMenu();
    }

    public static void renderMenu() {
        int input = 0;
        boolean valid = false;
        do {
            System.out.println("Select an option");
            System.out.println("1. Add a product");
            System.out.println("2. Edit a product");
            System.out.println("3. Create a reservation.");
            System.out.println("4. Create an order.");
            System.out.println("5. See working menu.");
            System.out.println("6. See current reservations.");
            System.out.println("7. See current orders.");
            System.out.println("8. Save current menu to file.");
            System.out.println("9. Quit.");
            try {
                input = Integer.parseInt(s.nextLine());
                if (input > 0 && input <= 9) {
                    valid = true;
                }
            } catch (Exception e) {
                System.out.println("Please input a number.");
            }
        } while (valid != true);

        if (input == 1) {
            try {
                Product p = Option1.createProduct();
                products.add(p);
                System.out.println("Product added successfully! Details: \n" + p.toString());
                System.out.println();
            } catch (Exception e) {
                System.out.println("Error saving product.");
            }
            System.out.println();

            renderMenu();
        }

        if (input == 2) {
            Option2.printRawProducts(products);
            System.out.println();
            Product p = Option2.findProductById(products, Option2.selectProductToEdit(products));
            Option2.editProduct(p);
            System.out.println();

            renderMenu();
        }

        if (input == 3) {
            try {
                Reservation r = Option3.createReservation();
                reservations.add(r);
                System.out.println("Reservation created successfully! Details: \n" + r.toString());
                System.out.println();
            } catch (Exception e) {
                    System.out.println("Error creating reservation.");
                    e.printStackTrace();
                }
            System.out.println();

            renderMenu();
        }

        if (input == 4) {
            HashMap<String, Double> temp = new HashMap<String, Double>();
            HashMap<String, Double> order = Option4.getOrderItems(products, temp);
            ArrayList<String> orderInfo = Order.getOrderInfo(order);
            try {
                Order o = Option4.createOrder(order);
                orders.add(o);
                System.out.println("Order created successfully! Details: \n" + o.toString(orderInfo));
            } catch (Exception e) {
                System.out.println("Error creating order.");
                e.printStackTrace();
            }

            System.out.println();

            renderMenu();
        }

        if (input == 5) {
            Option5.printProducts(products);

            renderMenu();
        }

        if (input == 6) {
            Option6.printReservations(reservations);

            renderMenu();
        }

        if (input == 7) {
            Option7.printOrders(orders);

            renderMenu();
        }
        
        
        if (input == 8) {
        	try {
				Option8.getWritableData(products, Option8.createFile(Option8.getFileName()));
			} catch (IOException e) {
				System.out.println("Error creating file.");
				e.printStackTrace();
			}
        	
        	renderMenu();
        }
        
        
        
        if (input == 9) {
        	close();
        }

    }
    
    private static void close() {
    	System.out.println("Closing...");
    	s.close();
    	System.exit(0);
    }
















}
