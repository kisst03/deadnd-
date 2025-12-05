public class GenStat {
    private final int generacioIndex;
    private final double legjobbFitness;
    private final double legrosszabbFitness;
    private final double atlagFitness;
    private final double szoras;

    public GenStat(int index, double legjobb, double legrosszabb, double atlag, double szoras) {
        this.generacioIndex = index;
        this.legjobbFitness = legjobb;
        this.legrosszabbFitness = legrosszabb;
        this.atlagFitness = atlag;
        this.szoras = szoras;
    }

    // Getterek a táblázat készítéséhez...
    public int getGeneracioIndex() { return generacioIndex; }
    public double getLegjobbFitness() { return legjobbFitness; }
    public double getLegrosszabbFitness() { return legrosszabbFitness; }
    public double getAtlagFitness() { return atlagFitness; }
    public double getSzoras() { return szoras; }
}