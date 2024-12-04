package Tema1;

import com.google.errorprone.annotations.Var;
import org.checkerframework.checker.units.qual.A;
import org.checkerframework.checker.units.qual.C;

import java.util.ArrayList;

public class Candidat extends Persoana {
    private final ArrayList<Vot> voturi = new ArrayList<>();

    public Candidat() {
    }

    public Candidat(String nume, String cnp, int varsta) {
        super.setNume(nume);
        super.setCnp(cnp);
        super.setVarsta(varsta);
    }

    void adaugaVotptrcndd(Vot vot) {
        if (!vot.getCandidatulpref().getNume().equals(this.getNume()))
            return;
        voturi.add(vot);
    }
}