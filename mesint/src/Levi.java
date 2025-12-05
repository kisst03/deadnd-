public class Levi implements OptimalizaciosFuggveny {
    private final int N = 2;
    private final double MIN = -10.0;
    private final double MAX = 10.0;

    @Override
    public double szamol(double[] x) {
        if (x.length != N) throw new IllegalArgumentException("Helytelen dimenzió.");
        double x_val = x[0];
        double y_val = x[1];

        double szin3pix = Math.sin(3 * Math.PI * x_val);
        double szin3piy = Math.sin(3 * Math.PI * y_val);
        double szin2piy = Math.sin(2 * Math.PI * y_val);

        double tag1 = Math.pow(szin3pix, 2);
        double tag2 = Math.pow(x_val - 1, 2) * (1 + Math.pow(szin3piy, 2));
        double tag3 = Math.pow(y_val - 1, 2) * (1 + Math.pow(szin2piy, 2));

        return tag1 + tag2 + tag3;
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