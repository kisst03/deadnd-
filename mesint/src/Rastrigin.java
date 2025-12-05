public class Rastrigin implements OptimalizaciosFuggveny {
    private final int N = 2;
    private final double A = 10.0;
    private final double MIN = -5.12;
    private final double MAX = 5.12;

    @Override
    public double szamol(double[] x) {
        if (x.length != N) throw new IllegalArgumentException("Helytelen dimenzió.");
        double osszeg = 0.0;
        for (double xi : x) {
            osszeg += (xi * xi - A * Math.cos(2 * Math.PI * xi));
        }
        return A * N + osszeg;
    }

    @Override
    public int getDimenzio() {
        return N;
    }

    @Override
    public double[] getErtekTerulet() {
        return new double[]{MIN, MAX};
    }
}