import java.util.Scanner;

public class timus_2100 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        in.nextLine();
        int persons = 2 + n;
        //String[] guests = new String[n];
        for (int i = 0; i < n; i++){
            if (in.nextLine().contains("+one")){
                persons++;
            }
        }
        if (persons == 13){
            persons = 14;
        }
        System.out.println(persons * 100);
        in.close();
    }
}
