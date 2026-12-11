package polymorphism.notification_system;

public class EmailNotification extends Notification {
    private String emailAddress;
    private String subject;

    public EmailNotification(String message, String emailAddress, String subject) {
        super(message);
        this.setEmailAddress(emailAddress);
        this.setSubject(subject);
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        if (emailAddress == null || emailAddress.isBlank()) {
            throw new IllegalArgumentException("Email address cannot be null or blank");
        }else if (!emailAddress.contains("@")) {
            throw new IllegalArgumentException("Email address must contain an email address");
        }else {
            this.emailAddress = emailAddress;
        }
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("Subject cannot be null or blank");
        }
        this.subject = subject;
    }

    @Override
    public void send() {
        System.out.println("Email Address: " + this.emailAddress);
        System.out.println("Subject: " + this.subject);
        System.out.println("Message: " + this.getMessage());
    }
}
