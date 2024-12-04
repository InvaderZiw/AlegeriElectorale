package Tema1;

public abstract class Persoana implements Comparable {
    private String nume;
    private String cnp;
    private int varsta;

    public Persoana() {
    }

    //gettere si settere pentru incapsulare(prima data sunt geterele si dupa seterele)
    String getNume() {
        return this.nume;
    }

    String getCnp() {
        return this.cnp;
    }

    int getVarsta() {
        return this.varsta;
    }

    void setNume(String nume) {
        this.nume = nume;
    }

    void setCnp(String cnp) {
        this.cnp = cnp;
    }

    void setVarsta(int varsta) {
        this.varsta = varsta;
    }

    @Override
    public int compareTo(Object o) {
        if (o instanceof Votant)
            return StringComp.strcmp(this.cnp, ((Votant) o).getCnp());
        if (o instanceof Candidat)
            return StringComp.strcmp(this.cnp, ((Candidat) o).getCnp());
        return 0;
    }
}