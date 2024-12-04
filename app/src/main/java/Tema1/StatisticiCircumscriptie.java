package Tema1;

public class StatisticiCircumscriptie implements Comparable {
    private String numeCandidat;
    private String cnpCandidat;
    private int nrVoturiCircumCandidat;

    public StatisticiCircumscriptie() {
    }

    public StatisticiCircumscriptie(String numeCandidta, String cnpCandidat, int nrVoturiCircum) {
        this.setNumeCandidat(numeCandidta);
        this.setCnpCandidat(cnpCandidat);
        this.setNrVoturiCircumCandidat(nrVoturiCircum);
    }

    //gettere si settere pentru incapsulare
    String getNumeCandidat() {
        return this.numeCandidat;
    }

    String getCnpCandidat() {
        return this.cnpCandidat;
    }

    int getNrVoturiCircumCandidat() {
        return this.nrVoturiCircumCandidat;
    }

    void setNumeCandidat(String numeCandidat) {
        this.numeCandidat = numeCandidat;
    }

    void setCnpCandidat(String cnpCandidat) {
        this.cnpCandidat = cnpCandidat;
    }

    void setNrVoturiCircumCandidat(int nrVoturiCircumCandidat) {
        this.nrVoturiCircumCandidat = nrVoturiCircumCandidat;
    }

    // ordinea e pusa invers fata de metoda compareTo din clasa
    // votant pentru a ordona descrescator statisticile, dupa cum zice in cerinta
    @Override
    public int compareTo(Object o) {
        if (((StatisticiCircumscriptie) o).getNrVoturiCircumCandidat() == this.nrVoturiCircumCandidat)
            return StringComp.strcmp(((StatisticiCircumscriptie) o).getCnpCandidat(), this.cnpCandidat);
        return ((StatisticiCircumscriptie) o).getNrVoturiCircumCandidat() - this.nrVoturiCircumCandidat;
    }
}