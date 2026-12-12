package interfaces;

import java.util.ArrayList;

public class Hof {

    public static ArrayList<Fahrzeug> fahrzeuge = new ArrayList<>();

    public static void main(String[] args) {
        Schlepper schlepper = new Schlepper("OS NA 6857", 100D);
        schlepper.getMonitor().anschliessen(new Regensensor(1.0D));
        schlepper.ankoppeln(
                new Anhaenger("OS NA 6858")
        );

        fahrzeuge.add(schlepper);

        for (Fahrzeug fahrzeug : fahrzeuge) {
            fahrzeug.getMonitor().messwerteAusgeben();
        }

        for (Fahrzeug fahrzeug : fahrzeuge) {
            for (int i = 0; i < 101; i++) {
                fahrzeug.fahren();
                fahrzeug.getMonitor().messwerteAusgeben();
            }

        }
    }

}
