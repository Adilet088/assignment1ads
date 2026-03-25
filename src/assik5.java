import java.util.Scanner;

public class assik5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (in.hasNextInt()) {
            int n = in.nextInt();
            reverseNumbers(n, in);
        }
    }
    public static void reverseNumbers(int n, Scanner in) {
        if (n <= 0) return;
        int b = in.nextInt();
        reverseNumbers(n - 1, in);
        System.out.print(b + " ");
    }
}
