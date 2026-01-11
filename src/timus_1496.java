
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class timus_1496 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Set<String> mySet = new HashSet<>();
        StringBuilder result = new StringBuilder();

        int N = in.nextInt();
        in.nextLine();

        for (int i = 0; i < N; i++){
            String team = in.nextLine();
            String bufferStr = result.toString();
            if (!mySet.add(team) && !bufferStr.contains(team)){
                result.append(team + "\n");
            }
        }
        System.out.println(result.toString());
        in.close();
    }
}
