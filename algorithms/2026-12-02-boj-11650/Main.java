import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int count = Integer.parseInt(reader.readLine());
        int[][] points = new int[count][2];
        for (int index = 0; index < count; index++) {
            StringTokenizer tokens = new StringTokenizer(reader.readLine());
            points[index][0] = Integer.parseInt(tokens.nextToken());
            points[index][1] = Integer.parseInt(tokens.nextToken());
        }
        Arrays.sort(points, Comparator.comparingInt((int[] point) -> point[0])
                .thenComparingInt(point -> point[1]));
        StringBuilder output = new StringBuilder();
        for (int[] point : points) {
            output.append(point[0]).append(' ').append(point[1]).append('\n');
        }
        System.out.print(output);
    }
}
