// Mordecai Eshun | 22445469 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.00, "Circle - Madina"),
            new Taxi("GW-4410-24", 10.00, true),
            new IntercityBus("GC-8821-24", 45, 40.00, "STC"),
            new VipBus("GT-9001-24", 36, 60.00, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | %.0f km Fare: GHS %.2f%n",
                v.getDetails(), distanceKm, v.calculateFare(distanceKm));
        }
    }
}
