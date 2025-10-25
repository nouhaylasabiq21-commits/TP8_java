package exercice2;

public class SMSNotification implements Notification {
	private String senderNumber;

	public SMSNotification(String senderNumber) {
		this.senderNumber = senderNumber;
	}

	public void send(String recipient, String message) {
		System.out.printf("[SMS] From: %s To: %s — %s%n", senderNumber, recipient, message);
	}

	public int getPriority() {
		return 2;
	}

	public String getType() {
		return "SMS";
	}
}
