package alerts;

public class Main {
    public static void main(String[] args) {

        EmergencyAlertCenter alertCenter = EmergencyAlertCenter.getInstance();

        alertCenter.registerListener(new PoliceDepartment());
        alertCenter.registerListener(new FireDepartment());
        alertCenter.registerListener(new PublicDisplay());
        alertCenter.registerListener(new MobileAppAlert());
        alertCenter.registerListener(new SoundSiren());

        alertCenter.broadcastEmergency("Minor flooding near river.", AlertLevel.LOW);
        alertCenter.broadcastEmergency("Wildfire approaching residential area.", AlertLevel.MEDIUM);
        alertCenter.broadcastEmergency("Major earthquake detected!", AlertLevel.HIGH);
    }
}
