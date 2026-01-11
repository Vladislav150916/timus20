import java.util.Scanner;

public class timus_1264 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int N = in.nextInt();
        int M = in.nextInt();
        int result = (M + 1) * N;
        System.out.println(result);
        in.close();
    }
}
