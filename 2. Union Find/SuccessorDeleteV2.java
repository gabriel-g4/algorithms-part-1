// Question 3
// Successor with delete. Given a set of n integers S={0,1,...,n−1} and a sequence of requests of the following form:
//
// Remove x from S
//
// Find the successor of x: the smallest y in S such that y≥x.
//
// design a data type so that all operations (except construction)  take logarithmic time or better in the worst case.

// Second attempt: using a 'greatest' array and log N find method.

public class SuccessorDeleteV2 {
    int[] id;
    int[] sz;
    int[] greatest;

    public SuccessorDeleteV2(int N) {
        id = new int[N];
        sz = new int[N];
        greatest = new int[N];
        for (int i = 0; i < N; i++) {
            id[i] = i;
            greatest[i] = i;
            sz[i] = 1;
        }
    }

    void remove(int x) {

        if (x == id.length - 1) {
            if (root(x) != root(0)) {
                greatest[root(x)] = greatest[root(0)];
                sz[root(0)] += sz[root(x)];
                id[root(x)] = root(0);
            }
        }
        else {
            union(x, x + 1);
        }


        print();
    }

    int findSuccessor(int x) {

        int successor = greatest[root(x)];

        if (successor < x) {
            successor = -1;
        }

        if (sz[x] == id.length) {
            successor = -1;
        }

        return successor;
    }

    void union(int p, int q) {
        int rootP = root(p);
        int rootQ = root(q);

        if (rootP == rootQ) {
            return;
        }

        if (sz[rootP] > sz[rootQ]) {
            id[rootQ] = rootP;
            sz[rootP] += sz[rootQ];
        }
        else {
            id[rootP] = rootQ;
            sz[rootQ] += sz[rootP];
        }

        if (greatest[rootP] > greatest[rootQ]) {
            greatest[rootQ] = greatest[rootP];
        }
        else {
            greatest[rootP] = greatest[rootQ];
        }
    }

    int root(int p) {
        while (id[p] != p) {
            id[p] = id[id[p]];
            p = id[p];
        }

        return p;
    }

    void print() {
        System.out.println();
        for (int i = 0; i < id.length; i++) {
            System.out.println(
                    "i " + i + " id " + id[i] + " sz " + sz[i] + " greatest " + greatest[i]);
        }
    }


}
