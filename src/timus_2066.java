import java.util.Scanner;

public class timus_2066 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[] abc = new int[3];
        for (int i = 0; i < abc.length; i++){
            abc[i] = in.nextInt();
        }

        int result;
        if ((abc[0] - abc[1] * abc[2]) <= (abc[0] - abc[1] - abc[2])){
            result = abc[0] - abc[1] * abc[2];
        } else {
            result = abc[0] - abc[1] - abc[2];
        }
        System.out.print(result);
        in.close();
    }
}
