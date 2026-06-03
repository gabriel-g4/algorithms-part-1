public class SuccessorMain {
    public static void main(String[] args) {
        int n = 10;
        SuccessorDeleteV2 su = new SuccessorDeleteV2(n);

        su.remove(4);
        su.remove(1);
        su.remove(2);
        // su.remove(5);
        // su.remove(8);
        // su.remove(7);
        // su.remove(3);
        // su.remove(6);
        su.remove(0);
        su.remove(9);

        int found;
        for (int i = 0; i < n; i++) {
            found = su.findSuccessor(i);
            if (found != -1) {
                System.out.println("Succesor of " + i + " : " + found);
            }
            else {
                System.out.println("No successor found in S.");
            }
        }


        su.print();

    }
}
