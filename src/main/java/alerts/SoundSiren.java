package alerts;

public class SoundSiren implements AlertListener{
    @Override
    public void onAlert(String message, AlertLevel level) {
        if (level == AlertLevel.LOW) {
            System.out.println("Siren: (low alert) Standby mode.");
        } else {
            System.out.println("Siren: SOUNDING ALARM (" + level + ") → WEEEOOOO WEEEOOOO!");
        }
    }
}
