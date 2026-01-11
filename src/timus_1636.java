import java.util.Scanner;

public class timus_1636 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int T1 = in.nextInt();
        int T2 = in.nextInt();
        int straf = 0;

        for (int i = 0; i < 10; i++){
            int count = in.nextInt();
            if (count != 0){
                straf += count * 20;
            }
        }

        if ((T2 - straf) < T1){
            System.out.println("Dirty debug :(");
        } else {
            System.out.println("No chance.");
        }
        in.close();
    }
}
