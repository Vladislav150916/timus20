

import java.util.Arrays;
import java.util.Scanner;

public class timus_2005 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[][] rasstoyanie = new int[5][5];

        for (int i = 0; i < 5; i++){
            for (int j = 0; j < 5; j++){
                rasstoyanie[i][j] = in.nextInt();
            }
        }

        int[] sum = new int[4];
        sum[0] = rasstoyanie[0][1] + rasstoyanie[1][2] + rasstoyanie[2][3] + rasstoyanie[3][4];
        sum[1] = rasstoyanie[0][2] + rasstoyanie[2][1] + rasstoyanie[1][3] + rasstoyanie[3][4];
        sum[2] = rasstoyanie[0][2] + rasstoyanie[2][3] + rasstoyanie[3][1] + rasstoyanie[1][4];
        sum[3] = rasstoyanie[0][3] + rasstoyanie[3][2] + rasstoyanie[2][1] + rasstoyanie[1][4];

        int[] sumSort = sum.clone();
        Arrays.sort(sumSort);
        System.out.println(sumSort[0]);
        if (sumSort[0] == sum[0]){
            System.out.println("1 2 3 4 5");
            return;
        }
        if (sumSort[0] == sum[1]){
            System.out.println("1 3 2 4 5");
            return;
        }
        if (sumSort[0] == sum[2]){
            System.out.println("1 3 4 2 5");
            return;
        }
        if (sumSort[0] == sum[3]){
            System.out.println("1 4 3 2 5");
        }
        in.close();
    }
}
