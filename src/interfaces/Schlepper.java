package interfaces;

public class Schlepper extends Fahrzeug implements Sensor {

    private double tank;
    private Anhaenger anhaenger;

    public Schlepper(final String kennzeichen, double tank) {
        super(kennzeichen);
        this.tank = tank;
        this.getMonitor().anschliessen(this);
    }

    public void ankoppeln(Anhaenger anhaenger) {
        if (anhaenger == null) return;

        this.anhaenger = anhaenger;
        this.getMonitor().anschliessen(anhaenger);
    }

    @Override
    public void fahren() {
        super.fahren();
        this.tank -= 0.1;
        if (this.anhaenger != null)
            this.anhaenger.fahren();
    }

    @Override
    public String name() {
        return "Diesel";
    }

    @Override
    public double messen() {
        return tank;
    }

    @Override
    public String einheit() {
        return "%";
    }
}
