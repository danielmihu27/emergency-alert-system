package alerts;

public class MobileAppAlert implements AlertListener {
    @Override
    public void onAlert(String message, AlertLevel level) {
        System.out.println("Mobile App: Notification (" + level + ") → " + message);
    }
}
