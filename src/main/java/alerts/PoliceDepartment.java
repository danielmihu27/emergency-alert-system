package alerts;

public class PoliceDepartment implements AlertListener {
    @Override
    public void onAlert(String message, AlertLevel level) {
        System.out.println("Police Dept: Responding (" + level + ") → " + message);
    }
}
