package exercice2;

public class PushNotification implements Notification {
	private String appId;

	public PushNotification(String appId) {
		this.appId = appId;
	}

	public void send(String recipient, String message) {
		System.out.printf("[Push] App: %s User: %s — %s%n", appId, recipient, message);
	}

	public int getPriority() {
		return 0;
	}

	public String getType() {
		return "Push";
	}

}
