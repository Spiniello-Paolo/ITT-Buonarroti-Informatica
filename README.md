# Progetti scolastici di Informatica

Repository che raccoglie esercizi, progetti e appunti di laboratorio realizzati durante il percorso di Informatica, dalla prima alla quarta superiore.

## Struttura del repository

```text
.
├── 1DS/    Prime esperienze con algoritmi e Python
├── 2DS/    Esercizi Python, liste, dizionari, dati e grafici
├── 3DS/    HTML/CSS e primi progetti Java orientati agli oggetti
├── 4DS/    Progetti Java più complessi e programmazione OOP
└── README.md
```

## Contenuti per anno

### Prima superiore - [1DS](./1DS)

Primi esercizi di programmazione e logica:

* esercizi base in Python: calcolatrice, fattoriale, media pesata, aree geometriche e viaggi;
* primi programmi con input, variabili, condizioni e cicli.

### Seconda superiore - [2DS](./2DS)

Approfondimento di Python e introduzione all'analisi dei dati:

* esercizi su liste, tuple, dizionari e cicli;
* `match` e strutture dati in Python;
* esercitazioni su file, testi e piccoli giochi;
* introduzione a `pandas` e `matplotlib` con dataset CSV.

### Terza superiore - [3DS](./3DS)

Sviluppo web e programmazione orientata agli oggetti in Java:

* **HTML**: pagine statiche con struttura, collegamenti e fogli di stile CSS;
* **Java**: classi e oggetti, incapsulamento, array, liste, eccezioni, gestione di file e prime applicazioni complete.

Alcuni progetti Java presenti:

* `PrjLife`, `PrjMatrici`, `prjArrayManipulation`
* `prjAgenziaViaggi`, `prjBackpack`, `prjBancoMensa`
* `prjBibliotecaEccezioni`, `prjGestioneCandidature`, `prjGestioneEccezioni`
* `prjCampoMinato`, `prjHangman`, `prjTris`
* `prjCifrarioDiCesare`, `prjCifrarioVignere`, `prjPlayfairCipher`
* `prjClasseScolastica`, `prjCompitoPrimo`, `prjEserciziDado`
* `prjFrazione`, `prjGCDbinario`, `prjMovePlayer`, `prjParallelArray`
* `prjPMin`, `prjProbabilitaDado`, `prjTartaglia`, `prjTTr`

### Quarta superiore - [4DS](./4DS)

Progetti Java più strutturati e approfondimento dell'OOP:

* ereditarietà, classi astratte, interfacce e polimorfismo;
* composizione, gerarchie di classi e modellazione di problemi reali;
* gestione di eccezioni, collezioni e interfacce grafiche;
* esercizi e progetti tra cui `prjAssociazioneIrpina`, `prjCentroSportivo`, `prjHangar`, `prjMorra`, `prjResizbleBar`, `prjScacchiera`, `prjSupermercato` e `prjTirocini`.

## Linguaggi e strumenti

* Python 3
* Java
* HTML e CSS
* IntelliJ IDEA
* Visual Studio Code
* Git e GitHub
* librerie Python `pandas` e `matplotlib` (per `2DS/LezionePandaMatplot`)

## Come usare il repository

Clonare il progetto:

```bash
git clone https://github.com/Spiniello-Paolo/Informatica.git
cd Informatica
```

Aprire i progetti Java con IntelliJ IDEA (o un altro IDE Java). Gli esercizi Python possono essere eseguiti da terminale con Python 3; per la lezione su pandas e matplotlib, installare prima le dipendenze:

```bash
pip install pandas matplotlib
```

## File ignorati

Per mantenere il repository pulito vengono esclusi da Git:

* le cartelle `.idea/` generate da IntelliJ IDEA;
* le cartelle di build e output gestite dai `.gitignore` dei singoli progetti;
* file non necessari all'esecuzione come PDF, immagini, video, diagrammi Flowgorithm e file temporanei;
* configurazioni locali come `.gitmessage.txt`, `.githooks/`, `.vscode/` e `tempCodeRunnerFile.py`.

Nel repository restano quindi il codice sorgente e i dati di input necessari per eseguire gli esercizi.

## Convenzioni per i commit

I messaggi di commit seguono lo standard [Conventional Commits](https://www.conventionalcommits.org/):

```text
<tipo>(<ambito>): <descrizione breve>
```

Tipi ammessi: `feat`, `fix`, `docs`, `style`, `refactor`, `perf`, `test`, `build`, `ci`, `chore`, `revert`.

Regole principali:

* descrizione in minuscolo, all'imperativo e senza punto finale;
* prima riga di massimo 72 caratteri;
* ambito opzionale tra parentesi, ad esempio `feat(java): aggiungi classe Libro`.
