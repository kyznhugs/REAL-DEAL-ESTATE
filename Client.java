import java.util.ArrayList;

public class Client {
    String name;
    ArrayList<Property> owned = new ArrayList<>();
    ArrayList<String> payments = new ArrayList<>();

    public void buy(Property p, String payment) {
        owned.add(p);
        payments.add(payment);
        p.owner = name;
        if(payment.equals("Full")) {
            p.status = "Sold";
            System.out.println("PROCESS SUCCESS: FULL PAYMENT RECEIVED");
            System.out.println("TRANSACTION COMPLETED for " + p.type + " at " + p.location);
        } else {
            p.status = "Reserved";
            System.out.println("PROCESS SUCCESS: PARTIAL PAYMENT RECEIVED");
            System.out.println("PROPERTY RESERVED for " + p.type + " at " + p.location);
        }
    }

    public void show() {
        System.out.println("Client: " + name);
        for(int i=0; i<owned.size(); i++) {
            System.out.println("- " + owned.get(i).type + " | " + owned.get(i).location + " | " + payments.get(i));
        }
    }
}