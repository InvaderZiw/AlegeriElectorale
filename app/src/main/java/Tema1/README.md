### Introducere

Pentru realizarea aplicației care gestionează procesele electorale într-un mod minimalist, am implementat următoarele clase ce reprezintă elementele de bază ale unei alegeri electorale:

* Alegeri
* Circumscripție
* Persoană
* Candidat
* Votant
* Vot
* Fraudă

Astfel, pentru gestionarea acțiunilor specifice alegerilor (adăugare candidat, detectare voturi fraudate, afișare statistici etc.), am construit clasele:

* Hoster – reprezintă un wrapper care detectează diferite erori (cele mai frecvente) și realizează acțiunile comenzilor aferente.
* Regiune – reține circumscripțiile din regiunea respectivă, însumează numărul total de voturi și calculează voturile din regiune pentru un anumit candidat.  voturile din regiunea respectiva pentru un anumit candida
* StatisticiCircumscripție/StatisticiAlegere – stochează numele, CNP-ul și numărul de voturi ale unui anumit candidat dintr-o circumscripție sau o alegere specifică.
* StringComp – o clasă care compară două stringuri printr-o metodă statică (similar cu strcmp din C/C++).


### Gestionarea si implementarea comenzilor

  În Hoster, țin un ArrayList de alegeri, astfel atunci când creez obiectul Alegeri, verifică mai întâi
  dacă există alegeri cu același id in listă.

0. Verific mai întâi dacă mai există o alegere cu ID-ul dat. Doar atunci creez obiectul și adaug alegerea în Hoster.

1. În clasa Alegeri, am creat o variabilă boolean care indică dacă alegerea este pornită sau nu. Aceasta este, în mod implicit, setată pe false la momentul creării obiectului.

2. În clasa Alegeri, există o listă de circumscripții care cuprinde toate circumscripțiile alegerii respective. Înainte de adăugare, verific dacă alegerile au început, dacă alegerea există și dacă mai există o circumscripție cu același nume.

3. Caut alegerea cu ajutorul ID-ului, apoi caut în obiectul Alegeri circumscripția și o elimin. Fac aceleași verificări ca în comanda precedentă.

4. Creez un obiect de tip Candidat (nume, CNP, vârstă), verific vârsta și CNP-ul (să aibă 13 cifre), iar după verificări, adaug candidatul în Hoster.

5. Similar cu eliminarea circumscripțiilor, însă, deoarece voturile sunt ținute în clasa Candidat, acestea sunt șterse automat.

6. Construiesc un obiect de tip Votant, fac verificările pentru alegere și pentru existența circumscripțiilor, apoi verific vârsta, CNP-ul și dacă mai există un alt votant cu aceleași date. Adaug votantul în lista de votanți a circumscripției și în lista globală a tuturor votanților din alegere.

7. Fac o copie a listei de candidați din Alegeri, pe care o sortez cu Collections.sort(). Clasa Persoană (extinsă de Candidat și Votant) implementează funcția compareTo, folosindu-se de StringComp.strcmp(). Afișez rezultatul în formatul cerut.

8. Similar cu comanda anterioară.

9. Verific alegerea, extrag candidatul respectiv din lista de candidați, verific dacă votul este pentru candidatul extras, verific dacă votantul este înregistrat în lista globală de votanți și în lista circumscripției.
   Dacă votantul este înregistrat global, dar nu se află în circumscripția unde a votat, se consideră fraudă.
   Fiecare votant are o variabilă vot, inițializată cu null la crearea obiectului. Dacă aceasta diferă de null, votantul a încercat să voteze de două ori și se consideră fraudă.
   Dacă toate condițiile sunt îndeplinite, votul este validat și stocat în clasa Candidat.

10. În clasa Alegeri, am adăugat variabila finished, care indică dacă o alegere s-a terminat. Nu este permis ca finished să fie true dacă start este false.

11. Mă asigur că există alegerea cu ID-ul dat, că aceasta s-a terminat și că sunt persoane care au votat în circumscripția respectivă. Pentru a determina numărul de voturi ale unui candidat din circumscripție, iau fiecare candidat din alegere și verific fiecare vot. Informațiile (nume, CNP, număr de voturi) sunt stocate în StatisticiCircumscripție, pe care le sortez descrescător.

12. Procedez similar cu explicația de mai sus, dar analizez votanții din lista globală.

13. Analizez o circumscripție: calculez numărul total de voturi din circumscripție și din alegeri, stabilesc procentajul voturilor pentru fiecare candidat și afișez rezultatele.

14. Am creat o nouă clasă Regiune care reține toate circumscripțiile din regiunea respectivă. Folosind un LinkedHashSet, elimin duplicatele și le convertesc înapoi într-un ArrayList. Creez obiectele de tip Regiune, iar pentru fiecare regiune calculez numărul de voturi. Determin candidatul cu cele mai multe voturi folosind un HashMap<Integer, Candidat>, unde cheia este numărul de voturi. Afișez rezultatele.

15. Votanții care au comis fraude sunt stocați, împreună cu circumscripția lor, într-un HashMap<Votant, Circumscripție>. Parcurg setul de chei în ordine inversă folosind Collections.reverse(), apoi afișez valoarea, cheia și CNP-ul votantului.

16. Caut alegerea în lista din Hoster. Dacă o găsesc, o elimin; altfel, afișez un mesaj corespunzător.

17. Iterez prin lista de alegeri și afișez ID-ul și numele fiecăreia.

18. Ies din funcția de rulare a aplicației.

    P.S. Verificările au fost efectuate pentru fiecare comandă, însă multe se repetă, motiv pentru care nu sunt menționate de fiecare dată.