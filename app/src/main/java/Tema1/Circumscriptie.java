package Tema1;

import java.util.ArrayList;
import java.util.Collections;

public class Circumscriptie {
    private String nume;
    private String regiune;
    private final ArrayList<Votant> votanti = new ArrayList<>();
    private final ArrayList<StatisticiCircumscriptie> statistici = new ArrayList<>();

    public Circumscriptie(String nume, String regiune) {
        this.setNume(nume);
        this.setRegiune(regiune);
    }

    //gettere si settere pentru incapsulare acolo unde este nevoie(prima data sunt getterele si dupa setterele)
    String getNume() {
        return this.nume;
    }

    String getRegiune() {
        return this.regiune;
    }

    ArrayList<Votant> getVotanti() {
        return this.votanti;
    }

    ArrayList<StatisticiCircumscriptie> getStatistici() {
        return this.statistici;
    }

    void setNume(String nume) {
        this.nume = nume;
    }

    void setRegiune(String regiune) {
        this.regiune = regiune;
    }

    Votant gasesteVotant(String cnp) {
        for (Votant votant : votanti) {
            if (votant.getCnp().equals(cnp))
                return votant;
        }
        return null;
    }

    void adaugaVotant(Votant vnt) {
        if (gasesteVotant(vnt.getCnp()) != null) {
            System.out.println("EROARE: Votantul " + vnt.getNume() + " are deja acelasi CNP");
            return;
        }
        if (vnt.getCnp().length() != 13) {
            System.out.println("EROARE: CNP invalid");
            return;
        }
        if (vnt.getVarsta() < 18) {
            System.out.println("EROARE: Varsta invalida");
            return;
        }
        votanti.add(vnt);
        System.out.println("S-a adaugat votantul " + vnt.getNume());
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
            System.out.println(votant.getNume() + " " + votant.getCnp() + " " + votant.getVarsta());
        }
    }

    void creareRaport(Alegeri alegere) {
        for (Candidat candidat : alegere.getCandidati()) {
            int nrVoturi = 0;
            for (Votant votant : votanti) {
                if (candidat.getNume().equals(votant.getVotulmeu().getCandidatulpref().getNume())
                        && votant.getVotulmeu().getValidarevot())
                    nrVoturi++;
            }
            statistici.add(new StatisticiCircumscriptie(candidat.getNume(), candidat.getCnp(), nrVoturi));
        }
        Collections.sort(statistici);
    }

    void elminareDuplicateRaport() {
        if (statistici == null)
            return;
        for (int i = 0; i < statistici.size(); i++) {
            for (int j = i + 1; j < statistici.size(); j++) {
                if (statistici.get(j).getNumeCandidat().equals(statistici.get(i).getNumeCandidat()) &&
                        statistici.get(j).getCnpCandidat().equals(statistici.get(i).getCnpCandidat()) &&
                        statistici.get(j).getNrVoturiCircumCandidat() == statistici.get(i).getNrVoturiCircumCandidat())
                    statistici.remove(j);
            }
        }
    }

    void afisareRaportVoturi() {
        System.out.println("Raport voturi " + this.nume + ":");
        for (StatisticiCircumscriptie stat : statistici) {
            System.out.println(stat.getNumeCandidat() + " " + stat.getCnpCandidat() + " - " + stat.getNrVoturiCircumCandidat());
        }
    }

    int nrTotalVoturi() {
        int nrTotalVoturi = 0;
        for (StatisticiCircumscriptie status : statistici) {
            nrTotalVoturi += status.getNrVoturiCircumCandidat();
        }
        return nrTotalVoturi;
    }
}