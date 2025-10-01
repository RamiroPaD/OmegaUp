import java.util.*;

public class Main {
    public static void procesar(int[] arr, int inicio, int fin) {
        int n = fin - inicio + 1;
        if (n <= 1) return;

        if (arr[inicio] % 2 == 0) {
            Arrays.sort(arr, inicio, fin);
            procesar(arr, inicio, fin - 1);
        }

        if (arr[fin] % 2 == 0) {
  
            for (int i = inicio + 1, j = fin; i < j; i++, j--) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
            procesar(arr, inicio + 1, fin);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }

        procesar(arr, 0, n-1);

        for (int i=0; i<n; i++) {
            System.out.print(arr[i]);
            if (i != n-1) System.out.print(" ");
        }
    }
}