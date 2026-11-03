package dev.taipt.manager.stats;

/**
 * Fewer points for a chart narrower than its data (docs/design/stats-dashboard.md 5.3): consecutive points are merged
 * into at most max groups, each the weighted mean of its values at the time of its first point. A NaN (no data in the
 * bucket) carries no weight; a group of NaN only stays NaN, so a gap in play stays a gap. Pure.
 */
public final class Downsample {
    private Downsample() {
    }

    /**
     * @param x times, ascending
     * @param y values (NaN for none)
     * @param w weights (in-game ms of the bucket), null for equal weights
     * @return {x, y} of at most max points (the input when it already fits)
     */
    public static double[][] mean(double[] x, double[] y, double[] w, int max) {
        int n = x.length;
        if (max < 1 || n <= max) return new double[][] {x.clone(), y.clone()};
        double[] ox = new double[max];
        double[] oy = new double[max];
        for (int g = 0; g < max; g++) {
            int from = (int) ((long) g * n / max);
            int to = (int) ((long) (g + 1) * n / max);
            double sw = 0;
            double sy = 0;
            for (int i = from; i < to; i++) {
                if (Double.isNaN(y[i])) continue;
                double wi = w != null ? w[i] : 1;
                sw += wi;
                sy += y[i] * wi;
            }
            ox[g] = x[from];
            oy[g] = sw > 0 ? sy / sw : Double.NaN;
        }
        return new double[][] {ox, oy};
    }
}
