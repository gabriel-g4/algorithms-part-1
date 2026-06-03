// Union-find with specific canonical element. Add a method find()
// to the union-find data type so that find(i) returns the largest element in the connected component containing i.
// The operations, union(), connected(), and find() should all take logarithmic time or better.
// For example, if one of the connected components is {1,2,6,9} find() method should return 9
// for each of the four elements in the connected components.

public class Greatest {
    int[] id;
    int[] sz;
    int[] greatest;

    Greatest(int N) {

        id = new int[N];
        sz = new int[N];
        greatest = new int[N];

        for (int i = 0; i < N; i++) {
            id[i] = i;
            sz[i] = 1;
            greatest[i] = i;
        }
    }

    int find(int i) {
        return greatest[root(i)];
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

        if (greatest[rootQ] > greatest[rootP]) {
            greatest[rootP] = greatest[rootQ];
        }
        else {
            greatest[rootQ] = greatest[rootP];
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
