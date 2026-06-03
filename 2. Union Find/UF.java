import java.util.ArrayList;

public class UF {
    // Union find con listas
    ArrayList<ArrayList> components = new ArrayList<ArrayList>();
    int N;

    UF(int N) {
        // initialize union-find data structure with N objects (0 to N-1)
        this.N = N;

        for (int i = 0; i < N; i++) {
            ArrayList<Integer> component = new ArrayList<Integer>();
            component.add(i);
            components.add(component);
            System.out.println(components);
        }

    }

    void union(int p, int q) {
        // add connection between p and q
        int indexP = find(p);
        int indexQ = find(q);

        if (indexP == indexQ) return;

        int qSize = components.get(indexQ).size();
        for (int i = 0; i < qSize; i++) {
            components.get(indexP).add(components.get(indexQ).get(i));
        }

        components.remove(indexQ);
        System.out.println(components);


    }

    boolean connected(int p, int q) {
        // are p and q in the same component?
        return (find(p) == find(q));
    }

    int find(int p) {
        for (int i = 0; i < components.size(); i++) {
            for (int j = 0; j < components.get(i).size(); j++) {
                if ((int) components.get(i).get(j) == p) {
                    return i;
                }
            }
        }

        return 1;
    }

    int count() {
        // number of components
        return components.size();
    }
}
