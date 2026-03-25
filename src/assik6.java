import java.util.Scanner;

public class assik6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (in.hasNextInt()) {
            int n = in.nextInt();
            reverseStrings(n, in);
        }
    }
    public static void reverseStrings(int n, Scanner in) {
        if (n <= 0) return;
        String word = in.next();
        char[] charArray = word.toCharArray();
        reverseStrings(n - 1, in);
        System.out.println(new String(charArray));
    }
}
