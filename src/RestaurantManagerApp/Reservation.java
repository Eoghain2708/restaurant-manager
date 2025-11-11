package RestaurantManagerApp;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reservation {
    private int id = 0;
    private static int count = 0;
    private String firstName;
    private String secondName;

    private int numAttendees;

    boolean completed;

    private LocalDateTime tempTime;
    private DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

    private String timeOfArrival;
    public Reservation(String secondName, String firstName, int numAttendees, LocalDateTime tempTime) {
        this.secondName = secondName;
        this.firstName = firstName;
        this.numAttendees = numAttendees;
        this.tempTime = tempTime;
        this.id = count++;
        this.completed = false;
        this.timeOfArrival = tempTime.format(myFormatObj);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public int getNumAttendees() {
        return numAttendees;
    }

    public void setNumAttendees(int numAttendees) {
        this.numAttendees = numAttendees;
    }

    public String getTimeOfArrival() {
        return timeOfArrival;
    }

    public void setTimeOfArrival(String timeOfArrival) {
        this.timeOfArrival = timeOfArrival;
    }

    public void setCompleted() {
        completed = true;
    }

    public String getCompleted() {
        return completed ? "Fulfilled" : "Unfulfilled";
    }

    public String getNames() {
        return Option3.getSecondName() + ", " + Option3.getFirstName();
    }

    @Override
    public String toString() {
        return "id: " + id
                + "\n" + "Surname: "
                + secondName + "\n" + "First Name: " + firstName + "\n"
                + "Number of attendants: "
                + numAttendees + "\n" +
                "Completed: " + getCompleted();
    }

    public void toCleanString() {
        System.out.printf("Surname: %s\nFirst name: %s\nAttendants: %d\nCompleted: " + getCompleted(), getSecondName(), getFirstName(), getNumAttendees());
    }
}
