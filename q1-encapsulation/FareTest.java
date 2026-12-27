// Name: Kofi Antwi Adomako-Nyantakyi, ID: 22488308, Question 2
public class FareTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
                new Taxi("GT-5678-23", 5.00, true),
                new Taxi("GW-1111-22", 5.00, false),
                new IntercityBus("AS-2222-21", 50, 20.00, "STC"),
                new VipBus("GE-3333-24", 30, 20.00, "VIP", true)
        };
        double km = 10;
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("  Fare for %.0f km: GHS %.2f%n", km, v.calculateFare(km));
        }
    }
}