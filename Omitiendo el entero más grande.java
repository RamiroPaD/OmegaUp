import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] nums = new int[n]; 
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
            if (nums[i] > max) {
                max = nums[i];
            }
        }

        int[] resultado = new int[n];
        int contador = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] != max) {
                resultado[contador] = nums[i];
                contador++;
            }
        }

        System.out.println(contador);

        for (int i = 0; i < contador; i++) {
            System.out.print(resultado[i] + " ");
        }
    }