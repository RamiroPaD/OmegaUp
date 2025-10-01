import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        int mediana = sorted[n / 2];

        int index = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == mediana) {
                index = i;
                break;
            }
        }

        System.out.println(mediana + " " + index);
    }
}