package RestaurantManagerApp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Order {
    private int tableNumber;
    private double totalCost;
    private HashMap<String, Double> itemsAndPrices;
    private boolean isCompleted;
    private boolean isPaidFor;


    public Order(int tableNumber, double totalCost, HashMap<String, Double> itemsAndPrices) {
        this.tableNumber = tableNumber;
        this.totalCost = totalCost;
        this.itemsAndPrices = itemsAndPrices;
        this.isCompleted = false;
        this.isPaidFor = false;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public HashMap<String, Double> getItemsAndPrices() {
        return itemsAndPrices;
    }

    public void setItemsAndPrices(HashMap<String, Double> itemsAndPrices) {
        this.itemsAndPrices = itemsAndPrices;
    }

    public boolean getIsCompleted() {
        return isCompleted;
    }

    public void setIsCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    public boolean getIsPaidFor() {
        return isPaidFor;
    }

    public void setIsPaidFor(boolean isPaidFor) {
        this.isPaidFor = isPaidFor;
    }

    public static ArrayList<String> getOrderInfo(HashMap<String, Double> itemsAndPrices) {
        ArrayList<String> orderBreakdown = new ArrayList<>();
        int i = 0;
        for (Map.Entry<String, Double> entry : itemsAndPrices.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            orderBreakdown.add("Item: " + key + "\n" + "Price: " + value);
        }

        return orderBreakdown;
    }

    public static String formattedOrderBreakdown(ArrayList<String> orderInfo) {
        StringBuilder sb = new StringBuilder();
        for (String item : orderInfo) {
            sb.append(item).append(System.lineSeparator());
        }
        return sb.toString();
    }



    public String toString(ArrayList<String> orderBreakdown) {

        return "Table number: " + tableNumber + "\n" +
                "Total price: " + totalCost + "\n" +
                formattedOrderBreakdown(orderBreakdown) + "\n" +
                "Fulfilled: " + getIsCompleted() + "\n" +
                "Paid for: " + getIsPaidFor();


    }
}
