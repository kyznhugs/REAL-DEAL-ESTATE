import java.util.ArrayList;
import java.util.Scanner;

public class RealEstateMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ===== PROPERTIES =====
        Property[] properties = new Property[25];
        properties[0] = new Property("House","Bacolod",3000000);
        properties[1] = new Property("Apartment","Talisay",1500000);
        properties[2] = new Property("Land","Silay",1200000);
        properties[3] = new Property("Commercial","Bago",2000000);
        properties[4] = new Property("House","La Carlota",2800000);
        properties[5] = new Property("Apartment","Bacolod",1800000);
        properties[6] = new Property("Land","Bacolod",1300000);
        properties[7] = new Property("Commercial","Bacolod",2500000);
        properties[8] = new Property("House","Bacolod",3200000);
        properties[9] = new Property("House","Talisay",2700000);
        properties[10] = new Property("Land","Talisay",1100000);
        properties[11] = new Property("Commercial","Talisay",2300000);
        properties[12] = new Property("Apartment","Talisay",1600000);
        properties[13] = new Property("House","Silay",2600000);
        properties[14] = new Property("Apartment","Silay",1400000);
        properties[15] = new Property("Commercial","Silay",2100000);
        properties[16] = new Property("Land","Silay",1250000);
        properties[17] = new Property("House","Bago",2550000);
        properties[18] = new Property("Apartment","Bago",1700000);
        properties[19] = new Property("Land","Bago",1150000);
        properties[20] = new Property("Commercial","Bago",2400000);
        properties[21] = new Property("Apartment","La Carlota",1750000);
        properties[22] = new Property("Land","La Carlota",1350000);
        properties[23] = new Property("Commercial","La Carlota",2600000);
        properties[24] = new Property("House","La Carlota",2900000);

        // ===== AGENTS =====
        Agent[] agents = new Agent[10];

        ArrayList<String> typesMain = new ArrayList<>();
        typesMain.add("House");
        typesMain.add("Apartment");
        ArrayList<String> typesReferral = new ArrayList<>();
        typesReferral.add("House");
        typesReferral.add("Land");

        agents[0] = new Agent("Ishi", "ishibellsz@gmail.com", "09123456789", 38000, "Main", "Top Seller", typesMain);
        agents[1] = new Agent("Lay", "laychips@gmail.com", "09234567890", 35000, "Main", "Licensed", typesMain);
        agents[2] = new Agent("Gwy", "gwylabot@gmail.com", "09321678901", 40000, "Main", "Expert", typesMain);
        agents[3] = new Agent("Callie", "calliefornia@gmail.com", "09456789012", 42000, "Main", "Top Performer", typesMain);
        agents[4] = new Agent("Azi", "azim@gmail.com", "09567890123", 39000, "Main", "Certified", typesMain);

        agents[5] = new Agent("Piper", "pickledpipers@gmail.com", "09678901234", 20000, "Referral", "Recommender", typesReferral);
        agents[6] = new Agent("Alyssa", "asslya.byu@email.com", "09789012345", 22000, "Referral", "Recommender", typesReferral);
        agents[7] = new Agent("Kimmy", "yuhslay@email.com", "09890123456", 21000, "Referral", "Recommender", typesReferral);
        agents[8] = new Agent("Margaret", "yorusan@email.com", "09901234567", 23000, "Referral", "Recommender", typesReferral);
        agents[9] = new Agent("Auggie", "mondragon@email.com", "09111234567", 25000, "Referral", "Recommender", typesReferral);
        Client client = new Client();
        Appointment appt = new Appointment();
        int choice = 0;

        while(choice != 8) {
            System.out.println("===============================");
            System.out.println("       REAL DEAL ESTATE");
            System.out.println("===============================");
            System.out.println("1 Properties");
            System.out.println("2 Agents");
            System.out.println("3 Add Client");
            System.out.println("4 Appointment");
            System.out.println("5 Transaction");
            System.out.println("6 Records");
            System.out.println("7 Receipt");
            System.out.println("8 Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt(); sc.nextLine();

            if(choice == 1) {
                System.out.println("\n--- LIST OF PROPERTIES ---");
                for(int i=0; i<properties.length; i++) {
                    System.out.print((i+1)+". ");
                    properties[i].display();
                }
                System.out.println("\nPress Enter to return to main menu...");
                sc.nextLine();
            }

            else if(choice == 2) {
                System.out.println("\n--- LIST OF AGENTS ---");
                for(int i=0; i<agents.length; i++) {
                    agents[i].show();
                }
                System.out.println("\nPress Enter to return to main menu...");
                sc.nextLine();
            }

            else if(choice == 3) {
                System.out.print("Client Name: ");
                client.name = sc.nextLine();

                int pick;
                do {
                    System.out.print("Select property (1-25, 0 stop): ");
                    pick = sc.nextInt(); sc.nextLine();
                    if(pick > 0 && pick <= 25) {
                        System.out.print("Payment (1 Full, 2 Partial): ");
                        int pay = sc.nextInt(); sc.nextLine();
                        String payment = (pay == 1) ? "Full" : "Partial";

                        client.buy(properties[pick-1], payment);

                        System.out.print("Agent (1-10): ");
                        int ag = sc.nextInt(); sc.nextLine();

                        if(agents[ag-1].typeAgent.equals("Main"))
                            agents[ag-1].commission += properties[pick-1].price * 0.05;
                        else
                            agents[ag-1].commission += properties[pick-1].price * 0.03;

                        agents[ag-1].addSale(properties[pick-1]);
                        System.out.println("AGENT COMMISSION UPDATED: " + agents[ag-1].name + " now has " + agents[ag-1].commission);
                    }
                } while(pick != 0);
            }

            else if(choice == 4) {
                System.out.print("Date: ");
                String d = sc.nextLine();
                System.out.print("Time: ");
                String t = sc.nextLine();
                appt.set(client.name, d, t);
                System.out.println("APPOINTMENT SET SUCCESSFULLY");
            }

            else if(choice == 5) {
                System.out.println("\n--- TRANSACTION ---");
                client.show();
                System.out.println("Commissions:");
                for(int i=0; i<agents.length; i++) {
                    if(agents[i].commission > 0)
                        agents[i].show();
                }
                System.out.println("\nPress Enter to return to main menu...");
                sc.nextLine();
            }

            else if(choice == 6) {
                System.out.println("\n--- CLIENT RECORDS ---");
                client.show();
                System.out.println("\nPress Enter to return to main menu...");
                sc.nextLine();
            }

            else if(choice == 7) {
                System.out.println("\n--- RECEIPT ---");
                client.show();
                appt.show();
                System.out.println("\nPress Enter to return to main menu...");
                sc.nextLine();
            }

            else if(choice == 8) {
                System.out.println("Bye!");
            }

            else {
                System.out.println("Invalid!");
            }
        }
    }
}
