public class QF {
    int[] id;

    QF(int N) {
        // Quick find (find es constante)
        id = new int[N];

        for (int i = 0; i < N; i++) {
            id[i] = i;
        }

        for (int e : id) {
            System.out.print(e);
        }
    }

    int find(int p) {
        return id[p];
    }

    boolean connected(int p, int q) {
        return (id[p] == id[q]);
    }

    void union(int p, int q) {
        int idP = id[p];
        int idQ = id[q];

        if (idP == idQ) return;

        for (int i = 0; i < id.length; i++) {
            if (id[i] == idQ) {
                id[i] = idP;
            }
        }

        for (int e : id) {
            System.out.print(e);

        }
        System.out.println();
    }

    int count() {
        return id.length;
    }
}
