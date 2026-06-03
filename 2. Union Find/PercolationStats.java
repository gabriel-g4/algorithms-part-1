import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;
// import edu.princeton.cs.algs4.Stopwatch;

public class PercolationStats {

    private double[] stats;

    // perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {

        if (n <= 0 || trials <= 0) {
            throw new IllegalArgumentException("N and Trials should be greater than 0.");
        }


        stats = new double[trials];
        double threshold;


        for (int i = 0; i < trials; i++) {

            Percolation p = new Percolation(n);
            int row;
            int col;

            while (!p.percolates()) {
                row = StdRandom.uniformInt(1, n + 1);
                col = StdRandom.uniformInt(1, n + 1);

                if (!p.isOpen(row, col)) {
                    p.open(row, col);
                }
            }

            threshold = (double) p.numberOfOpenSites() / (n * n);


            stats[i] = threshold;
        }


    }

    // sample mean of percolation threshold
    public double mean() {
        return StdStats.mean(stats);
    }

    // sample standard deviation of percolation threshold
    public double stddev() {
        return StdStats.stddev(stats);
    }

    // low endpoint of 95% confidence interval
    public double confidenceLo() {
        // alpha = 1 - (Confidence / 100) = 1 - (95 /100) = 1 - 0.95
        // z = alpha / 2  = 0.05 / 2 = 0.025
        // Search z-score in table.
        double zScore = 1.96;
        double marginError = stddev() / Math.sqrt(stats.length) * zScore;

        return mean() - marginError;
    }

    // high endpoint of 95% confidence interval
    public double confidenceHi() {
        // alpha = 1 - (Confidence / 100) = 1 - (95 /100) = 1 - 0.95
        // z = alpha / 2  = 0.05 / 2 = 0.025
        // Search z-score in table.
        double zScore = 1.96;
        double marginError = stddev() / Math.sqrt(stats.length) * zScore;

        return mean() + marginError;
    }

    // test client (see below)
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        int trials = Integer.parseInt(args[1]);

        // Stopwatch stopwatch = new Stopwatch();
        PercolationStats pStats = new PercolationStats(n, trials);


        System.out.println("mean = " + pStats.mean());
        System.out.println("stddev = " + pStats.stddev());
        System.out.println(
                "95% confidence interval = [" + pStats.confidenceLo() + ", " + pStats.confidenceHi()
                        + "]");

        // double time = stopwatch.elapsedTime();
        // System.out.println("time " + time);

        // Time comparison

        // QuickFindUF
        // n: 100 trials: 100 - TIME: 5.057 seconds
        // n: 200 trials: 100 - TIME: 85.683 seconds
        // n: 100 trials: 200 - TIME: 9.963 seconds

        // TIME(seconds) = n^4 * trials

        // WeightedQuickUnionUF
        // n: 100 trials: 100 - TIME: 0.339 seconds
        // n: 200 trials: 100 - TIME: 0.678 seconds
        // n: 100 trials: 200 - TIME: 0.399 seconds

        // TIME(seconds) = n^2 * sqrt(trials)
    }

}
