package Tema1;

import org.checkerframework.checker.units.qual.A;

import javax.swing.plaf.IconUIResource;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import java.text.*;

import static java.lang.System.exit;

public class App {
    private final Scanner scanner;

    public App(InputStream input) {
        this.scanner = new Scanner(input);
    }

    public void run() {
        // Implementați aici cerințele din enunț
        // Pentru citirea datelor de la tastatura se folosește câmpul scanner.
        Hoster gazda = new Hoster();
        while (true) {
            int comanda = scanner.nextInt();
            scanner.nextLine();  // scoatem \n din parametrii de comenzi
            if (comanda == 0) {
                String info = scanner.nextLine();
                String input_id_alr = "" + info.subSequence(0, 2);
                String input_nume_alr = "" + info.subSequence(3, info.length());
                gazda.creareAlegere(input_id_alr, input_nume_alr);
            }
            if (comanda == 1) {
                String pornireAlegere = scanner.nextLine();
                gazda.pornireAlegere(pornireAlegere);
            }
            if (comanda == 2) {
                String info = scanner.nextLine();
                String input_id_alr = "" + info.subSequence(0, 2);
                // indexul celui de al doilea spatiu din info
                int index = info.indexOf(' ', 4);
                String input_nume_crmst = "" + info.subSequence(3, index);
                String region = "" + info.subSequence(index + 1, info.length());
                Circumscriptie c = new Circumscriptie(input_nume_crmst, region);
                gazda.adaugareCircumscriptie(c, input_id_alr);
            }
            if (comanda == 3) {
                String info = scanner.nextLine();
                String input_id_alegere = "" + info.subSequence(0, 2);
                String nume_circums = "" + info.subSequence(3, info.length());
                gazda.elminareCircumscriptie(input_id_alegere, nume_circums);
            }
            if (comanda == 4) {
                String info = scanner.nextLine();
                String input_id_alr = "" + info.subSequence(0, 2);
                // indexul celui de al doilea spatiu din info
                int index = info.indexOf(' ', 4);
                String input_cnp = "" + info.subSequence(3, index);
                int input_varsta = Integer.parseInt("" + info.subSequence(index + 1, index + 3));
                String input_nume = "" + info.subSequence(index + 4, info.length());
                Candidat candidat = new Candidat(input_nume, input_cnp, input_varsta);
                gazda.adaugaCandidat(input_id_alr, candidat);
            }
            if (comanda == 5) {
                String info = scanner.nextLine();
                String input_id_alr = "" + info.subSequence(0, 2);
                String input_cnp = "" + info.subSequence(3, info.length());
                gazda.eliminareCandidat(input_id_alr, input_cnp);
            }
            if (comanda == 6) {
                String info = scanner.nextLine();
                String input_id_alr = "" + info.subSequence(0, 2);

                // indexul la al doilea spatiu din info
                int index = info.indexOf(' ', 3);
                String input_nume_crmst = "" + info.subSequence(3, index);

                // index la al treilea spatiu
                int index1 = info.indexOf(' ', index + 1);
                String input_cnp = "" + info.subSequence(index + 1, index1);

                // indexul la al patrulea spatiu
                int index2 = info.indexOf(' ', index1 + 1);
                int input_varsta = Integer.parseInt("" + info.subSequence(index1 + 1, index2));

                // indexul la al cincilea spatiu
                int index3 = info.indexOf(' ', index2 + 1);
                String input_inde = "" + info.subSequence(index2 + 1, index3);
                boolean input_indemn = false;
                input_indemn = input_inde.equals("da");

                // sunt invers, da inseamna ca da, este neindemandatic si nu inseaman ca nu, nu este neindemanatic
                // asa ca am negat inputul de adevar
                input_indemn = !input_indemn;
                String input_nume = "" + info.subSequence(index3 + 1, info.length());
                Votant votant = new Votant(input_nume, input_cnp, input_varsta, input_indemn);
                gazda.adaugareVotant(input_id_alr, input_nume_crmst, votant);
            }
            if (comanda == 7) {
                String input_id_alr = scanner.next();
                gazda.afisareCandidatiptralg(input_id_alr);
            }
            if (comanda == 8) {
                String info = scanner.nextLine();
                String input_id_alr = "" + info.subSequence(0, 2);
                String input_nume_crmst = "" + info.subSequence(3, info.length());
                gazda.afisareVotanti(input_id_alr, input_nume_crmst);
            }
            if (comanda == 9) {
                String info = scanner.nextLine();
                String input_id_alr = "" + info.subSequence(0, 2);
                int index = info.indexOf(' ', 3);
                String input_nume_crmst = "" + info.subSequence(3, index);
                int index1 = info.indexOf(' ', index + 1);
                String input_cnp_votant = "" + info.subSequence(index + 1, index1);
                String input_cnp_candidat = "" + info.subSequence(index1 + 1, info.length());
                gazda.setareVot(input_id_alr, input_nume_crmst, input_cnp_votant, input_cnp_candidat);
            }
            if (comanda == 10) {
                String info = scanner.nextLine();
                String input_id_alr = info;
                gazda.oprireAlegere(input_id_alr);
            }
            if (comanda == 11) {
                String info = scanner.nextLine();
                String input_id_alr = "" + info.subSequence(0, 2);
                String input_nume_circ = "" + info.subSequence(3, info.length());
                gazda.afisareCandidati(input_id_alr, input_nume_circ);
            }
            if (comanda == 12) {
                String info = scanner.nextLine();
                String input_id_alr = info;
                gazda.afisareCandidati(input_id_alr);
            }
            if (comanda == 13) {
                String info = scanner.nextLine();
                String input_id_alr = "" + info.subSequence(0, 2);
                String input_nume_circ = "" + info.subSequence(3, info.length());
                gazda.analizaCircumscriptie(input_id_alr, input_nume_circ);
            }
            if (comanda == 14) {
                String info = scanner.nextLine();
                String input_id_alr = info;
                gazda.analizaAlegere(input_id_alr);
            }
            if (comanda == 15) {
                String info = scanner.nextLine();
                String input_id_alr = info;
                gazda.aflareFraude(input_id_alr);
            }
            if (comanda == 16) {
                String info = scanner.nextLine();
                String input_id_alr = info;
                gazda.stergereAlegere(input_id_alr);
            }
            if (comanda == 17) {
                gazda.afisareAlegeri();
            }
            if (comanda == 18) {
                return;
            }
        }
    }

    public static void main(String[] args) {
        App app = new App(System.in);
        app.run();
    }
}