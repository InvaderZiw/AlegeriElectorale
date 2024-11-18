package Tema1;

public class Vot {
    private Candidat candidatulpref;
    private Votant cineavotat;
    boolean validarevot;
    public Vot(Votant cineavotat, Candidat candidatulpref) {
        this.candidatulpref = candidatulpref;
        this.cineavotat = cineavotat;
        this.validarevot = cineavotat.indemn;  // Votant prost => vot invalid
    }
    Candidat getCandidatulpref() {
        return this.candidatulpref;
    }
}