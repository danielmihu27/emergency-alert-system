package alerts;

import java.util.ArrayList;
import java.util.List;

public class EmergencyAlertCenter {

    private static final EmergencyAlertCenter instance = new EmergencyAlertCenter();

    private final List<AlertListener> listeners = new ArrayList<>();

    private EmergencyAlertCenter() {}

    public static EmergencyAlertCenter getInstance() {
        return instance;
    }

    public void registerListener(AlertListener listener) {
        listeners.add(listener);
    }

    public void unregisterListener(AlertListener listener) {
        listeners.remove(listener);
    }

    public void broadcastEmergency(String message, AlertLevel level) {
        System.out.println("\n[ALERT CENTER] " + level + " ALERT → " + message);
        notifyListeners(message, level);
    }

    private void notifyListeners(String message, AlertLevel level) {
        for (AlertListener listener : listeners) {
            listener.onAlert(message, level);
        }
    }
}
