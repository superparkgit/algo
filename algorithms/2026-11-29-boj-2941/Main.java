import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        String word = new BufferedReader(new InputStreamReader(System.in)).readLine();
        String[] patterns = {"dz=", "c=", "c-", "d-", "lj", "nj", "s=", "z="};
        int index = 0;
        int count = 0;
        while (index < word.length()) {
            int length = 1;
            for (String pattern : patterns) {
                if (word.startsWith(pattern, index)) {
                    length = pattern.length();
                    break;
                }
            }
            index += length;
            count++;
        }
        System.out.println(count);
    }
}
