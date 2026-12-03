import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int count = Integer.parseInt(reader.readLine());
        int[] values = new int[count];
        Integer[] indices = new Integer[count];
        StringTokenizer tokens = new StringTokenizer(reader.readLine());
        for (int index = 0; index < count; index++) {
            values[index] = Integer.parseInt(tokens.nextToken());
            indices[index] = index;
        }
        Arrays.sort(indices, Comparator.comparingInt((Integer index) -> values[index])
                .thenComparingInt(index -> index));
        int[] positions = new int[count];
        for (int rank = 0; rank < count; rank++) {
            positions[indices[rank]] = rank;
        }
        StringBuilder output = new StringBuilder();
        for (int position : positions) {
            if (output.length() > 0) {
                output.append(' ');
            }
            output.append(position);
        }
        System.out.println(output);
    }
}
