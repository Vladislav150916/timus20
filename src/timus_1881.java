import java.util.Scanner;

public class timus_1881 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int h = in.nextInt();
        int w = in.nextInt();
        int n = in.nextInt();
        in.nextLine();

        int result = 1;
        int strok = h;
        int symb = w;

        for (int i = 0; i < n; i++){
            String str = in.nextLine();
            if ((symb - str.length()) >= 0){ //Хватает места в строке?
                symb -= (str.length() + 1); //Хватает, записать и учесть пробел
            } else {                        //Не хватает, нужно перевести строку
                if ((strok - 1) < 1){      //Если строки на странице кончились, берем новую страницу
                    result++;
                    strok = h;
                    symb = w - (str.length() + 1);
                } else {                //Строки на странице есть, записываем в новую строку
                    strok -= 1;
                    symb = w - (str.length() + 1);
                }
            }
        }
        System.out.println(result);
        in.close();
    }
}
