package Tema1;

import java.util.*;

public class Analiza {
    Alegeri alegere;
    Circumscriptie circumscriptie;

    public Analiza(Alegeri alegere) {
        this.alegere = alegere;
    }

    public Analiza(Alegeri alegere, Circumscriptie circumscriptie) {
        this.alegere = alegere;
        this.circumscriptie = circumscriptie;
    }

    void analizaCircumscriptie() {
        if (alegere.gasesteCircumscriptie(circumscriptie.nume) == null)
            return;
        int voturicircum = circumscriptie.nrTotalVoturi();
        int voturialg = alegere.nrTotalVoturi();
        int procvoturicircum = (int) (((double) voturicircum / voturialg) * 100);
        circumscriptie.creareRaport(alegere);
        String nume = circumscriptie.statistici.get(0).numeCandidat;
        String cnp = circumscriptie.statistici.get(0).cnpCandidat;
        int voturimax = circumscriptie.statistici.get(0).nrVoturiCircumCandidat;
        int procvoturicndd = (int) (((double) voturimax / voturicircum) * 100);
        System.out.println("In " + circumscriptie.nume + " au fost " + voturicircum + " voturi din " +
                voturialg + ". Adica " + procvoturicircum + "%. Cele mai multe voturi au " +
                "fost stranse de " + cnp + " " + nume + ". Acestea constituie " + procvoturicndd + "% din " +
                "voturile circumscriptiei.");
    }

    void analizaAlegere() {
        int voturialg = alegere.nrTotalVoturi();
        System.out.println("In Romania au fost " + voturialg + " voturi.");
        LinkedHashSet<String> aux = new LinkedHashSet<>();

        // eliminam duplicatele cu un LinkedHashSet
        for (Circumscriptie circumscriptie : alegere.circumscriptii) {
            circumscriptie.creareRaport(alegere);
            aux.add(circumscriptie.regiune);
        }
        ArrayList<Regiune> regiuni = new ArrayList<>();
        for (String each : aux) {
            regiuni.add(new Regiune(each));
        }
        for (Regiune reg : regiuni) {
            for (Circumscriptie circumscriptie : alegere.circumscriptii) {
                if (reg.nume.equals(circumscriptie.regiune)) {
                    reg.adaugaCircumscriptie(circumscriptie);
                }
            }
        }
        Collections.sort(regiuni);
        for (Regiune reg : regiuni) {
            HashMap<Integer, Candidat> MapareVoturiMax = new HashMap<>();
            for (Candidat candidat : alegere.candidati) {
                MapareVoturiMax.put(reg.nrVoturiCandidat(candidat), candidat);
            }
            int max = reg.nrVoturiCandidat(alegere.candidati.get(0));
            for (Candidat candidat : alegere.candidati) {
                if (max < reg.nrVoturiCandidat(candidat))
                    max = reg.nrVoturiCandidat(candidat);
            }
            Candidat candidatminune = MapareVoturiMax.get(max);
            // am det candidatul cu nr maxim de voturi din regiunea reg
            int nrVoturiRegiune = reg.insumareVoturi();
            int procCandMax = (int) (((double) max / nrVoturiRegiune) * 100);
            int procRegiune = (int) (((double) nrVoturiRegiune / voturialg) * 100);
            System.out.println("In " + reg.nume + " au fost " + nrVoturiRegiune +
                    " voturi din " + voturialg + ". Adica " + procRegiune + "%. Cele mai " +
                    "multe voturi au fost stranse de " + candidatminune.cnp + " " + candidatminune.nume +
                    ". Acestea constituie " + procCandMax + "% din voturile regiunii.");
        }
    }
}