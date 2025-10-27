package org.example;

public class Main {
    static void main(String[] args) {
        String termen1 = "Raportul";
        String termen2 = "a fost";
        String termen3 = "trimis";

        String propozitie = termen1 + " " + termen2 + " " + termen3;
        System.out.println(propozitie);

        final int constanta = 100;

        long numar1 = 123456789012L;
        long numar2 = 986734547876L;

        long adunare = numar1 + numar2;
        long scadere = numar2 - numar1;
        double inmultire = (double) numar1 * numar2;
        double impartire = (double) numar2 / numar1;

        System.out.println("Constanta: " + constanta);
        System.out.println("Adunare: " + adunare);
        System.out.println("Scadere: " + scadere);
        System.out.println("Inmultire: " + inmultire);
        System.out.println("Impartire: " + impartire);
    }
}
