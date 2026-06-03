import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;
import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    private WeightedQuickUnionUF wqu;
    private WeightedQuickUnionUF fullGrid;
    private boolean[] opened;
    private int N;
    private int virtualBottomIndex;
    private int virtualTopIndex;
    private int openSites;

    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("N in the Constructor should be > 0.");
        }
        N = n;
        fullGrid = new WeightedQuickUnionUF((n * n) + 2);
        wqu = new WeightedQuickUnionUF((n * n) + 2);
        opened = new boolean[n * n];
        virtualTopIndex = n * n;
        virtualBottomIndex = (n * n) + 1;
        openSites = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                opened[(i * N) + j] = false;
            }
        }
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        if (row > N || row < 1 || col > N || col < 1) {
            throw new IllegalArgumentException("Rows and cols should be > 0 and <= N");
        }

        int i = row - 1;
        int j = col - 1;

        // System.out.println("Open " + row + ", " + col);


        if (!isOpen(row, col)) {
            opened[(i * N) + j] = true;
            openSites++;

            // System.out.println("I: " + i + ", j: " + j);

            // Up
            if (i != 0) {
                // System.out.println("NOT FIRST ROW");
                // Not first row, connect to up node
                if (isOpen(row - 1, col)) {
                    wqu.union((i * N) + j, ((i - 1) * N) + j);
                    fullGrid.union((i * N) + j, ((i - 1) * N) + j);
                    // System.out.println(wqu.find((i * N) + j));
                    // System.out.println(wqu.find(((N - 1) * i) + j));
                }
            }
            else {
                // System.out.println("FIRST ROW");
                // First row, connect to virtual top node.
                wqu.union(virtualTopIndex, (i * N) + j);
                fullGrid.union(virtualTopIndex, (i * N) + j);
                // System.out.println(wqu.find(virtualTopIndex));
                // System.out.println(wqu.find((i * N) + j));

            }

            // Down
            if (i != N - 1) {
                // System.out.println("NOT LAST ROW");
                // Not last row, connect to down node
                if (isOpen(row + 1, col)) {
                    wqu.union((i * N) + j, ((i + 1) * N) + j);
                    fullGrid.union((i * N) + j, ((i + 1) * N) + j);
                    // System.out.println(wqu.find((i * N) + j));
                    // System.out.println(wqu.find(((i + 1) * N) + j));
                }

            }
            else {
                // System.out.println("LAST ROW");
                // Last row, connect to virtual bottom node.

                wqu.union(virtualBottomIndex, (i * N) + j);

                // System.out.println(wqu.find(virtualBottomIndex));
                // System.out.println(wqu.find((i * N) + j));
            }

            // Left
            if (j != 0) {
                // Not first column
                // System.out.println("NOT FIRST COLUMN");
                if (isOpen(row, col - 1)) {
                    wqu.union((i * N) + j, (i * N) + j - 1);
                    fullGrid.union((i * N) + j, (i * N) + j - 1);

                    // System.out.println(wqu.find((i * N) + j));
                    // System.out.println(wqu.find((i * N) + j - 1));
                }
            }

            // Right
            if (j != N - 1) {
                // Not last column
                // System.out.println("NOT LAST COLUMN");
                if (isOpen(row, col + 1)) {
                    wqu.union((i * N) + j, (i * N) + j + 1);
                    fullGrid.union((i * N) + j, (i * N) + j + 1);
                    // System.out.println(wqu.find((i * N) + j));
                    // System.out.println(wqu.find((i * N) + j + 1));
                }
            }
        }
    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        if (row > N || row < 1 || col > N || col < 1) {
            // System.out.println("row " + row + " col " + col);
            throw new IllegalArgumentException("Rows and cols should be > 0 and <= N");
        }

        int i = row - 1;
        int j = col - 1;

        return opened[(i * N) + j];
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        if (row > N || row < 1 || col > N || col < 1) {
            throw new IllegalArgumentException("Rows and cols should be > 0 and <= N");
        }

        int i = row - 1;
        int j = col - 1;

        return fullGrid.find(virtualTopIndex) == fullGrid.find((i * N) + j);
    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        return openSites;
    }

    // does the system percolate?
    public boolean percolates() {
        return wqu.find(virtualTopIndex) == wqu.find(virtualBottomIndex);
    }

    // test client (optional)
    public static void main(String[] args) {
        int n = 20;
        Percolation p = new Percolation(n);

        while (!p.percolates()) {
            int row = StdRandom.uniformInt(1, n + 1);
            int col = StdRandom.uniformInt(1, n + 1);

            if (!p.isOpen(row, col)) {
                p.open(row, col);
            }


        }

        p.print();


    }

    private void print() {
        // printValues();
        printGraphic();
        System.out.println("OPENSITES: " + openSites);
    }

    // private void printValues() {
    //     for (int i = 0; i < N; i++) {
    //         System.out.println();
    //         for (int j = 0; j < N; j++) {
    //             if (wqu.parent[(i * N) + j] < 10) {
    //                 System.out.print(
    //                         String.valueOf(0) + String.valueOf(
    //                                 wqu.parent[(i * N) + j]) + " ");
    //             }
    //             else {
    //                 System.out.print(wqu.parent[(i * N) + j] + " ");
    //             }
    //
    //         }
    //     }
    //     System.out.println();
    // }

    private void printGraphic() {
        for (int i = 0; i < N; i++) {
            System.out.println();
            for (int j = 0; j < N; j++) {
                if (isFull(i + 1, j + 1)) {
                    System.out.print(2 + "  ");
                }
                else if (isOpen(i + 1, j + 1)) {
                    System.out.print(1 + "  ");
                }
                else {
                    System.out.print(0 + "  ");
                }

            }
        }
        System.out.println();
    }


}
