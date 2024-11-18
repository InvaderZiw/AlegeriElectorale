package Tema1;

import org.checkerframework.checker.units.qual.A;

import java.util.ArrayList;
import java.util.Comparator;

public class Candidat extends Persoana {
    private final ArrayList<Vot> voturi = new ArrayList<>();

    public Candidat() {
    }

    public Candidat(String nume, String cnp, int varsta) {
        super(nume, cnp, varsta);
    }

    void adaugaVotptrcndd(Vot vot) {
        if (!vot.getCandidatulpref().nume.equals(this.nume))
            return;
        voturi.add(vot);
    }
}