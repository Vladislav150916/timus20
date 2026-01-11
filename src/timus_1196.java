import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class timus_1196 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Set<Integer> teacherList = new HashSet<>();
        int result = 0;
        int N = in.nextInt();

        for(int i = 0; i < N; i++){
            int year = in.nextInt();
            teacherList.add(year);
        }

        int M = in.nextInt();

        for(int i = 0; i < M; i++){
            int year = in.nextInt();
            if (teacherList.contains(year)){
                result++;
            }
        }
        System.out.println(result);
        in.close();
    }
}
