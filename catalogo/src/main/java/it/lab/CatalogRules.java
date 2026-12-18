// UD01 · Regola di business testata dalla build: stato di un prodotto in base alla giacenza.
package it.lab;
// Regole di business del catalogo: classe di sole funzioni statiche, non istanziabile.
public final class CatalogRules {
    // Costruttore privato: impedisce di creare istanze.
    private CatalogRules() {}
    // Restituisce lo stato di disponibilità in base alla giacenza.
    public static String status(int stock) {
        // Una giacenza negativa non è valida: lancia un'eccezione (verificato da CatalogRulesTest).
        if (stock < 0) throw new IllegalArgumentException("Stock negativo");
        // ERRORE VOLUTO (UD08): con 0 o 1 pezzo il prodotto risulta esaurito. Il test positiveStockIsAvailable,
        // che si aspetta AVAILABLE con 1 pezzo, fallisce durante la build: la Pipeline si ferma prima del rilascio.
        return stock <= 1 ? "SOLD_OUT" : "AVAILABLE";
    }
}
