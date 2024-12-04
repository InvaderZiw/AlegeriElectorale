package Tema1;

import java.util.ArrayList;

/*
    Aceasta clasa are rolul de wrapper la Arraylist ul de alegerei
 */

public class Hoster {
    private final ArrayList<Alegeri> alegeri = new ArrayList<>();

    public Hoster() {
    }

    void creareAlegere(String id, String nume) {
        if (!alegeri.isEmpty()) {
            for (Alegeri alr : alegeri) {
                if (alr.getId().equals(id)) {
                    System.out.println("EROARE: Deja exista alegeri cu id " + alr.getId());
                    return;
                }
            }
        }
        alegeri.add(new Alegeri(id, nume));
        System.out.println("S-au creat alegerile " + nume);
    }

    void pornireAlegere(String id) {
        for (Alegeri alr : alegeri) {
            if (id.equals(alr.getId())) {
                if (alr.getStarted()) {
                    System.out.println("EROARE: Alegerile deja au inceput");
                    return;
                }
                System.out.println("Au pornit alegerile " + alr.getNume());
                alr.pornesteAlegerile();
                return;
            }
        }
        System.out.println("EROARE: Nu exista alegeri cu acest id");
    }

    // metoda care returneaza alegerea cu un id specificat
    Alegeri gasesteAlegere(String id) {
        for (Alegeri alr : alegeri) {
            if (alr.getId().equals(id))
                return alr;
        }
        return null;
    }

