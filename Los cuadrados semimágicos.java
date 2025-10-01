import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] m = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = sc.nextInt();
  
        int target = 0;
        for (int j = 0; j < n; j++)
            target += m[0][j];

        for (int i = 0; i < n; i++) {
            int fila = 0, col = 0;
            for (int j = 0; j < n; j++) {
                fila += m[i][j];
                col += m[j][i];
            }
            if (fila != target || col != target) {
                System.out.println(0);
                return;
            }
        }

        int diag1 = 0, diag2 = 0;
        for (int i = 0; i < n; i++) {
            diag1 += m[i][i];
            diag2 += m[i][n - 1 - i];
        }

        if (diag1 != target || diag2 != target)
            System.out.println(0);
        else
            System.out.println(1);
    }
}