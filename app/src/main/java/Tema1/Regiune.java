package Tema1;

import java.util.ArrayList;
import java.util.Collections;

public class Regiune implements Comparable {
    String nume;
    ArrayList<Circumscriptie> circumscriptii = new ArrayList<>();

    public Regiune(String nume) {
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
            for (int i = 0; i < circumscriptie.votanti.size(); i++) {
                if (cndd.nume.equals(circumscriptie.votanti.get(i).votulmeu.getCandidatulpref().nume) &&
                        circumscriptie.votanti.get(i).votulmeu.validarevot)
                    nrVoturiCndd++;
            }
        }
        return nrVoturiCndd;
    }

    public int compareTo(Object o) {
        return StringComp.strcmp(this.nume, ((Regiune) o).nume);
    }
}