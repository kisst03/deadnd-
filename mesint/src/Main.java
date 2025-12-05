import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Main {

    // Fő metódus a teljes futtatáshoz és kiíráshoz
    public static void main(String[] args) {

        List<FutasEredmeny> osszesEredmeny = futtatasEsAdatgyujtes();

        System.out.println("\n*** Összes futtatás befejeződött. Adatok kiírása fájlba... ***\n");

        // Fájlok kiírása
        try {
            exportOsszesitettEredmenyek(osszesEredmeny, "genetikus_algoritmus_osszesitett_eredmenyek.csv");
            System.out.println("-> Összesített eredmények sikeresen kiírva a 'genetikus_algoritmus_osszesitett_eredmenyek.csv' fájlba.");

            exportUtolsóGenerációAdatai(osszesEredmeny, "genetikus_algoritmus_utolso_generacio_adatai.csv");
            System.out.println("-> Utolsó generáció adatai sikeresen kiírva a 'genetikus_algoritmus_utolso_generacio_adatai.csv' fájlba.");

        } catch (IOException e) {
            System.err.println("Hiba történt a fájlba írás során: " + e.getMessage());
        }
    }

    // --- 1. Összesített eredmények exportálása (Változatlan a legutóbbi kéréshez képest) ---
    private static void exportOsszesitettEredmenyek(List<FutasEredmeny> eredmenyek, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {

            // CSV Fejléc (hozzáadva a PopulacioMeret)
            writer.println("Fuggveny;GeneracioSzam;PopulacioMeret;RangsorolasTipus;Lepesmeret;Elitizmus;VegsoLegjobbFitness;FutasiIdoMs;LegjobbGenom");

            for (FutasEredmeny eredmeny : eredmenyek) {

                String genomString = formatGenomCsv(eredmeny.getLegjobbGenom());

                // Adatsor
                String line = String.format("%s;%d;%d;%s;%.2f;%b;%.10f;%d;\"%s\"",
                        eredmeny.getFuggvenyNev(),
                        eredmeny.getGeneracioSzam(),
                        eredmeny.getPopulacioMeret(),
                        eredmeny.getRangsorolasTipus(),
                        eredmeny.getLepesmeret(),
                        eredmeny.isElitizmus(),
                        eredmeny.getVegsoLegjobbFitness(),
                        eredmeny.getFutasiIdoMs(),
                        genomString);
                writer.println(line);
            }
        }
    }

    // --- 2. Utolsó Generáció Adatainak Exportálása (Konvergencia adatok helyett) ---
    private static void exportUtolsóGenerációAdatai(List<FutasEredmeny> eredmenyek, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {

            // CSV Fejléc
            writer.println("FutasAzonosito;Fuggveny;GeneracioSzam;PopulacioMeret;RangsorolasTipus;Lepesmeret;Elitizmus;GeneracioIndex;LegjobbFitness;LegrosszabbFitness;AtlagFitness;Szoras");

            int futasIndex = 0;
            for (FutasEredmeny eredmeny : eredmenyek) {

                // Megkeressük az utolsó generáció statisztikáját
                List<GenStat> statisztikak = eredmeny.getStatisztikak();
                // A lista 0-tól a GeneracioSzam-ig tartalmaz elemeket, tehát az utolsó index: lista.méret - 1
                GenStat utolsoStat = statisztikak.get(statisztikak.size() - 1);

                // A paramétereket minden sorhoz hozzáadjuk
                String futasParam = String.format("%d;%s;%d;%d;%s;%.2f;%b",
                        futasIndex,
                        eredmeny.getFuggvenyNev(),
                        eredmeny.getGeneracioSzam(),
                        eredmeny.getPopulacioMeret(),
                        eredmeny.getRangsorolasTipus(),
                        eredmeny.getLepesmeret(),
                        eredmeny.isElitizmus());

                // CSAK AZ UTOLSÓ GENERÁCIÓ STATISZTIKÁJA KERÜL KIÍRÁSRA
                String line = String.format("%s;%d;%.10f;%.10f;%.10f;%.10f",
                        futasParam,
                        utolsoStat.getGeneracioIndex(),
                        utolsoStat.getLegjobbFitness(),
                        utolsoStat.getLegrosszabbFitness(),
                        utolsoStat.getAtlagFitness(),
                        utolsoStat.getSzoras());
                writer.println(line);

                futasIndex++;
            }
        }
    }

    // Segédmetódus a genóm vesszővel elválasztott stringgé alakításához
    private static String formatGenomCsv(double[] genom) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < genom.length; i++) {
            sb.append(String.format("%.6f", genom[i]));
            if (i < genom.length - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    // Segédmetódus a futtatási logika egyszerűség kedvéért
    private static List<FutasEredmeny> futtatasEsAdatgyujtes() {
        // ... (A futtatási logika a korábbi változatból) ...
        List<FutasEredmeny> osszesEredmeny = new ArrayList<>();

        // Paraméterek definiálása a teljes futtatáshoz
        OptimalizaciosFuggveny[] fuggvenyek = new OptimalizaciosFuggveny[]{new Rastrigin(), new Booth(), new Levi()};

        int[] generacioSzamok = {5, 10, 20, 50, 100};
        String[] rangsorolasTipusok = {
                GenetikusAlgoritmus.RANGSOR_RELATIV,
                GenetikusAlgoritmus.RANGSOR_RANG,
                GenetikusAlgoritmus.RANGSOR_DIVERZITAS,
                GenetikusAlgoritmus.RANGSOR_FITNESS_RANG
        };
        double[] lepesmeretek = {0.1, 0.2, 0.5, 1.0, 1.5, 2.0};
        int[] populacioMeretek = {5, 10, 20, 50, 100};
        boolean[] elitizmusVizsgalat = {false, true};

        // TELJES FUTTATÁSI LOGIKA
        for (OptimalizaciosFuggveny fuggveny : fuggvenyek) {
            for (int gen : generacioSzamok) {
                for (String rangsor : rangsorolasTipusok) {
                    for (double lepes : lepesmeretek) {
                        for (boolean elit : elitizmusVizsgalat) {
                            for (int popMeret : populacioMeretek) { // Populációméret ciklus

                                GenetikusAlgoritmus ga = new GenetikusAlgoritmus(fuggveny, popMeret);

                                FutasEredmeny eredmeny = ga.futtat(gen, rangsor, lepes, elit);
                                osszesEredmeny.add(eredmeny);
                            }
                        }
                    }
                }
            }
        }
        return osszesEredmeny;
    }
}