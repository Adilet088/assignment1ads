import java.util.Scanner;

public class assik8 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();

        generate(0, n, k, new int[n]);
    }

    public static void generate(int index, int n, int k, int[] seq) {
        if (index == n) {
            printArray(seq);
            return;
        }

        for (int i = 1; i <= k; i++) {
            seq[index] = i;
            generate(index + 1, n, k, seq);
        }
    }
    public static void printArray(int[] seq) {
        for (int x : seq) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
