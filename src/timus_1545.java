import java.util.Scanner;

public class timus_1545 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int N = in.nextInt();
        in.nextLine();
        String[] alphavit = new String[N];
        for (int i = 0; i < alphavit.length; i++){
            alphavit[i] = in.nextLine();
        }

        String str = in.nextLine();
        char c = str.charAt(0);

        for (int i = 0; i < alphavit.length; i++){
            char ch = alphavit[i].charAt(0);
            if (ch == c){
                System.out.println(alphavit[i]);
            }
        }

        in.close();
    }
}
