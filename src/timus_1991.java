import java.util.Scanner;

public class timus_1991 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int k = in.nextInt();
        int neispB = 0;
        int aliveD = 0;

        for (int i = 0; i < n; i++){
            int bomb = in.nextInt();
            if (bomb > k){
                neispB += bomb - k;
            } else {
                aliveD += k - bomb;
            }
        }
        System.out.println(neispB + " " + aliveD);
        in.close();
    }
}
