import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class GenetikusAlgoritmus {
    // Statikus konstansok a túlélési rangsoroláshoz
    public static final String RANGSOR_RELATIV = "relativ";
    public static final String RANGSOR_RANG = "rang";
    public static final String RANGSOR_DIVERZITAS = "diverzitas";
    public static final String RANGSOR_FITNESS_RANG = "fitness_rang";

    private OptimalizaciosFuggveny fuggveny;
    private int populacioMeret; // Nincs fixen beállítva, a konstruktor adja meg
    private double keresztezesiValoszinuseg = 0.8;
    private double mutaciosValoszinuseg = 0.1;

    private Random rnd = new Random();

    // Módosított Konstruktor: most már fogadja a populáció méretét
    public GenetikusAlgoritmus(OptimalizaciosFuggveny fuggveny, int popMeret) {
        this.fuggveny = fuggveny;
        this.populacioMeret = popMeret;
    }

    private List<Egyed> inicializalPopulacio() {
        List<Egyed> populacio = new ArrayList<>();
        for (int i = 0; i < populacioMeret; i++) {
            Egyed egyed = new Egyed(fuggveny);
            egyed.inicializal();
            populacio.add(egyed);
        }
        return populacio;
    }

    private GenStat szamolStatisztika(int gen, List<Egyed> populacio) {
        double osszeg = 0.0;
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;

        for (Egyed egyed : populacio) {
            double fitness = egyed.getFitness();
            osszeg += fitness;
            if (fitness < min) min = fitness;
            if (fitness > max) max = fitness;
        }

        double atlag = osszeg / populacio.size();

        // Szórás kiszámítása
        double negyzetesEltérésOsszeg = 0.0;
        for (Egyed egyed : populacio) {
            negyzetesEltérésOsszeg += Math.pow(egyed.getFitness() - atlag, 2);
        }
        double szoras = Math.sqrt(negyzetesEltérésOsszeg / populacio.size());

        return new GenStat(gen, min, max, atlag, szoras);
    }

    private Egyed szelektal(List<Egyed> populacio, String rangsorolasTipus) {

        List<Double> rangsulyok = new ArrayList<>();
        double teljesSuly = 0.0;

        Collections.sort(populacio);

        switch (rangsorolasTipus) {
            case RANGSOR_RELATIV:
                double minFitness = populacio.get(0).getFitness();
                for (Egyed egyed : populacio) {
                    double suly = 1.0 / (1.0 + (egyed.getFitness() - minFitness));
                    rangsulyok.add(suly);
                    teljesSuly += suly;
                }
                break;
            case RANGSOR_RANG:
            case RANGSOR_FITNESS_RANG:
                for (int i = 0; i < populacioMeret; i++) {
                    double suly = populacioMeret - i;
                    rangsulyok.add(suly);
                    teljesSuly += suly;
                }
                break;
            case RANGSOR_DIVERZITAS:
                for (int i = 0; i < populacioMeret; i++) {
                    double suly = 1.0;
                    rangsulyok.add(suly);
                    teljesSuly += suly;
                }
                break;
            default:
                throw new IllegalArgumentException("Ismeretlen rangsorolási típus: " + rangsorolasTipus);
        }

        double rulettKerek = rnd.nextDouble() * teljesSuly;
        double kumulaltSuly = 0.0;
        for (int i = 0; i < populacioMeret; i++) {
            kumulaltSuly += rangsulyok.get(i);
            if (kumulaltSuly >= rulettKerek) {
                return populacio.get(i);
            }
        }

        return populacio.get(populacioMeret - 1);
    }

    private Egyed[] keresztezes(Egyed szulo1, Egyed szulo2) {
        int dimenzio = fuggveny.getDimenzio();
        int vagasiPont = rnd.nextInt(dimenzio);

        double[] gen1 = szulo1.getGenom();
        double[] gen2 = szulo2.getGenom();
        double[] gyermekGenom1 = new double[dimenzio];
        double[] gyermekGenom2 = new double[dimenzio];

        for (int i = 0; i < dimenzio; i++) {
            if (i < vagasiPont) {
                gyermekGenom1[i] = gen1[i];
                gyermekGenom2[i] = gen2[i];
            } else {
                gyermekGenom1[i] = gen2[i];
                gyermekGenom2[i] = gen1[i];
            }
        }

        Egyed gyermek1 = new Egyed(fuggveny);
        gyermek1.setGenom(gyermekGenom1);
        Egyed gyermek2 = new Egyed(fuggveny);
        gyermek2.setGenom(gyermekGenom2);

        return new Egyed[]{gyermek1, gyermek2};
    }

    public FutasEredmeny futtat(int generacioSzam, String rangsorolasTipus,
                                double lepesmeret, boolean elitizmus) {

        List<GenStat> generaciosStatisztikak = new ArrayList<>();

        long startIdo = System.currentTimeMillis();

        List<Egyed> populacio = inicializalPopulacio();
        Egyed legjobbEgyed = Collections.min(populacio);

        generaciosStatisztikak.add(szamolStatisztika(0, populacio));

        for (int gen = 1; gen <= generacioSzam; gen++) {
            List<Egyed> ujPopulacio = new ArrayList<>();

            if (elitizmus) {
                ujPopulacio.add(new Egyed(legjobbEgyed));
            }

            while (ujPopulacio.size() < populacioMeret) {

                Egyed szulo1 = szelektal(populacio, rangsorolasTipus);
                Egyed szulo2 = szelektal(populacio, rangsorolasTipus);

                Egyed gyermek1 = szulo1;
                Egyed gyermek2 = szulo2;

                if (rnd.nextDouble() < keresztezesiValoszinuseg) {
                    Egyed[] gyerekek = keresztezes(szulo1, szulo2);
                    gyermek1 = gyerekek[0];
                    gyermek2 = gyerekek[1];
                }

                if (rnd.nextDouble() < mutaciosValoszinuseg) {
                    gyermek1.mutal(lepesmeret);
                }
                if (ujPopulacio.size() < populacioMeret && rnd.nextDouble() < mutaciosValoszinuseg) {
                    gyermek2.mutal(lepesmeret);
                }

                gyermek1.szamolFitness();
                ujPopulacio.add(gyermek1);

                if (ujPopulacio.size() < populacioMeret) {
                    gyermek2.szamolFitness();
                    ujPopulacio.add(gyermek2);
                }
            }

            populacio = ujPopulacio;

            Egyed aktualisLegjobb = Collections.min(populacio);
            if (aktualisLegjobb.getFitness() < legjobbEgyed.getFitness()) {
                legjobbEgyed = aktualisLegjobb;
            }

            generaciosStatisztikak.add(szamolStatisztika(gen, populacio));
        }

        long vegeIdo = System.currentTimeMillis();
        long futasiIdoMs = vegeIdo - startIdo;

        // Visszaadja a FutasEredmeny objektumot, beillesztve a populáció méretét
        return new FutasEredmeny(
                fuggveny.getClass().getSimpleName(),
                generacioSzam,
                populacioMeret, // Új paraméter a konstruktornak
                rangsorolasTipus,
                lepesmeret,
                elitizmus,
                legjobbEgyed.getFitness(),
                futasiIdoMs,
                generaciosStatisztikak,
                legjobbEgyed.getGenom()
        );
    }
}