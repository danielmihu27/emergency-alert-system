package alerts;

public interface AlertListener {
    void onAlert(String alertMessage, AlertLevel level);
}
