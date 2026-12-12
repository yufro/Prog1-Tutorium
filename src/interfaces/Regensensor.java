package interfaces;

public class Regensensor implements Sensor {

    private double menge;

    public Regensensor(double menge) {
        this.menge = menge;
    }

    @Override
    public String name() {
        return "Regen";
    }

    @Override
    public double messen() {
        return menge;
    }

    @Override
    public String einheit() {
        return "mm";
    }

}
