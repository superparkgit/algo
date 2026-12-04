import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int count = Integer.parseInt(reader.readLine());
        TreeSet<Integer> values = new TreeSet<>();
        StringTokenizer tokens = new StringTokenizer(reader.readLine());
        for (int index = 0; index < count; index++) {
            values.add(Integer.parseInt(tokens.nextToken()));
        }
        StringBuilder output = new StringBuilder();
        for (int value : values) {
            if (output.length() > 0) {
                output.append(' ');
            }
            output.append(value);
        }
        System.out.println(output);
    }
}
