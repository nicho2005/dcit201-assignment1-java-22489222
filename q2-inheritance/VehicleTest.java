/*
 * Name: [AMOAH NICHOLAS]
 * Student ID: [22489222]
 * Question 2: Inheritance - Test Program
 */

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Circle - Madina"),
            new Taxi("GR-5678-24", 8.00, true),
            new IntercityBus("GR-9012-24", 45, 20.00, "STC"),
            new VipBus("GR-3456-24", 30, 25.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20.0)));
            System.out.println();
        }
    }
}