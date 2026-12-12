public class naturalno {
    public static int natural(int n) {
        if (n == 1) {
            return 1;
        }
        int fucnm1 = natural(n - 1);
        int fucn = n + fucnm1;
        return fucn;
    }

    public static void main(String[] args) {
        System.out.println(natural(5));
    }
}
