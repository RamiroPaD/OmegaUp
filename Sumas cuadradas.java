import java.util.Scanner;

public class Main {
    static int[][][] memo;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int maxBase = (int)Math.sqrt(n) + 1;

        memo = new int[n + 1][k + 1][maxBase + 1];

        for (int i = 0; i <= n; i++)
            for (int j = 0; j <= k; j++)
                for (int l = 0; l <= maxBase; l++)
                    memo[i][j][l] = -1;

        System.out.println(contarFormas(n, k, 1));
    }

    static int contarFormas(int restante, int k, int inicio) {
        if (k == 0) return restante == 0 ? 1 : 0;
        if (restante <= 0) return 0;
        if (memo[restante][k][inicio] != -1) return memo[restante][k][inicio];

        int formas = 0;
        for (int i = inicio; i * i <= restante; i++) {
            formas += contarFormas(restante - i * i, k - 1, i);
        }

        memo[restante][k][inicio] = formas;
        return formas;
    }
}