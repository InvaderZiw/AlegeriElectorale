package Tema1;

public class StatisticiCircumscriptie implements Comparable {
    String numeCandidat;
    String cnpCandidat;
    int nrVoturiCircumCandidat;

    public StatisticiCircumscriptie() {
    }

    public StatisticiCircumscriptie(String numeCandidta, String cnpCandidat, int nrVoturiCircum) {
        this.numeCandidat = numeCandidta;
        this.cnpCandidat = cnpCandidat;
        this.nrVoturiCircumCandidat = nrVoturiCircum;
    }

    // ordinea e pusa invers fata de metoda compareTo din clasa
    // votant pentru a ordona descrescator statisticile, dupa cum zice in cerinta
    @Override
    public int compareTo(Object o) {
        if (((StatisticiCircumscriptie) o).nrVoturiCircumCandidat == this.nrVoturiCircumCandidat)
            return StringComp.strcmp(((StatisticiCircumscriptie) o).cnpCandidat, cnpCandidat);
        return ((StatisticiCircumscriptie) o).nrVoturiCircumCandidat - this.nrVoturiCircumCandidat;
    }
}