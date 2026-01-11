import java.util.Scanner;

public class timus_1638 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int tolshina = in.nextInt();
        int pereplet = in.nextInt();
        int start = in.nextInt();
        int finish = in.nextInt();
        int result = 0;

        if (start < finish){
            result = pereplet * 2 * (finish - start) + tolshina * (finish - start - 1);
        } else {
            result = pereplet * 2 * (start - finish) + tolshina * (start - finish + 1);
        }
        System.out.println(result);
        in.close();
    }
}
