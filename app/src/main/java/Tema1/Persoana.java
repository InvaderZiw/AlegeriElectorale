package Tema1;

public class Persoana implements Comparable {
    String nume;
    String cnp;
    int varsta;

    public Persoana() {
    }

    public Persoana(String nume, String cnp, int varsta) {
        this.nume = nume;
        this.cnp = cnp;
        this.varsta = varsta;
    }

    @Override
    public int compareTo(Object o) {
        if (o instanceof Votant)
            return StringComp.strcmp(this.cnp, ((Votant) o).cnp);
        if (o instanceof Candidat)
            return StringComp.strcmp(this.cnp, ((Candidat) o).cnp);
        return 0;
    }
}