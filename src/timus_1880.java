import java.util.ArrayList;
import java.util.Scanner;

public class timus_1880 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int count = 0;
        ArrayList<Integer> array = new ArrayList<>();

        int n1 = in.nextInt();
        int[] arr1 = new int[n1];
        for (int i = 0; i < arr1.length; i++){
            arr1[i] = in.nextInt();
        }
        int n2 = in.nextInt();
        //int[] arr2 = new int[n2];
        for (int i = 0; i < n2; i++){
            int num = in.nextInt();
            for (int j = 0; j < arr1.length; j++){
                if (arr1[j] == num){
                    array.add(num);
                }
            }
        }

        int n3 = in.nextInt();
        for (int i = 0; i < n3; i++){
            int num = in.nextInt();
            for (int j = 0; j < array.size(); j++){
                if (array.get(j) == num){
                    count++;
                }
            }
        }
        System.out.println(count);
        in.close();
    }
}
