package Tema1;

public class Votant extends Persoana {
    boolean indemn;
    Vot votulmeu;

    public Votant() {
    }

    public Votant(String nume, String cnp, int varsta, boolean indemn) {
        super(nume, cnp, varsta);
        this.indemn = indemn;
        this.votulmeu = null;
    }

    void setVot(Candidat cnd) {
        votulmeu = new Vot(indemn, cnd);
        cnd.adaugaVotptrcndd(this.votulmeu);
    }
}