import java.util.Scanner;

public class Main {
    static final int MOD = 2017;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(fibonacci(n));
    }

    static int fibonacci(int n) {
        if (n == 1 || n == 2) return 1;

        int[][] result = {{1, 0}, {0, 1}};
        int[][] base = {{1, 1}, {1, 0}};

        n -= 2;

        while (n > 0) {
            if ((n & 1) == 1) {
                result = multiply(result, base);
            }
            base = multiply(base, base);
            n >>= 1;
        }

        return (result[0][0] + result[0][1]) % MOD;
    }

    static int[][] multiply(int[][] a, int[][] b) {
        int[][] res = new int[2][2];
        res[0][0] = (a[0][0] * b[0][0] + a[0][1] * b[1][0]) % MOD;
        res[0][1] = (a[0][0] * b[0][1] + a[0][1] * b[1][1]) % MOD;
        res[1][0] = (a[1][0] * b[0][0] + a[1][1] * b[1][0]) % MOD;
        res[1][1] = (a[1][0] * b[0][1] + a[1][1] * b[1][1]) % MOD;
        return res;
    }
}