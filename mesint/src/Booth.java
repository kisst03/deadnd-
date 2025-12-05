public class Booth implements OptimalizaciosFuggveny {
    private final int N = 2;
    private final double MIN = -10.0;
    private final double MAX = 10.0;

    @Override
    public double szamol(double[] x) {
        if (x.length != N) throw new IllegalArgumentException("Helytelen dimenzió.");
        double x_val = x[0];
        double y_val = x[1];

        return Math.pow(x_val + 2 * y_val - 7, 2) + Math.pow(2 * x_val + y_val - 5, 2);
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