public class freinds {
    public static int friendspairing(int n) {

        // base case
        if (n == 1 || n == 2) {
            return n;
        }
        // choices
        int fnm1 = friendspairing(n - 1);
        // pair
        int fnm2 = friendspairing(n - 2);
        int pairways = (n - 1) * fnm2;
        // total ways
        int totalways = fnm1 + pairways;
        return totalways;
    }

    public static void main(String[] args) {
        System.out.println(friendspairing(3));
    }
}
