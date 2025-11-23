alerts/AlertLevel.java

Enum defining LOW, MEDIUM, HIGH alert levels.

alerts/AlertListener.java

Observer interface for all systems that react to alerts.

alerts/EmergencyAlertCenter.java

Singleton + Subject that broadcasts emergency events.

Observers

PoliceDepartment.java

FireDepartment.java

PublicDisplay.java

MobileAppAlert.java

SoundSiren.java ← new siren observer

Each observer reacts differently based on alert level.

Main.java

Entry point — registers all observers and sends sample alerts.