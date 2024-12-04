package Tema1;

public class StatisticiAlegere implements Comparable {
    private String numeCandidat;
    private String cnpCandidat;
    private int nrVoturiAlegereCandidat;

    public StatisticiAlegere() {
    }

    public StatisticiAlegere(String numeCandidta, String cnpCandidat, int nrVoturiAlegere) {
        this.setNumeCandidat(numeCandidta);
        this.setCnpCandidat(cnpCandidat);
        this.setNrVoturiAlegereCandidat(nrVoturiAlegere);
    }

    //gettere si settere pentru incapsulare
    String getNumeCandidat() {
        return this.numeCandidat;
    }

    String getCnpCandidat() {
        return this.cnpCandidat;
    }

    int getNrVoturiAlegereCandidat() {
        return this.nrVoturiAlegereCandidat;
    }

    void setNumeCandidat(String numeCandidat) {
        this.numeCandidat = numeCandidat;
    }

    void setCnpCandidat(String cnpCandidat) {
        this.cnpCandidat = cnpCandidat;
    }

    void setNrVoturiAlegereCandidat(int nrVoturiAlegereCandidat) {
        this.nrVoturiAlegereCandidat = nrVoturiAlegereCandidat;
    }

    // ordinea e pusa invers fata de metoda compareTo din clasa
    // votant pentru a ordona descrescator statisticile, dupa cum zice in cerinta
    @Override
    public int compareTo(Object o) {
        if (((StatisticiAlegere) o).getNrVoturiAlegereCandidat() == this.nrVoturiAlegereCandidat)
            return StringComp.strcmp(((StatisticiAlegere) o).getCnpCandidat(), this.cnpCandidat);
        return ((StatisticiAlegere) o).getNrVoturiAlegereCandidat() - this.nrVoturiAlegereCandidat;
    }
}