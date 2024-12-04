package Tema1;

import java.util.*;

public class Frauda {
    private final HashMap<Votant, Circumscriptie> vinovati = new HashMap<>();

    public Frauda() {
    }

    void adaugaInFrauda(Votant vnt, Circumscriptie c) {
        vinovati.put(vnt, c);
    }

    void afisareFraude() {
        if (vinovati.isEmpty()) {
            System.out.println("GOL: Romanii sunt cinstiti");
            return;
        }
        System.out.println("Fraude comise:");
        List<Votant> chei = new ArrayList<>(vinovati.keySet());
        Collections.reverse(chei);
        for (Votant votant : chei) {
            System.out.println("In " + vinovati.get(votant).getNume() + ": " + votant.getCnp() + " " + votant.getNume());
        }
    }
}