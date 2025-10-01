import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        int d1_0 = matriz[0][0];
        int d1_1 = matriz[1][1];
        int d1_2 = matriz[2][2];

        int d2_0 = matriz[0][2];
        int d2_1 = matriz[1][1];
        int d2_2 = matriz[2][0];

        if (d1_0 == d2_0 && d1_1 == d2_1 && d1_2 == d2_2) {
            System.out.println("Tesoro encontrado");
        } else {
            System.out.println("Sigue buscando");
        }

        sc.close();
    }
}