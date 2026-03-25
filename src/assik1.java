import java.util.Scanner;
public class assik1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("");
        int n = in.nextInt();

        System.out.println("Natizhe: " + sumOfSquares(n));
    }

    public static int sumOfSquares(int n) {
        if (n <= 1) {
            return 1;
        }
        return (n * n) + sumOfSquares(n - 1);
    }
}