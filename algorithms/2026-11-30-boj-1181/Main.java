import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int count = Integer.parseInt(reader.readLine());
        String[] words = new String[count];
        for (int index = 0; index < count; index++) {
            words[index] = reader.readLine();
        }
        Arrays.sort(words, Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        StringBuilder output = new StringBuilder();
        String previous = null;
        for (String word : words) {
            if (!word.equals(previous)) {
                output.append(word).append('\n');
                previous = word;
            }
        }
        System.out.print(output);
    }
}