    void adaugareCircumscriptie(Circumscriptie c, String id_alegere) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        alegere.adaugaCircumscriptie(c);
    }

    void elminareCircumscriptie(String id_alegere, String nume_circ) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getStarted()) {
            System.out.println("EROARE: Nu este perioada de votare");
            return;
        }
        Circumscriptie circ = alegere.gasesteCircumscriptie(nume_circ);

        if (circ == null) {
            System.out.println("EROARE: Nu exista o circumscriptie cu numele " + nume_circ);
            return;
        }
        alegere.getCircumscriptii().remove(circ);
        System.out.println("S-a sters circumscriptia " + circ.getNume());
    }

    void adaugaCandidat(String id_alegere, Candidat cndd) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getStarted()) {
            System.out.println("EROARE: Nu este perioada de votare");
            return;
        }
        alegere.adaugaCandidat(cndd);
    }

    void eliminareCandidat(String id_alegere, String cnp) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getStarted()) {
            System.out.println("EROARE: Nu este perioada de votare");
            return;
        }
        Candidat cndd = alegere.gasesteCandidat(cnp);

        if (cndd == null) {
            System.out.println("EROARE: Nu exista un candidat cu CNP-ul " + cnp);
            return;
        }
        // avand in vedere ca voturie apartin clasei candidat (atributele din vot sunt private), se sterg automat
        alegere.getCandidati().remove(cndd);
        System.out.println("S-a sters candidatul " + cndd.getNume());
    }

    void adaugareVotant(String id_alegere, String nume_circ, Votant votant) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getStarted()) {
            System.out.println("EROARE: Nu este perioada de votare");
            return;
        }
        Circumscriptie circ = alegere.gasesteCircumscriptie(nume_circ);
        if (circ == null) {
            System.out.println("EROARE: Nu exista o circumscriptie cu numele " + nume_circ);
            return;
        }
        circ.adaugaVotant(votant);
        alegere.adaugaVotantgbl(votant);
    }

    void afisareCandidatiptralg(String id_alegere) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!(alegere.getStarted() || alegere.getFinished())) {
            System.out.println("EROARE: Inca nu au inceput alegerile");
            return;
        }
        alegere.printareCandidati();
    }

    void afisareVotanti(String id_alegere, String nume_circ) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!(alegere.getStarted() || alegere.getFinished())) {
            System.out.println("EROARE: Inca nu au inceput alegerile");
            return;
        }
        Circumscriptie circ = alegere.gasesteCircumscriptie(nume_circ);
        if (circ == null) {
            System.out.println("EROARE: Nu exista o circumscriptie cu numele " + nume_circ);
            return;
        }
        circ.printareVotanti();
    }

    void setareVot(String id_alegere, String nume_circ, String cnpVnt, String cnpCndd) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getStarted()) {
            System.out.println("EROARE: Nu este perioada de votare");
            return;
        }
        Candidat cndd = alegere.gasesteCandidat(cnpCndd);
        if (cndd == null) {
            System.out.println("EROARE: Nu exista un candidat cu CNP-ul " + cnpCndd);
            return;
        }

        if (alegere.gasesteVotantPestetot(cnpVnt) == null) {
            System.out.println("EROARE: Nu exista un votant cu CNP-ul " + cnpVnt);
            return;
        }

        Circumscriptie circ = alegere.gasesteCircumscriptie(nume_circ);
        if (circ == null) {
            System.out.println("EROARE: Nu exista o circumscriptie cu numele " + nume_circ);
            return;
        }
        // Am verificat mai sus daca votantul se afla in ArrayListul de circumscriptii
        // daca acesta exista, daca nu se gaseste in Arraylist ul din circumscriptia din care
        // face parte, se considera frauda
        Votant votant = circ.gasesteVotant(cnpVnt);
        if (votant == null) {
            System.out.println("FRAUDA: Votantul cu CNP-ul " + cnpVnt + " a incercat sa " +
                    "comita o frauda. Votul a fost anulat");
            alegere.adaugaInFrauda(alegere.gasesteVotantPestetot(cnpVnt), circ);
            return;
        }
        if (votant.getVotulmeu() != null) {
            System.out.println("FRAUDA: Votantul cu CNP-ul " + cnpVnt + " a incercat sa " +
                    "comita o frauda. Votul a fost anulat");
            alegere.adaugaInFrauda(votant, circ);
            return;
        }
        votant.DepuneVot(cndd);
        System.out.println(votant.getNume() + " a votat pentru " + cndd.getNume());
    }

    void oprireAlegere(String id_alegere) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getStarted()) {
            System.out.println("EROARE: Nu este perioada de votare");
            return;
        }
        alegere.terminaAlegerile();
        System.out.println("S-au terminat alegerile " + alegere.getNume());
    }

    void afisareCandidati(String id_alegere, String nume_circ) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getFinished()) {
            System.out.println("EROARE: Inca nu s-a terminat votarea");
            return;
        }
        Circumscriptie circ = alegere.gasesteCircumscriptie(nume_circ);
        if (circ == null) {
            System.out.println("EROARE: Nu exista o circumscriptie cu numele " + nume_circ);
            return;
        }
        int check = 0;  //check -> verificam daca cel putin un votant a votat in circumstanta resp (votul e null)
        for (Votant votant : circ.getVotanti()) {
            if (votant.getVotulmeu() != null) {
                check = 1;
                break;
            }
        }
        if (check == 0) {
            System.out.println("GOL: Lumea nu isi exercita dreptul de vot in " +
                    nume_circ);
            return;
        }
        circ.creareRaport(alegere);
        circ.afisareRaportVoturi();
    }

    void afisareCandidati(String id_alegere) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getFinished()) {
            System.out.println("EROARE: Inca nu s-a terminat votarea");
            return;
        }
        int check = 0;   // check-> verificam daca cel putin un votant a votat in Romania
        for (Votant votant : alegere.getGlb_votanti()) {
            if (votant.getVotulmeu() != null) {
                check = 1;
                break;
            }
        }
        if (check == 0) {
            System.out.println("GOL: Lumea nu isi exercita dreptul de vot in Romania");
            return;
        }
        alegere.creareRaport();
        alegere.afisareRaportVotur();
    }

    void analizaCircumscriptie(String id_alegere, String nume_circ) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getFinished()) {
            System.out.println("EROARE: Inca nu s-a terminat votarea");
            return;
        }
        Circumscriptie circ = alegere.gasesteCircumscriptie(nume_circ);
        if (circ == null) {
            System.out.println("EROARE: Nu exista o circumscriptie cu numele " + nume_circ);
            return;
        }
        int check = 0;
        for (Votant votant : circ.getVotanti()) {
            if (votant.getVotulmeu() != null) {
                check = 1;
                break;
            }
        }
        if (check == 0) {
            System.out.println("GOL: Lumea nu isi exercita dreptul de vot in " +
                    nume_circ);
            return;
        }
        alegere.creareRaport();
        alegere.elminareDuplicateRaport();   //in cazul in care am facut si alte rapoarte
        circ.creareRaport(alegere);
        circ.elminareDuplicateRaport();
        new Analiza(alegere, circ).analizaCircumscriptie();
    }

    void analizaAlegere(String id_alegere) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getFinished()) {
            System.out.println("EROARE: Inca nu s-a terminat votarea");
            return;
        }
        int check = 0;
        for (Votant votant : alegere.getGlb_votanti()) {
            if (votant.getVotulmeu() != null) {
                check = 1;
                break;
            }
        }
        if (check == 0) {
            System.out.println("GOL: Lumea nu isi exercita dreptul de vot in Romania");
            return;
        }
        alegere.creareRaport();
        alegere.elminareDuplicateRaport();
        new Analiza(alegere).analizaAlegere();
    }

    void aflareFraude(String id_alegere) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        if (!alegere.getFinished()) {
            System.out.println("EROARE: Inca nu s-a terminat votarea");
            return;
        }
        alegere.afisareFraude();
    }

    void stergereAlegere(String id_alegere) {
        Alegeri alegere = this.gasesteAlegere(id_alegere);
        if (alegere == null) {
            System.out.println("EROARE: Nu exista alegeri cu acest id");
            return;
        }
        System.out.println("S-au sters alegerile " + alegere.getNume());
        alegeri.remove(alegere);
    }

    void afisareAlegeri() {
        if (alegeri.isEmpty()) {
            System.out.println("GOL: Nu sunt alegeri");
            return;
        }
        System.out.println("Alegeri:");
        for (Alegeri alegere : alegeri) {
            System.out.println(alegere.getId() + " " + alegere.getNume());
        }
    }
}