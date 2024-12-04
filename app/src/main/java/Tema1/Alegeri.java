package Tema1;

import org.checkerframework.checker.units.qual.A;

import java.awt.image.AreaAveragingScaleFilter;

import java.util.ArrayList;
import java.util.Collections;

public class Alegeri {
    private String id;
    private String nume;
    private boolean started = false;
    private boolean finished = false;
    private Frauda frauda;
    private final ArrayList<Circumscriptie> circumscriptii = new ArrayList<>();
    private final ArrayList<Candidat> candidati = new ArrayList<>();
    private final ArrayList<Votant> glb_votanti = new ArrayList<>(); // votantii din toate circumscriptiile
    private final ArrayList<StatisticiAlegere> statistici = new ArrayList<>();

    public Alegeri(String id, String nume) {
        this.setId(id);
        this.setNume(nume);
        this.setFrauda(new Frauda());
    }

    //gettere si settere pentru incapsulare(prima data sunt geterele si dupa seterele)
    String getId() {
        return this.id;
    }

    String getNume() {
        return this.nume;
    }

    boolean getStarted() {
        return this.started;
    }

    boolean getFinished() {
        return this.finished;
    }

    ArrayList<Circumscriptie> getCircumscriptii() {
        return this.circumscriptii;
    }

    ArrayList<Candidat> getCandidati() {
        return this.candidati;
    }

    ArrayList<Votant> getGlb_votanti() {
        return this.glb_votanti;
    }

    void setId(String id) {
        this.id = id;
    }

    void setNume(String nume) {
        this.nume = nume;
    }

    void setFrauda(Frauda frauda) {
        this.frauda = frauda;
    }

    void pornesteAlegerile() {
        this.started = true;
    }

    void terminaAlegerile() {
        if (!this.started)
            return;
        this.finished = true;
    }

    void adaugaCircumscriptie(Circumscriptie c) {
        if (!this.started) {
            System.out.println("EROARE: Nu este perioada de votare");
            return;
        }
        if (gasesteCircumscriptie(c.getNume()) != null) {
            System.out.println("EROARE: Deja exista o circumscriptie cu numele " + c.getNume());
            return;
        }
        circumscriptii.add(c);
        System.out.println("S-a adaugat circumscriptia " + c.getNume());
    }

    Circumscriptie gasesteCircumscriptie(String nume) {
        for (Circumscriptie circum : circumscriptii) {
            if (circum.getNume().equals(nume))
                return circum;
        }
        return null;
    }

    void adaugaCandidat(Candidat cndd) {
        if (this.gasesteCandidat(cndd.getCnp()) != null) {
            System.out.println("EROARE: Candidatul " + cndd.getNume() + " are deja acelasi CNP");
            return;
        }
        if (cndd.getCnp().length() != 13) {
            System.out.println("EROARE: CNP invalid");
            return;
        }
        if (cndd.getVarsta() < 35) {
            System.out.println("EROARE: Varsta invalida");
            return;
        }
        candidati.add(cndd);
        System.out.println("S-a adaugat candidatul " + cndd.getNume());
    }

    void adaugaVotantgbl(Votant vnt) {
        glb_votanti.add(vnt);
    }

    Candidat gasesteCandidat(String cnp) {
        for (Candidat cndd : candidati) {
            if (cndd.getCnp().equals(cnp)) {
                return cndd;
            }
        }
        return null;
    }

    void eliminareVotant(Votant vnt) {
        glb_votanti.remove(vnt);
    }

    void printareCandidati() {
        if (candidati.isEmpty()) {
            System.out.println("GOL: Nu sunt candidati");
            return;
        }
        ArrayList<Candidat> copy = (ArrayList<Candidat>) candidati.clone();
        Collections.sort(copy);
        System.out.println("Candidatii:");
        for (Candidat candidat : copy) {
            System.out.println(candidat.getNume() + " " + candidat.getCnp() + " " + candidat.getVarsta());
        }
    }

    Votant gasesteVotantPestetot(String cnpvnt) {
        for (Votant votant : glb_votanti) {
            if (cnpvnt.equals(votant.getCnp()))
                return votant;
        }
        return null;
    }

    void creareRaport() {
        for (Candidat candidat : candidati) {
            int nrVoturi = 0;
            for (Votant votant : glb_votanti) {
                if (candidat.getNume().equals(votant.getVotulmeu().getCandidatulpref().getNume())
                        && votant.getVotulmeu().getValidarevot())
                    nrVoturi++;
            }
            statistici.add(new StatisticiAlegere(candidat.getNume(), candidat.getCnp(), nrVoturi));
        }
        Collections.sort(statistici);
    }

    void elminareDuplicateRaport() {
        for (int i = 0; i < statistici.size(); i++) {
            for (int j = i + 1; j < statistici.size(); j++) {
                if (statistici.get(j).getNumeCandidat().equals(statistici.get(i).getNumeCandidat()) &&
                        statistici.get(j).getCnpCandidat().equals(statistici.get(i).getCnpCandidat()) &&
                        statistici.get(j).getNrVoturiAlegereCandidat() == statistici.get(i).getNrVoturiAlegereCandidat())
                    statistici.remove(j);
            }
        }
    }

    void afisareRaportVotur() {
        System.out.println("Raport voturi Romania:");
        for (StatisticiAlegere status : statistici) {
            System.out.println(status.getNumeCandidat() + " " + status.getCnpCandidat() + " - " + status.getNrVoturiAlegereCandidat());
        }
    }

    int nrTotalVoturi() {
        int nrVoturipeTara = 0;
        for (StatisticiAlegere status : statistici) {
            nrVoturipeTara += status.getNrVoturiAlegereCandidat();
        }
        return nrVoturipeTara;
    }

    void adaugaInFrauda(Votant vnt, Circumscriptie c) {
        frauda.adaugaInFrauda(vnt, c);
    }

    void afisareFraude() {
        frauda.afisareFraude();
    }
}