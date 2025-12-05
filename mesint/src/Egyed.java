import java.util.Arrays;
import java.util.Random;

public class Egyed implements Comparable<Egyed> {
    private double[] genom;
    private double fitness; // A függvény értéke, minimalizálandó
    private OptimalizaciosFuggveny fuggveny;
    private Random rnd = new Random();

    // Konstruktor
    public Egyed(OptimalizaciosFuggveny fuggveny) {
        this.fuggveny = fuggveny;
        this.genom = new double[fuggveny.getDimenzio()];
    }

    // Másoló konstruktor
    public Egyed(Egyed masik) {
        this.fuggveny = masik.fuggveny;
        this.genom = Arrays.copyOf(masik.genom, masik.genom.length);
        this.fitness = masik.fitness;
    }

    // Inicializálja a genómot véletlenszerűen a tartományon belül
    public void inicializal() {
        double min = fuggveny.getErtekTerulet()[0];
        double max = fuggveny.getErtekTerulet()[1];
        for (int i = 0; i < genom.length; i++) {
            genom[i] = min + (max - min) * rnd.nextDouble();
        }
        szamolFitness();
    }

    // Kiszámolja és beállítja a fitnesz értéket
    public void szamolFitness() {
        this.fitness = fuggveny.szamol(genom);
    }

    // Mutáció (gauss-i mutáció)
    public void mutal(double lepesmeret) {
        double min = fuggveny.getErtekTerulet()[0];
        double max = fuggveny.getErtekTerulet()[1];

        for (int i = 0; i < genom.length; i++) {
            // Gauss-i eloszlású véletlen szám hozzáadása
            double delta = rnd.nextGaussian() * lepesmeret;
            genom[i] += delta;

            // Értelmezési tartomány ellenőrzése és korlátozása
            if (genom[i] < min) genom[i] = min;
            if (genom[i] > max) genom[i] = max;
        }
        szamolFitness(); // Új fitnesz kiszámítása
    }

    // Getterek és Setterek...
    public double getFitness() { return fitness; }
    public double[] getGenom() { return genom; }
    public void setGenom(double[] genom) { this.genom = genom; }

    @Override
    public int compareTo(Egyed masik) {
        // Minimalizáláshoz: az alacsonyabb fitnesz a jobb (kisebb)
        return Double.compare(this.fitness, masik.fitness);
    }
}