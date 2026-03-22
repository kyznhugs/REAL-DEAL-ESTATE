import java.util.ArrayList;

public class Property {
    String type, location, status;
    long price;
    String owner;
    ArrayList<String> history;

    public Property(String type, String location, long price) {
        this.type = type;
        this.location = location;
        this.price = price;
        this.status = "Available";
        this.owner = "None";
        this.history = new ArrayList<>();
    }

    public void display() {
        System.out.println(type + " | " + location + " | " + price + " | " + status);
    }
}