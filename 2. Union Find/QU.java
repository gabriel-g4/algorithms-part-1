public class QU {
    int[] id;

    QU(int N) {
        // Quick union (union constante)
        id = new int[N];
        for (int i = 0; i < N; i++) {
            id[i] = i;
        }
    }

    void union(int p, int q) {
        id[root(p)] = root(q);
    }

    private int root(int p) {
        while (id[p] != p) p = id[p];
        return p;
    }

    boolean connected(int p, int q) {
        return (root(p) == root(q));
    }
}
