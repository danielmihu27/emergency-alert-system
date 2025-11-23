package alerts;

public class PublicDisplay implements AlertListener {
    @Override
    public void onAlert(String message, AlertLevel level) {
        System.out.println("Public Display: Showing on screens (" + level + ") → " + message);
    }
}
