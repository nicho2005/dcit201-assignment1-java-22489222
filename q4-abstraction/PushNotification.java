/*
 * Name: [AMOAH NICHOLAS]
 * Student ID: [22489222]
 * Question 4: Abstraction
 */

public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.startsWith("tok") && r.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}