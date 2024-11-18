package Tema1;

import org.checkerframework.checker.units.qual.A;

import java.awt.image.AreaAveragingScaleFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

public class Alegeri {
    String id;
    String nume;
    boolean started = false;
    boolean finished = false;
    Frauda frauda;
    ArrayList<Circumscriptie> circumscriptii = new ArrayList<>();
    ArrayList<Candidat> candidati = new ArrayList<>();
    ArrayList<Votant> glb_votanti = new ArrayList<>(); // votantii din toate circumscriptiile
    ArrayList<StatisticiAlegere> statistici = new ArrayList<>();

    public Alegeri(String id, String nume) {
        this.id = id;
        this.nume = nume;
        frauda = new Frauda();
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
        if (gasesteCircumscriptie(c.nume) != null) {
            System.out.println("EROARE: Deja exista o circumscriptie cu numele " + c.nume);
            return;
        }
        circumscriptii.add(c);
        System.out.println("S-a adaugat circumscriptia " + c.nume);
    }

    Circumscriptie gasesteCircumscriptie(String nume) {
        for (Circumscriptie circum : circumscriptii) {
            if (circum.nume.equals(nume))
                return circum;
        }
        return null;
    }

    void adaugaCandidat(Candidat cndd) {
        if (this.gasesteCandidat(cndd.cnp) != null) {
            System.out.println("EROARE: Candidatul " + cndd.nume + " are deja acelasi CNP");
            return;
        }
        if (cndd.cnp.length() != 13) {
            System.out.println("EROARE: CNP invalid");
            return;
        }
        if (cndd.varsta < 35) {
            System.out.println("EROARE: Varsta invalida");
            return;
        }
        candidati.add(cndd);
        System.out.println("S-a adaugat candidatul " + cndd.nume);
    }

    void adaugaVotantgbl(Votant vnt) {
        glb_votanti.add(vnt);
    }

    Candidat gasesteCandidat(String cnp) {
        for (Candidat cndd : candidati) {
            if (cndd.cnp.equals(cnp)) {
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
            System.out.println(candidat.nume + " " + candidat.cnp + " " + candidat.varsta);
        }
    }

    Votant gasesteVotantPestetot(String cnpvnt) {
        for (Votant votant : glb_votanti) {
            if (cnpvnt.equals(votant.cnp))
                return votant;
        }
        return null;
    }

    void creareRaport() {
        for (Candidat candidat : candidati) {
            int nrVoturi = 0;
            for (Votant votant : glb_votanti) {
                if (candidat.nume.equals(votant.votulmeu.getCandidatulpref().nume)
                        && votant.votulmeu.validarevot)
                    nrVoturi++;
            }
            statistici.add(new StatisticiAlegere(candidat.nume, candidat.cnp, nrVoturi));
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
                        statistici.get(j).nrVoturiAlegereCandidat == statistici.get(i).nrVoturiAlegereCandidat)
                    statistici.remove(j);
            }
        }
    }

    void afisareRaportVotur() {
        System.out.println("Raport voturi Romania:");
        for (StatisticiAlegere status : statistici) {
            System.out.println(status.numeCandidat + " " + status.cnpCandidat + " - " + status.nrVoturiAlegereCandidat);
        }
    }

    int nrTotalVoturi() {
        int nrVoturipeTara = 0;
        for (StatisticiAlegere status : statistici) {
            nrVoturipeTara += status.nrVoturiAlegereCandidat;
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