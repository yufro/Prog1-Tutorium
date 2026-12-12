package interfaces;

public class Anhaenger extends Fahrzeug implements Sensor {

    private double fuellstand = 0;

    public Anhaenger(String kennzeichen) {
        super(kennzeichen);
    }

    @Override
    public void fahren() {
        if (fuellstand++ == 100)
            throw new IllegalStateException("Anänger ist überfüllt");
    }

    @Override
    public String name() {
        return "Füllstand";
    }

    @Override
    public double messen() {
        return fuellstand;
    }

    @Override
    public String einheit() {
        return "%";
    }
}
