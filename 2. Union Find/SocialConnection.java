// Social network connectivity. Given a social network containing n members
// and a log file containing m timestamps at which times pairs of members formed
// friendships, design an algorithm to determine the earliest time at which all
// members are connected (i.e., every member is a friend of a friend of a friend ... of a friend).
// Assume that the log file is sorted by timestamp and that friendship is an equivalence relation.
// The running time of your algorithm should be m log n or better and use extra space proportional to n.

public class SocialConnection {
    int[] id;
    int[] sz;

    SocialConnection(int N) {

        id = new int[N];
        sz = new int[N];
        for (int i = 0; i < N; i++) {
            id[i] = i;
            sz[i] = 1;
        }
    }


    void union(int p, int q, int t) {
        int rootP = root(p);
        int rootQ = root(q);

        if (rootP == rootQ) return;

        if (sz[rootP] > sz[rootQ]) {
            id[rootP] = rootQ;
            sz[rootQ] += sz[rootP];
            if (sz[rootQ] == id.length) {
                System.out.println("Earliest time! " + t + " seconds!");
            }
        }
        else {
            id[rootQ] = rootP;
            sz[rootP] += sz[rootQ];
            if (sz[rootP] == id.length) {
                System.out.println("Earliest time! " + t + " seconds!");
            }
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
