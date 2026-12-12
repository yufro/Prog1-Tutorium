package interfaces;

public abstract class Fahrzeug {

    private final String kennzeichen;
    private final Monitor monitor;

    public Fahrzeug(String kennzeichen) {
        this.kennzeichen = kennzeichen;
        this.monitor = new Monitor();
    }

    public String getKennzeichen() {
        return kennzeichen;
    }

    public Monitor getMonitor() {
        return monitor;
    }

    public void fahren() {
        System.out.println(getKennzeichen() + " fährt los.");
    }

}
