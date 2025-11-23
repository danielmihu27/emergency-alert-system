package alerts;

public class FireDepartment implements AlertListener {
    @Override
    public void onAlert(String message, AlertLevel level) {
        System.out.println("Fire Dept: Mobilizing (" + level + ") → " + message);
    }
}
