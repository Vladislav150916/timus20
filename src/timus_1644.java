
import java.util.Scanner;

public class timus_1644 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int size = in.nextInt();

        int[] num = new int[size];
        String[] result = new String[size];
        int minValue = 10; //минимальное количество орехов, чтобы наесться
        int maxValue = 2; //максимальное количество, которым попугай не наестся
        for (int i = 0; i < size; i++){
            num[i] = in.nextInt();
            result[i] = in.nextLine();
            if (result[i].contains("satisfied") & num[i] < minValue){
                minValue = num[i];
            }
            if (result[i].contains("hungry") & num[i] > maxValue){
                maxValue = num[i];
            }
        }
        if (maxValue >= minValue){
            System.out.println("Inconsistent");
        } else {
            System.out.println(minValue);
        }
        in.close();
    }
}
