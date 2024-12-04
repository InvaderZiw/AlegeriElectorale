package Tema1;

import java.util.ArrayList;
import java.util.Collections;

public class Regiune implements Comparable {
    private String nume;
    private ArrayList<Circumscriptie> circumscriptii = new ArrayList<>();

    public Regiune(String nume) {
        this.setNume(nume);
    }

    //getter si setter pentru numele regiunii
    String getNume() {
        return this.nume;
    }

    void setNume(String nume) {
        this.nume = nume;
    }

    void adaugaCircumscriptie(Circumscriptie c) {
        circumscriptii.add(c);
    }

    int insumareVoturi() {
        int nrVoturi = 0;
        for (Circumscriptie circumscriptie : circumscriptii) {
            nrVoturi += circumscriptie.nrTotalVoturi();
        }
        return nrVoturi;
    }

    int nrVoturiCandidat(Candidat cndd) {
        int nrVoturiCndd = 0;
        for (Circumscriptie circumscriptie : circumscriptii) {
            for (int i = 0; i < circumscriptie.getVotanti().size(); i++) {
                if (cndd.getNume().equals(circumscriptie.getVotanti().get(i).getVotulmeu().getCandidatulpref().getNume()) &&
                        circumscriptie.getVotanti().get(i).getVotulmeu().getValidarevot())
                    nrVoturiCndd++;
            }
        }
        return nrVoturiCndd;
    }

    public int compareTo(Object o) {
        return StringComp.strcmp(this.nume, ((Regiune) o).getNume());
    }
}