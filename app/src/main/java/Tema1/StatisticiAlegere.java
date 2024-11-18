package Tema1;

public class StatisticiAlegere implements Comparable {
    String numeCandidat;
    String cnpCandidat;
    int nrVoturiAlegereCandidat;

    public StatisticiAlegere() {
    }

    public StatisticiAlegere(String numeCandidta, String cnpCandidat, int nrVoturiAlegere) {
        this.numeCandidat = numeCandidta;
        this.cnpCandidat = cnpCandidat;
        this.nrVoturiAlegereCandidat = nrVoturiAlegere;
    }

    // ordinea e pusa invers fata de metoda compareTo din clasa
    // votant pentru a ordona descrescator statisticile, dupa cum zice in cerinta
    @Override
    public int compareTo(Object o) {
        if (((StatisticiAlegere) o).nrVoturiAlegereCandidat == this.nrVoturiAlegereCandidat)
            return StringComp.strcmp(((StatisticiAlegere) o).cnpCandidat, cnpCandidat);
        return ((StatisticiAlegere) o).nrVoturiAlegereCandidat - this.nrVoturiAlegereCandidat;
    }
}