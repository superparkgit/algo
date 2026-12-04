import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.StringTokenizer;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int count = Integer.parseInt(reader.readLine());
        TreeSet<String> present = new TreeSet<>(Collections.reverseOrder());
        for (int index = 0; index < count; index++) {
            StringTokenizer tokens = new StringTokenizer(reader.readLine());
            String name = tokens.nextToken();
            String action = tokens.nextToken();
            if (action.equals("enter")) {
                present.add(name);
            } else {
                present.remove(name);
            }
        }
        StringBuilder output = new StringBuilder();
        for (String name : present) {
            output.append(name).append('\n');
        }
        System.out.print(output);
    }
}
