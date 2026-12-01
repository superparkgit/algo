import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Main {
    static class Member {
        final int age;
        final String name;

        Member(int age, String name) {
            this.age = age;
            this.name = name;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int count = Integer.parseInt(reader.readLine());
        Member[] members = new Member[count];
        for (int index = 0; index < count; index++) {
            StringTokenizer tokens = new StringTokenizer(reader.readLine());
            members[index] = new Member(Integer.parseInt(tokens.nextToken()), tokens.nextToken());
        }
        Arrays.sort(members, Comparator.comparingInt(member -> member.age));
        StringBuilder output = new StringBuilder();
        for (Member member : members) {
            output.append(member.age).append(' ').append(member.name).append('\n');
        }
        System.out.print(output);
    }
}
