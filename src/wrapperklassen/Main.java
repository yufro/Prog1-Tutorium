public class Main {
    public static void main(String[] args) {
        // 1. Aufgabe: Die Länge des Strings um eins inkrementieren, verdoppeln und ausgeben
        String name = "Peter";
        int laenge = name.length();
        laenge = laenge + 1; // laenge += 1;
        laenge *= 2; // laenge = laenge * 2;
        System.out.println(laenge);


        // 2. Aufgabe: "buchstabe" soll großgeschrieben und ausgegeben werden
        char buchstabe = 'd';
        char zeichen = Character.toUpperCase(buchstabe);
        System.out.println(zeichen);


        // 3. Aufgabe: Zweites Zeichen quadrieren und ausgeben (Tipp: Wo beginnt der Index?)
        String passwort = "2403";
        char zweitesZeichen = passwort.charAt(1);
        String zeichenAlsString = Character.toString(zweitesZeichen);
        int wert = Integer.parseInt(zeichenAlsString);
        int ergebnis = wert * wert;
        System.out.println(ergebnis);
    }
}
