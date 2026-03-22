public class Appointment {
    String client, date, time;

    public void set(String client, String date, String time) {
        this.client = client;
        this.date = date;
        this.time = time;
    }

    public void show() {
        System.out.println("Appointment: " + client + " | " + date + " | " + time);
    }
}