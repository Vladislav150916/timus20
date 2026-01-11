import java.util.Scanner;

public class timus_1068 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int N = in.nextInt();
        int start = 1;
        int summ = 0;

        if (N >= start){
            while (N >= start){
                summ += start++;
            }
        } else {
            while (N <= start){
                summ += start--;
            }
        }
        System.out.println(summ);
        in.close();
    }
}
