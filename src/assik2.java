import java.util.Scanner;
public class assik2 {
    public static void main(String[] args) {
        run();
    }
    public static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("massive :");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(sum(arr, n));
    }
    public static int sum(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sum(arr, n - 1);
    }
}