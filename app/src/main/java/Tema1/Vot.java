package Tema1;

public class Vot {
    private Candidat candidatulpref;
    private boolean validarevot;

    public Vot(boolean validarevot, Candidat candidatulpref) {
        this.setCandidatulpref(candidatulpref);
        this.setValidarevot(validarevot);   // Votant prost => vot invalid
    }

    //gettere si settere pentru incapsulare(prima data sunt geterele si dupa seterele)
    Candidat getCandidatulpref() {
        return this.candidatulpref;
    }

    boolean getValidarevot() {
        return this.validarevot;
    }

    void setCandidatulpref(Candidat candidatulpref) {
        this.candidatulpref = candidatulpref;
    }

    void setValidarevot(boolean validarevot) {
        this.validarevot = validarevot;
    }

}