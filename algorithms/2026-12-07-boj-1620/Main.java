import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens = new StringTokenizer(reader.readLine());
        int count = Integer.parseInt(tokens.nextToken());
        int queries = Integer.parseInt(tokens.nextToken());
        String[] names = new String[count + 1];
        Map<String, Integer> numbers = new HashMap<>();
        for (int number = 1; number <= count; number++) {
            names[number] = reader.readLine();
            numbers.put(names[number], number);
        }
        StringBuilder output = new StringBuilder();
        for (int index = 0; index < queries; index++) {
            String query = reader.readLine();
            char first = query.charAt(0);
            if (first >= '0' && first <= '9') {
                output.append(names[Integer.parseInt(query)]);
            } else {
                output.append(numbers.get(query));
            }
            output.append('\n');
        }
        System.out.print(output);
    }
}
