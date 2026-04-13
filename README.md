# Progetto di Programmazione Orientata agli Oggetti (POO)
**Corso di Laurea in Ingegneria Informatica - Università della Calabria**

---

## 📌 Panoramica del Progetto
Il presente progetto software, sviluppato in linguaggio **Java**, implementa una suite di componenti modulari focalizzati sulla gestione di strutture dati lineari, il calcolo algebrico e la valutazione di espressioni matematiche. L'architettura segue rigorosamente i principi della programmazione a oggetti (astrazione, incapsulamento, ereditarietà e polimorfismo) e si avvale di interfacce grafiche (GUI) per l'interazione con l'utente.

Il repository è strutturato per rispondere a tre specifiche tracce progettuali affrontate durante il corso.

---

## 🛠 Moduli e Architettura

### 1. Strutture Dati e Algoritmi (`src/LinkedList` & `src/poo/util`)
Sviluppo di una libreria personalizzata di strutture dati lineari basata sulla gerarchia del package `poo.util`.

* **LinkedList<T>**: Implementazione di una lista a doppio puntatore ispirata alle collezioni standard di Java.
    * **Accesso Diretto**: Metodi di accesso ai nodi (primo, ultimo, ecc.) implementati direttamente tramite puntatori per ottimizzare le prestazioni, bypassando l'iteratore.
    * **ListIterator Potenziato**: Concretizzazione dei metodi `nextIndex()` e `previousIndex()` per la navigazione bidirezionale e l'ispezione degli indici di scorrimento.
    * **Ordinamento**: Implementazione di una variante statica del metodo `sort` basata sull'algoritmo **Insertion Sort**, operando esclusivamente tramite i metodi dell'interfaccia `ListIterator<T>`.

### 2. Engine di Valutazione Espressioni (`src/Espressione`)
Questo modulo implementa un valutatore di espressioni aritmetiche intere basato su un algoritmo a **due stack** (uno per gli operandi e uno per gli operatori).

* **Logica di Valutazione**: Gestione delle priorità matematiche standard (potenza > moltiplicazione/divisione/modulo > addizione/sottrazione) e dell'associatività a sinistra tramite un comparatore dedicato.
* **Ricorsione**: Le sotto-espressioni racchiuse tra parentesi tonde sono valutate mediante chiamate ricorsive.
* **Robustezza**: Validazione preventiva dell'input tramite **Espressioni Regolari (Regex)** per l'identificazione di malformazioni sintattiche.
* **Interfaccia**: GUI dedicata basata su pannelli di I/O per l'inserimento dell'espressione e la visualizzazione del risultato calcolato.

### 3. Sistema di Calcolo Polinomiale (`src/Polinomi`)
Applicazione completa per la gestione, memorizzazione e manipolazione di polinomi in una variabile.

* **Astrazione e Polimorfismo**: Supporto a molteplici tipi di implementazione sottostante, lasciando all'utente la scelta della struttura dati (ArrayList, LinkedList, Set, Map e ListaConcatenataOrdinata).
* **Funzionalità Algebriche**:
    * Operazioni binarie: Somma, sottrazione e prodotto tra due polinomi selezionati.
    * Operazioni unarie: Calcolo della derivata prima e valutazione numerica del polinomio su un valore $x$ assegnato.
* **I/O e Persistenza**: 
    * Parsing di stringhe testuali (es. `-3x^5+2x^3+4`) con validazione regex.
    * Salvataggio su file di testo e ripristino dell'intera collezione tramite selettore grafico (`JFileChooser`).
* **GUI**: Interfaccia interattiva con menu per la gestione dinamica degli oggetti grafici (`JCheckBox`) contenenti i polinomi caricati a sistema.

---

## 📂 Organizzazione della Repository
La struttura dei sorgenti rispecchia la separazione logica dei task:

```text
.
├── bin/                        # Cartella di destinazione per i file compilati (.class)
└── src/
    ├── poo/util/               # Package base: CollezioneOrdinata, ListaConcatenataOrdinata
    ├── LinkedList/             # Package liste: List, AbstractList, LinkedList
    ├── Espressione/            # Package valutatore: Logica matematica e GUI
    └── Polinomi/               # Package algebrico: Monomio, Polinomio (Astratto/Concreto) e GUI
