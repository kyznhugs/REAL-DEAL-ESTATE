import java.util.ArrayList;

public class Agent {
    String name;
    String email;
    String phone;
    double commission;
    String typeAgent;           // Main, Referral
    String credential;          // Top Seller, Licensed, etc.
    ArrayList<String> typesHandled; // House, Apartment, Land
    ArrayList<Property> sold;

    public Agent(String name, String email, String phone, double commission, String typeAgent, String credential, ArrayList<String> typesHandled) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.commission = commission;
        this.typeAgent = typeAgent;
        this.credential = credential;
        this.typesHandled = typesHandled;
        this.sold = new ArrayList<>();
    }

    public void addSale(Property p) {
        sold.add(p);
    }

    public void show() {
        System.out.print(name + " | " + email + " | " + phone + " | Commission: " + commission
                + " | " + typeAgent + " | " + credential + " | Handles: ");
        if(typesHandled.isEmpty()) System.out.println("None");
        else {
            for(int i=0; i<typesHandled.size(); i++) {
                System.out.print(typesHandled.get(i));
                if(i < typesHandled.size() - 1) System.out.print(", ");
            }
            System.out.println();
        }
    }
}