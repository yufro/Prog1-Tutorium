package interfaces;

import java.util.ArrayList;

public class Monitor {

    private final ArrayList<Sensor> sensoren = new ArrayList<>();

    public void anschliessen(Sensor sensor) {
        sensoren.add(sensor);
    }

    public void messwerteAusgeben() {
        System.out.println("--- Monitor ---");

        if (sensoren.isEmpty()) {
            System.out.println("keine Sensoren angeschlossen.");
        }
        for (Sensor sensor : sensoren) {
            System.out.printf("%s %f %s%n", sensor.name(), sensor.messen(), sensor.einheit());
        }
        System.out.println();
    }

}
