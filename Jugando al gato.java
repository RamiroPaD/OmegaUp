import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] t = new char[3][3];

        for (int i = 0; i < 3; i++) {
            String linea = sc.next();
            for (int j = 0; j < 3; j++) {
                t[i][j] = linea.charAt(j);
            }
        }

        String ganador = verificarGanador(t);
        System.out.println(ganador);
    }

    static String verificarGanador(char[][] t) {
 
        for (int i = 0; i < 3; i++) {
            if (t[i][0] == t[i][1] && t[i][1] == t[i][2]) {
                return mensajeGanador(t[i][0]);
            }
            if (t[0][i] == t[1][i] && t[1][i] == t[2][i]) {
                return mensajeGanador(t[0][i]);
            }
        }

        if (t[0][0] == t[1][1] && t[1][1] == t[2][2]) {
            return mensajeGanador(t[0][0]);
        }
        if (t[0][2] == t[1][1] && t[1][1] == t[2][0]) {
            return mensajeGanador(t[0][2]);
        }

        return "Bailo Verta :S";
    }

    static String mensajeGanador(char c) {
        if (c == 'x') return "Roots!:D";
        if (c == 'o') return "Velafloow 8)";
        return "Bailo Verta :S";
    }
}