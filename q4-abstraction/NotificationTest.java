/*
 * Name: [AMOAH NICHOLAS]
 * Student ID: [22489222]
 * Question 4: Abstraction - Test Program
 */

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        
        service.add(new SmsNotification("0241234567", "Your results are ready. Please check the portal."));
        service.add(new EmailNotification("ama@ug.edu.gh", "Welcome to DCIT 201."));
        service.add(new PushNotification("tok_abcdef123456", "New notice posted."));

        
        service.add(new EmailNotification("not-an-email", "This should fail."));

        
        String longMsg = "This is a very long SMS message that exceeds one hundred and sixty "
                + "characters so that the cost calculation has to charge for more than one part. "
                + "It keeps going to be sure.";
        service.add(new SmsNotification("0559876543", longMsg));

        System.out.println("=== Sending all ===");
        double total = service.sendAll();
        System.out.println("\nTotal cost of valid notifications: GHS "
                + String.format("%.2f", total));

        System.out.println("\n=== Scheduling all ===");
        service.scheduleAll("2026-12-01 09:00");
    }
}