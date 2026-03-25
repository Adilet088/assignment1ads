import java.util.Scanner;

public class assik7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[][] matrix = new int[n][n];
            fillSpiral(matrix, 0, 0, n, 1);
            printMatrix(matrix, 0, 0, n);
        }
    }

    public static void fillSpiral(int[][] mat, int row, int col, int size, int num) {
        if (size <= 0) return;
        if (size == 1) {
            mat[row][col] = num;
            return;
        }

        for (int i = 0; i < size - 1; i++) mat[row][col + i] = num++;
        for (int i = 0; i < size - 1; i++) mat[row + i][col + size - 1] = num++;
        for (int i = 0; i < size - 1; i++) mat[row + size - 1][col + size - 1 - i] = num++;
        for (int i = 0; i < size - 1; i++) mat[row + size - 1 - i][col] = num++;

        fillSpiral(mat, row + 1, col + 1, size - 2, num);
    }

    public static void printMatrix(int[][] mat, int r, int c, int n) {
        if (r == n) return;
        System.out.print(mat[r][c] + "\t");
        if (c == n - 1) {
            System.out.println();
            printMatrix(mat, r + 1, 0, n);
        } else {
            printMatrix(mat, r, c + 1, n);
        }
    }
}
