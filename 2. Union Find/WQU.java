public class WQU {
    int[] id;
    int[] sz;

    WQU(int N) {
        // Weighted Quick Union (Union constante, find cerca a lineal)
        // En realidad es WQUPC, esta comprimida por la linea 35.
        // No es lineal, que de hecho es imposible, pero en práctica es casi lineal.
        id = new int[N];
        sz = new int[N];
        for (int i = 0; i < N; i++) {
            id[i] = i;
            sz[i] = 1;
        }
    }

    void union(int p, int q) {
        int rootP = root(p);
        int rootQ = root(q);

        if (rootP == rootQ) return;

        if (sz[rootP] > sz[rootQ]) {
            id[rootP] = rootQ;
            sz[rootQ] += sz[rootP];
        }
        else {
            id[rootQ] = rootP;
            sz[rootP] += sz[rootQ];
        }

    }

    private int root(int p) {
        while (id[p] != p) {
            id[p] = id[id[p]];
            p = id[p];
        }
        return p;
    }

    boolean connected(int p, int q) {
        return (root(p) == root(q));
    }
}
