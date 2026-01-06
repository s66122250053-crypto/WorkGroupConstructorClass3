public class Main {
    public static void main(String[] args) {

        Reservation r1 = new Reservation();
        Reservation r2 = new Reservation(1001, "2026-01-08", "Confirmed");

        System.out.println(r1.getStatus());
        System.out.println(r2.getReservationDate());
    }
}
