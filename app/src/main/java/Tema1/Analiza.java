package Tema1;

import java.util.*;

public class Analiza {
    private Alegeri alegere;
    private Circumscriptie circumscriptie;

    public Analiza(Alegeri alegere) {
        this.setAlegere(alegere);
    }

    public Analiza(Alegeri alegere, Circumscriptie circumscriptie) {
        this.setCircumscriptie(circumscriptie);
        this.setAlegere(alegere);
    }

    //settere pentru incapsulare
    void setAlegere(Alegeri alegere) {
        this.alegere = alegere;
    }

    void setCircumscriptie(Circumscriptie circumscriptie) {
        this.circumscriptie = circumscriptie;
    }

    void analizaCircumscriptie() {
        if (alegere.gasesteCircumscriptie(circumscriptie.getNume()) == null)
            return;
        int voturicircum = circumscriptie.nrTotalVoturi();
        int voturialg = alegere.nrTotalVoturi();
        int procvoturicircum = (int) (((double) voturicircum / voturialg) * 100);
        circumscriptie.creareRaport(alegere);
        String nume = circumscriptie.getStatistici().get(0).getNumeCandidat();
        String cnp = circumscriptie.getStatistici().get(0).getCnpCandidat();
        int voturimax = circumscriptie.getStatistici().get(0).getNrVoturiCircumCandidat();
        int procvoturicndd = (int) (((double) voturimax / voturicircum) * 100);
        System.out.println("In " + circumscriptie.getNume() + " au fost " + voturicircum + " voturi din " +
                voturialg + ". Adica " + procvoturicircum + "%. Cele mai multe voturi au " +
                "fost stranse de " + cnp + " " + nume + ". Acestea constituie " + procvoturicndd + "% din " +
                "voturile circumscriptiei.");
    }

    void analizaAlegere() {
        int voturialg = alegere.nrTotalVoturi();
        System.out.println("In Romania au fost " + voturialg + " voturi.");
        LinkedHashSet<String> aux = new LinkedHashSet<>();

        // eliminam duplicatele cu un LinkedHashSet
        for (Circumscriptie circumscriptie : alegere.getCircumscriptii()) {
            circumscriptie.creareRaport(alegere);
            aux.add(circumscriptie.getRegiune());
        }
        ArrayList<Regiune> regiuni = new ArrayList<>();
        for (String each : aux) {
            regiuni.add(new Regiune(each));
        }
        for (Regiune reg : regiuni) {
            for (Circumscriptie circumscriptie : alegere.getCircumscriptii()) {
                if (reg.getNume().equals(circumscriptie.getRegiune())) {
                    reg.adaugaCircumscriptie(circumscriptie);
                }
            }
        }
        Collections.sort(regiuni);
        for (Regiune reg : regiuni) {
            HashMap<Integer, Candidat> MapareVoturiMax = new HashMap<>();
            for (Candidat candidat : alegere.getCandidati()) {
                MapareVoturiMax.put(reg.nrVoturiCandidat(candidat), candidat);
            }
            int max = reg.nrVoturiCandidat(alegere.getCandidati().get(0));
            for (Candidat candidat : alegere.getCandidati()) {
                if (max < reg.nrVoturiCandidat(candidat))
                    max = reg.nrVoturiCandidat(candidat);
            }
            Candidat candidatminune = MapareVoturiMax.get(max);
            // am det candidatul cu nr maxim de voturi din regiunea reg
            int nrVoturiRegiune = reg.insumareVoturi();
            int procCandMax = (int) (((double) max / nrVoturiRegiune) * 100);
            int procRegiune = (int) (((double) nrVoturiRegiune / voturialg) * 100);
            System.out.println("In " + reg.getNume() + " au fost " + nrVoturiRegiune +
                    " voturi din " + voturialg + ". Adica " + procRegiune + "%. Cele mai " +
                    "multe voturi au fost stranse de " + candidatminune.getCnp() + " " + candidatminune.getNume() +
                    ". Acestea constituie " + procCandMax + "% din voturile regiunii.");
        }
    }
}