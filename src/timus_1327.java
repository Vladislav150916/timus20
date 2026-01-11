import java.util.Scanner;

public class timus_1327 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int A = in.nextInt();
        int B = in.nextInt();
        int result = 0;

        for (int i = A; i <= B; i++){
            if (i % 2 == 0){

            } else {
                result++;
            }
        }
        System.out.println(result);

        in.close();
    }
}
