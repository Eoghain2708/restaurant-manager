package RestaurantManagerApp;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Option3 {
   static Scanner s = new Scanner(System.in);
   private static final int MAX_PARTY_NUMBER = 12;

    public static String getSecondName() {
        System.out.println("Enter surname of booking:");
        return s.nextLine();
    }

    public static String getFirstName() {
        System.out.println("Enter first name of booking:");
        return s.nextLine();
    }

    public static int getNumAttendees() {
        int input;
        boolean valid = false;
        do {
            System.out.println("How many will be attending? (Maximum: " + MAX_PARTY_NUMBER + ")");
            try {
                input = Integer.parseInt(s.nextLine());
                if (input > 0 && input <= 12) {
                    valid = true;
                    return input;
                }
            } catch (Exception e) {
                System.out.println("Enter a valid number");
            }
        } while (!valid);
        return 0;
    }

    public static LocalDateTime getDateAndTime() {
        while(true) {
            System.out.println("What is the date and time for this reservation?");
            System.out.println("Enter in the format dd-MM-yy HH:mm, e.g '22-05-2025 15:45'");
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
                LocalDateTime parsedTime = LocalDateTime.parse(s.nextLine(), formatter);
                return parsedTime;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid format.");
            }
        }
    }

    public static Reservation createReservation() {
        return new Reservation(getSecondName(), getFirstName(), getNumAttendees(), getDateAndTime());
    }
}
