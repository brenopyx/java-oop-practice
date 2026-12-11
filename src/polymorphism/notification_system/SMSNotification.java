package polymorphism.notification_system;

public class SMSNotification extends Notification {
    private String number;

    public SMSNotification(String massage, String number) {
        super(massage);
        this.setNumber(number);
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        if (number == null || number.isBlank()) {
            throw new IllegalArgumentException("Number must not be null or blank");
        } else if (!number.matches("[0-9]+")) {
            throw new IllegalArgumentException("Number must contain only numbers");
        }else {
            this.number = number;
        }
    }

    @Override
    public void send() {
        System.out.println("Phone Number: " + this.getNumber());
        System.out.println("Message: " + this.getMessage());
    }
}
