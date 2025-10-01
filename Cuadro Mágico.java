import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                m[i][j] = sc.nextInt();

        for (int i = 0; i < 3; i++) {
            int fila = m[i][0] + m[i][1] + m[i][2];
            int col = m[0][i] + m[1][i] + m[2][i];
            if (fila != 15 || col != 15) {
                System.out.println("NO");
                return;
            }
        }

        int diag1 = m[0][0] + m[1][1] + m[2][2];
        int diag2 = m[0][2] + m[1][1] + m[2][0];
        if (diag1 != 15 || diag2 != 15) {
            System.out.println("NO");
        } else {
            System.out.println("SI");
        }
    }
}