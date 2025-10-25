package exercice2;

public class EmailNotification implements Notification {
	private String fromAddress;

	public EmailNotification(String fromAddress) {
		super();
		this.fromAddress = fromAddress;
	}

	public void send(String recipient, String message) {
		System.out.printf("[Email] From: %s To: %s — %s%n", fromAddress, recipient, message);
	}

	public int getPriority() {
		return 1;
	}

	public String getType() {
		return "Email";
	}
}
