package Tema1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class Circumscriptie {
    String nume;
    String regiune;
    ArrayList<Votant> votanti = new ArrayList<>();
    ArrayList<StatisticiCircumscriptie> statistici = new ArrayList<>();

    public Circumscriptie() {
    }

    public Circumscriptie(String nume, String regiune) {
        this.nume = nume;
        this.regiune = regiune;
    }

    Votant gasesteVotant(String cnp) {
        for (Votant votant : votanti) {
            if (votant.cnp.equals(cnp))
                return votant;
        }
        return null;
    }

    void adaugaVotant(Votant vnt) {
        if (gasesteVotant(vnt.cnp) != null) {
            System.out.println("EROARE: Votantul " + vnt.nume + " are deja acelasi CNP");
            return;
        }
        if (vnt.cnp.length() != 13) {
            System.out.println("EROARE: CNP invalid");
            return;
        }
        if (vnt.varsta < 18) {
            System.out.println("EROARE: Varsta invalida");
            return;
        }
        votanti.add(vnt);
        System.out.println("S-a adaugat votantul " + vnt.nume);
    }

    void printareVotanti() {
        if (votanti.isEmpty()) {
            System.out.println("GOL: Nu sunt votanti in " + this.nume);
            return;
        }
        ArrayList<Votant> copy = (ArrayList<Votant>) votanti.clone();
        Collections.sort(copy);
        System.out.println("Votantii din " + this.nume + ":");
        for (Votant votant : votanti) {
            System.out.println(votant.nume + " " + votant.cnp + " " + votant.varsta);
        }
    }

    void creareRaport(Alegeri alegere) {
        for (Candidat candidat : alegere.candidati) {
            int nrVoturi = 0;
            for (Votant votant : votanti) {
                if (candidat.nume.equals(votant.votulmeu.getCandidatulpref().nume)
                        && votant.votulmeu.validarevot)
                    nrVoturi++;
            }
            statistici.add(new StatisticiCircumscriptie(candidat.nume, candidat.cnp, nrVoturi));
        }
        Collections.sort(statistici);
    }

    void elminareDuplicateRaport() {
        if (statistici == null)
            return;
        for (int i = 0; i < statistici.size(); i++) {
            for (int j = i + 1; j < statistici.size(); j++) {
                if (statistici.get(j).numeCandidat.equals(statistici.get(i).numeCandidat) &&
                        statistici.get(j).cnpCandidat.equals(statistici.get(i).cnpCandidat) &&
                        statistici.get(j).nrVoturiCircumCandidat == statistici.get(i).nrVoturiCircumCandidat)
                    statistici.remove(j);
            }
        }
    }

    void afisareRaportVoturi() {
        System.out.println("Raport voturi " + this.nume + ":");
        for (StatisticiCircumscriptie stat : statistici) {
            System.out.println(stat.numeCandidat + " " + stat.cnpCandidat + " - " + stat.nrVoturiCircumCandidat);
        }
    }

    int nrTotalVoturi() {
        int nrTotalVoturi = 0;
        for (StatisticiCircumscriptie status : statistici) {
            nrTotalVoturi += status.nrVoturiCircumCandidat;
        }
        return nrTotalVoturi;
    }
}