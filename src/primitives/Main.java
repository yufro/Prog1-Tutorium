package primitives;

public class Main {

    public static void main(String[] args) {

        // ---------- TEIL 2: Praezision (NICHT aendern, nur beobachten) ----------
        System.out.println();
        System.out.println("=== float vs. double ===");

        float fDrittel = 1.0f / 3.0f;
        double dDrittel = 1.0 / 3.0;
        System.out.println("float  1/3:  " + fDrittel);
        System.out.println("double 1/3:  " + dDrittel);
        System.out.println("gleich?      " + (fDrittel == dDrittel));

        // 10 Parzellen zu je 0.1 kg - von Hand addiert, so wie man es im Feld tun wuerde
        float fZehn = 0.1f + 0.1f + 0.1f + 0.1f + 0.1f + 0.1f + 0.1f + 0.1f + 0.1f + 0.1f;
        double dZehn = 0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1;
        System.out.println("float  10 x 0.1: " + fZehn);
        System.out.println("double 10 x 0.1: " + dZehn);
        System.out.println("beide genau 1.0? " + (fZehn == 1.0f) + " / " + (dZehn == 1.0));

        // 16777217 passt in int - aber nicht mehr exakt in float
        float fGross = 16_777_217;
        double dGross = 16_777_217;
        System.out.println("float  16777217: " + fGross);
        System.out.println("double 16777217: " + dGross);

        // ---------- TEIL 3: char ist eine Zahl (nicht aendern) ----------
        System.out.println();
        System.out.println("=== char ===");
        System.out.println("'L' als Zahl:      " + (int) 'L');
        System.out.println("'L' + 1:           " + ('L' + 1) + "   <- char + int ergibt int!");
        System.out.println("(char)('L' + 1):   " + (char) ('L' + 1));

        // ---------- TEIL 4: Bonus - der stille Ueberlauf ----------
        System.out.println();
        System.out.println("=== Ueberlauf ===");
        int zuViel = Integer.MAX_VALUE;
        zuViel += 1;
        System.out.println("int maximum + 1: " + zuViel);
        System.out.println("als int: 2Mrd + 2Mrd: " + (2_000_000_000 + 2_000_000_000));
        System.out.println("als long:                " + (2_000_000_000L + 2_000_000_000L));

    }

}
