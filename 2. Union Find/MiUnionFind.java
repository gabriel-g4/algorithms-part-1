import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdIn;

public class MiUnionFind {
    public static void main(String[] args) {
        int N = StdIn.readInt();
        System.out.println(N);
        // UF uf = new UF(N);
        // QF uf = new QF(N);
        // SocialConnection uf = new SocialConnection(N);
        Greatest uf = new Greatest(N);
        while (!StdIn.isEmpty()) {
            int p = StdIn.readInt();
            int q = StdIn.readInt();
            if (!uf.connected(p, q)) {
                uf.union(p, q);
                StdOut.println(p + " " + q);
            }
        }

        for (int i = 0; i < N; i++) {
            StdOut.println("greatest in: " + i + " " + uf.find(i));
        }
    }
}
