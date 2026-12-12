public class fibonachi {
    public static int fibo(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        int fibonm1 = fibo(n - 1);
        int fibonm2 = fibo(n - 2);
        int fibon = fibonm1 + fibonm2;
        return fibon;
    }

    public static void main(String[] args) {
        System.out.println(fibo(10));
    }
}
