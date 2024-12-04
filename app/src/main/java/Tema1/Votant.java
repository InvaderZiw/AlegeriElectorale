package Tema1;

public class Votant extends Persoana {
    private boolean indemn;
    private Vot votulmeu = null;

    public Votant() {
    }

    public Votant(String nume, String cnp, int varsta, boolean indemn) {
        super.setNume(nume);
        super.setCnp(cnp);
        super.setVarsta(varsta);
        this.setIndemn(indemn);
    }

    //gettere si settere pentru incapsulare
    Vot getVotulmeu() {
        return this.votulmeu;
    }

    void setVotulmeu(Vot votulmeu) {
        this.votulmeu = votulmeu;
    }

    void setIndemn(boolean indemn) {
        this.indemn = indemn;
    }

    // metode ce adauga vot pentru un anumit candidat la alegere
    void DepuneVot(Candidat cnd) {
        this.setVotulmeu(new Vot(indemn, cnd));
        cnd.adaugaVotptrcndd(this.getVotulmeu());
    }
}