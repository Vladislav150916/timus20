import java.util.Scanner;

public class timus_1607 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        int d = in.nextInt();
        int result = 0;
        boolean isDeal = false;

        if (a >= c){
            result = a;
            isDeal = true;
        }

        while (!isDeal) {
                if ((a + b) < c) {
                    a += b;
                } else {
                    result = c;
                    isDeal = true;
                }
                if (!isDeal) {
                    if ((c - d) > a) {
                        c -= d;
                    } else {
                        result = a;
                        isDeal = true;
                    }
                }
        }
        System.out.println(result);
        in.close();
    }
}
