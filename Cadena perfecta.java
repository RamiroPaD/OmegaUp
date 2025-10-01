import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        Map<Character, Integer> freq = new HashMap<>();
        for (char c : input.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        List<Character> chars = new ArrayList<>(freq.keySet());
        Collections.sort(chars);

        StringBuilder sb = new StringBuilder();
        for (char c : chars) {
            sb.append(freq.get(c)).append(c);
        }

        System.out.println(sb.toString());
    }
}