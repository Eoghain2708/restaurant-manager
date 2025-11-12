package RestaurantManagerApp;

import java.util.ArrayList;

public class Option6 {
    public static void printReservations(ArrayList<Reservation> reservations) {
        for (Reservation r : reservations) {
            r.toCleanString();
            System.out.println(r.getTimeOfArrival());
        }
        System.out.println();
    }
}
