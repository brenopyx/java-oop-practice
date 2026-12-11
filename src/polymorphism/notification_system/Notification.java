package polymorphism.notification_system;

public class Notification {
    private String message;

    public Notification(String message) {
        this.setMessage(message);
    }
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Message cannot be null or blank");
        }
        this.message = message;
    }

    public void send() {
        System.out.println("Notification sending...");
    }
}
