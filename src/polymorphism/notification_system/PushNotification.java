package polymorphism.notification_system;

public class PushNotification extends Notification {
    private String deviceId;

    public PushNotification(String massage, String deviceId) {
        super(massage);
        this.setDeviceId(deviceId);
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        if (deviceId == null || deviceId.isBlank()) {
            throw new IllegalArgumentException("Device ID must not be null or blank");
        }
        this.deviceId = deviceId;
    }

    @Override
    public void send() {
        System.out.println("Device ID: " + this.getDeviceId());
        System.out.println("Message: " + this.getMessage());
    }
}
