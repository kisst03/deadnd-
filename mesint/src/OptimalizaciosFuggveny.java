public interface OptimalizaciosFuggveny {
    // Kiszámolja a függvény értékét a megadott kromoszómaértékekre
    double szamol(double[] kromoszomaErtekek);

    // Visszaadja a változók számát (dimenziót)
    int getDimenzio();

    // Visszaadja a változók értelmezési tartományát [min, max]
    double[] getErtekTerulet();
}