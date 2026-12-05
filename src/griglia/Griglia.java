// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
// Consegna 6: la Griglia<T>. Scadenza: domenica 29 novembre 2026. Il pezzo mancante: i campi e i corpi dei metodi.
package griglia;

import static org.junit.Assert.fail;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

/**
 * Una griglia di righe × colonne caselle, per qualunque tipo di valore T. Ogni
 * casella è vuota o
 * contiene un valore (mai null). Le righe e le colonne si contano da 0,
 * dall'alto e da sinistra.
 *
 * IL PEZZO MANCANTE: i campi e i corpi dei metodi segnati «scrivete qui». I
 * contratti sono nei commenti.
 * Non cambiate le intestazioni dei metodi (nome, parametri, tipo restituito) né
 * quella della classe.
 */
public class Griglia<T> implements Iterable<T> {

    private final List<T> lista;
    private final int row;
    private final int col;

    /**
     * Una griglia con tutte le caselle vuote. Se righe < 1 o colonne < 1 lancia
     * IllegalArgumentException.
     */
    public Griglia(int righe, int colonne) {
        if (righe < 1 || colonne < 1) {
            throw new IllegalArgumentException("La griglia deve avere una dimensione positiva");
        }
        row = righe;
        col = colonne;
        lista = new ArrayList<>();
        for (int i = 0; i < righe * colonne; i++) {
            lista.add(null);
        }
    }

    /** Quante righe ha la griglia. */
    public int getRighe() {
        return row;
    }

    /** Quante colonne ha la griglia. */
    public int getColonne() {
        return col;
    }

    /** Vero se la casella (riga, colonna) è dentro la griglia. */
    public boolean isDentro(int riga, int colonna) {
        if (row > riga && col > colonna && riga >= 0 && colonna >= 0) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Il valore nella casella, null se è vuota. Se la casella è fuori lancia
     * IllegalArgumentException.
     */
    public T get(int riga, int colonna) {
        if (!isDentro(riga, colonna)) {
            throw new IllegalArgumentException("La casella è fuori");
        }
        return lista.get(riga * col + colonna);
    }

    /**
     * Mette valore nella casella, al posto di quello che c'era. Se la casella è
     * fuori, o valore è null,
     * lancia IllegalArgumentException e non cambia niente.
     */
    public void metti(int riga, int colonna, T valore) {
        if (!isDentro(riga, colonna) || valore == null) {
            throw new IllegalArgumentException("La casella è fuori o il valore non è ammissibile");
        }
        lista.set(riga * col + colonna, valore);
    }

    /**
     * Svuota la casella (se era già vuota non cambia niente). Se è fuori lancia
     * IllegalArgumentException.
     */
    public void svuota(int riga, int colonna) {
        if (!isDentro(riga, colonna)) {
            throw new IllegalArgumentException("La casella è fuori");
        }
        lista.set(riga * col + colonna, null);
    }

    /** Vero se la casella è vuota. Se è fuori lancia IllegalArgumentException. */
    public boolean isVuota(int riga, int colonna) {
        if (!isDentro(riga, colonna)) {
            throw new IllegalArgumentException("La casella è fuori");
        }
        if (lista.get(riga * col + colonna) == null) {
            return true;
        } else {
            return false;
        }
    }

    /** Vero se nessuna casella è vuota. */
    public boolean isPiena() {
        for (int i = 0; i < row * col; i++) {
            if (lista.get(i) == null) {
                return false;
            }
        }
        return true;
    }

    /**
     * I valori della riga, da sinistra a destra, con null per le caselle vuote. È
     * una lista nuova: se poi
     * cambia la griglia, la lista non cambia; e se la lista si lascia cambiare,
     * cambiarla non cambia la
     * griglia. Se la riga è fuori lancia IllegalArgumentException.
     */
    public List<T> riga(int riga) {
        if (!isDentro(riga, 0)) {
            throw new IllegalArgumentException("La riga è fuori dalla griglia");
        }
        List<T> r = new ArrayList<>();
        for (int i = 0; i < col; i++) {
            r.add(get(riga, i));
        }
        return r;
    }

    /**
     * I valori della colonna, dall'alto in basso, con null per le caselle vuote. È
     * una lista nuova, come
     * per riga. Se la colonna è fuori lancia IllegalArgumentException.
     */
    public List<T> colonna(int colonna) {
        if (!isDentro(0, colonna)) {
            throw new IllegalArgumentException("La colonna è fuori dalla griglia");
        }
        List<T> r = new ArrayList<>();
        for (int i = 0; i < row; i++) {
            r.add(get(i, colonna));
        }
        return r;
    }

    /**
     * Tutte le linee della griglia, ognuna una lista nuova come per riga (con null
     * per le caselle vuote):
     * prima le righe (dalla 0), poi le colonne (dalla 0); se la griglia è quadrata,
     * poi la diagonale da (0, 0) a
     * (righe - 1, colonne - 1) e quella da (0, colonne - 1) a (righe - 1, 0).
     */
    public List<List<T>> linee() { // tutte le possibilità in cui si puo fare tris
        List<List<T>> tutte = new ArrayList<>();
        for (int i = 0; i < row; i++) { // righe
            tutte.add(riga(i));
        }
        for (int i = 0; i < col; i++) { // colonne
            tutte.add(colonna(i));
        }
        if (row == col) { // diagonali se quadrata
            List<T> diag1 = new ArrayList<>();
            List<T> diag2 = new ArrayList<>();
            for (int i = 0; i < row; i++) {
                diag1.add(get(i, i));
                diag2.add(get(i, col - 1 - i));
            }
            tutte.add(diag1);
            tutte.add(diag2);
        }
        return tutte;
    }

    /**
     * Il tris: guarda le linee nell'ordine di linee() e restituisce il valore della
     * prima linea piena di valori
     * uguali (equals): ogni casella della linea è piena, e il suo valore è uguale a
     * quello della prima casella.
     * Se nessuna linea è così, restituisce null.
     * Promette: non cambia la griglia.
     * Esempio: in una Griglia<Segno>, tris() è il segno che ha fatto tris, o null
     * se nessuno l'ha fatto.
     */
    public T tris() { // controllo se ho fatto tris
        List<List<T>> tutte = linee();
        for (int i = 0; i < tutte.size(); i++) {
            List<T> linea = tutte.get(i);
            T primaCasella = linea.get(0);
            int count = 0; // conto quante caselle sono uguali
            for (int j = 0; j < linea.size(); j++) {
                if (primaCasella != null && primaCasella.equals(linea.get(j))) {
                    count = count + 1;
                }
            }
            if (count == linea.size()) {
                return primaCasella; // c'è un tris
            }
        }
        return null; // non c'è un tris
    }

    /**
     * La griglia riga per riga, con un punto per le caselle vuote e i valori
     * scritti con il loro toString.
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int r = 0; r < getRighe(); r++) {
            for (int c = 0; c < getColonne(); c++) {
                T x = get(r, c);
                s.append(c == 0 ? "" : " ").append(x == null ? "." : x.toString());
            }
            s.append("\n");
        }
        return s.toString();
    }

    /** I valori delle caselle piene, riga per riga, da sinistra a destra (per il for). Ogni chiamata dà un iteratore
     *  nuovo, che parte dalla prima casella piena. */
    @Override
    public Iterator<T> iterator() {
        List<T> piene = new ArrayList<>();
        for (T x : lista) {
            if (x != null) {
                piene.add(x);
            }
        }
        return piene.iterator();
    }
}
