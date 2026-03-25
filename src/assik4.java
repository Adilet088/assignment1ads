import java.util.Scanner;

public class assik4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("b = ");
        int b = in.nextInt();
        System.out.print("n = ");
        int n = in.nextInt();

        System.out.println((int)sumPowers(b, n));
    }

    public static double sumPowers(int b, int n) {
        if (n == 0) {
            return 1;
        }

        return Math.pow(b, n) + sumPowers(b, n - 1);
    }
}
