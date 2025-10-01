import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int factN = 1, factK = 1;

        for (int i = 2; i <= n; i++) factN *= i;
        for (int i = 2; i <= k; i++) factK *= i;

        System.out.println(factN / factK);
    }
}