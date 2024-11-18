package Tema1;

public class Vot {
    private final Candidat candidatulpref;
    boolean validarevot;

    public Vot(boolean validarevot, Candidat candidatulpref) {
        this.candidatulpref = candidatulpref;
        this.validarevot = validarevot;  // Votant prost => vot invalid
    }

    Candidat getCandidatulpref() {
        return this.candidatulpref;
    }
}