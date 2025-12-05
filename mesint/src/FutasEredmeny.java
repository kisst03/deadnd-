import java.util.List;

public class FutasEredmeny {
    private final String fuggvenyNev;
    private final int generacioSzam;
    private final int populacioMeret; // ÚJ MEZŐ
    private final String rangsorolasTipus;
    private final double lepesmeret;
    private final boolean elitizmus;
    private final double vegsőLegjobbFitness;
    private final long futasiIdoMs; // Milliszekundumban
    private final List<GenStat> statisztikak; // Generációnkénti statisztikák
    private final double[] legjobbGenom;

    public FutasEredmeny(String fuggvenyNev, int genSzam, int popMeret, String rangsorTipus, double lepes, boolean elit,
                         double fitness, long idoms, List<GenStat> statok, double[] genom) {
        this.fuggvenyNev = fuggvenyNev;
        this.generacioSzam = genSzam;
        this.populacioMeret = popMeret; // Beállítottuk az új mezőt
        this.rangsorolasTipus = rangsorTipus;
        this.lepesmeret = lepes;
        this.elitizmus = elit;
        this.vegsőLegjobbFitness = fitness;
        this.futasiIdoMs = idoms;
        this.statisztikak = statok;
        this.legjobbGenom = genom;
    }

    // Getterek a táblázatok és grafikonok készítéséhez...
    public String getFuggvenyNev() { return fuggvenyNev; }
    public int getGeneracioSzam() { return generacioSzam; }
    public int getPopulacioMeret() { return populacioMeret; } // ÚJ GETTER
    public String getRangsorolasTipus() { return rangsorolasTipus; }
    public double getLepesmeret() { return lepesmeret; }
    public boolean isElitizmus() { return elitizmus; }
    public double getVegsoLegjobbFitness() { return vegsőLegjobbFitness; }
    public long getFutasiIdoMs() { return futasiIdoMs; }
    public List<GenStat> getStatisztikak() { return statisztikak; }
    public double[] getLegjobbGenom() { return legjobbGenom; }
}