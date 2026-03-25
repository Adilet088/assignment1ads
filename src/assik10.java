public class assik10 {
    public static void main(String[] args) {
        for (int i = 0; i <= 9; i++) {
            printResult(i);
        }
        System.out.println("-----------------------");
        for (int i = 10; i <= 32; i += 2) {
            printResult(i);
        }
    }
    public static void printResult(int n) {
        if (isPowerOfTwo(n)) {
            System.out.println(n + " is a power of two");
        } else {
            System.out.println(n + " is not a power of two");
        }
    }
    public static boolean isPowerOfTwo(int n) {
        if (n == 1) return true;
        if (n <= 0 || n % 2 != 0) return false;
        return isPowerOfTwo(n / 2);
    }
}
