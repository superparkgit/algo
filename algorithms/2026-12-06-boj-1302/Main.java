import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int count = Integer.parseInt(reader.readLine());
        Map<String, Integer> sales = new TreeMap<>();
        for (int index = 0; index < count; index++) {
            String title = reader.readLine();
            sales.put(title, sales.getOrDefault(title, 0) + 1);
        }
        int maximum = 0;
        String answer = "";
        for (Map.Entry<String, Integer> entry : sales.entrySet()) {
            if (entry.getValue() > maximum) {
                maximum = entry.getValue();
                answer = entry.getKey();
            }
        }
        System.out.println(answer);
    }
}
