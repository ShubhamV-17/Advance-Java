public class FACTORIAL {
    public static int factor(int n) {
        if (n == 0) {
            return 1;
        }
        int factnm1 = factor(n - 1);
        int factn = n * factnm1;
        return factn;
    }

    public static void main(String[] args) {
        System.out.println(factor(5));

    }
}
