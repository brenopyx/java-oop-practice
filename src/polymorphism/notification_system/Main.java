package polymorphism.notification_system;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 1. Creating notification objects
        EmailNotification email = new EmailNotification(
                "Your account was updated.",
                "john@email.com",
                "Account Update"
        );

        SMSNotification sms = new SMSNotification(
                "Your verification code is 1234.",
                "11987654321"
        );

        PushNotification push = new PushNotification(
                "You have a new notification.",
                "DEVICE001"
        );

        // 2. Testing individual notifications
        System.out.println("========== INDIVIDUAL NOTIFICATIONS ==========");

        email.send();
        System.out.println("==============================");

        sms.send();
        System.out.println("==============================");

        push.send();
        System.out.println("==============================");

        // 3. Testing polymorphism
        System.out.println("\n========== POLYMORPHISM ==========");

        List<Notification> notifications = new ArrayList<>();

        notifications.add(email);
        notifications.add(sms);
        notifications.add(push);

        for (Notification notification : notifications) {
            notification.send();
            System.out.println("==============================");
        }

        // 4. Testing invalid values
        System.out.println("\n========== INVALID VALUE TESTS ==========");

        // Invalid message
        try {
            EmailNotification invalidEmail =
                    new EmailNotification("", "john@email.com", "Account Update");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid message: " + error.getMessage());
        }

        // Invalid email address
        try {
            EmailNotification invalidEmail =
                    new EmailNotification("Hello!", "johnemail.com", "Welcome");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid email address: " + error.getMessage());
        }

        // Empty email subject
        try {
            EmailNotification invalidEmail =
                    new EmailNotification("Hello!", "john@email.com", "");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid email subject: " + error.getMessage());
        }

        // Invalid phone number
        try {
            SMSNotification invalidSMS =
                    new SMSNotification("Your code is 1234.", "11987ABC321");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid phone number: " + error.getMessage());
        }

        // Empty device ID
        try {
            PushNotification invalidPush =
                    new PushNotification("New notification!", "");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid device ID: " + error.getMessage());
        }
    }
}
