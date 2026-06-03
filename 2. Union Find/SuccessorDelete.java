// Question 3
// Successor with delete. Given a set of n integers S={0,1,...,n−1} and a sequence of requests of the following form:
//
// Remove x from S
//
// Find the successor of x: the smallest y in S such that y≥x.
//
// design a data type so that all operations (except construction)  take logarithmic time or better in the worst case.

public class SuccessorDelete {
    int[] id;

    SuccessorDelete(int N) {
        id = new int[N];

        for (int i = 0; i < N; i++) {
            id[i] = i;
        }
        print();
    }

    public void remove(int x) {
        if (x == id.length - 1) {
            union(x, 0);
        }
        else {
            union(x, x + 1);
        }

        print();
    }

    void union(int p, int q) {
        int rootP = root(p);
        int rootQ = root(q);

        if (rootP == rootQ) return;

        id[rootP] = rootQ;


    }

    private int root(int p) {
        while (id[p] != p) {
            id[p] = id[id[p]];
            p = id[p];
        }
        return p;
    }

    int findSuccessor(int x) {
        int found;
        if (id[x] == x) {
            found = x;
        }
        else {
            found = root(x);
        }

        if (found < x) {
            found = -1;
        }
        
        return found;
    }

    void print() {
        System.out.println();
        for (int i = 0; i < id.length; i++) {
            System.out.println("id " + i + " val " + id[i]);
        }
    }


}
