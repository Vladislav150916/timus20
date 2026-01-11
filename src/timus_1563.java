import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class timus_1563 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int N = in.nextInt();
        in.nextLine();
        int byan = 0;

        Set<String> shopsVisited = new HashSet<>();

        for (int i = 0; i < N; i++){
            String shopName = in.nextLine();
            if (!shopsVisited.add(shopName)){
                byan++;
            }
        }
        System.out.println(byan);
        in.close();
    }
}
