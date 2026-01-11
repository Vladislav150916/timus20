
import java.util.Scanner;

public class timus_1585 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int size = in.nextInt();
        in.nextLine();
        String[] penguins = new String[size];

        int emperor = 0;
        int macaroni = 0;
        int little = 0;

        for (int i = 0; i < penguins.length; i++) {
            penguins[i] = in.nextLine();
            switch (penguins[i]) {
                case "Emperor Penguin":
                    emperor++;
                    break;
                case "Macaroni Penguin":
                    macaroni++;
                    break;
                case "Little Penguin":
                    little++;
                    break;
            }
        }
        if (emperor > macaroni & emperor > little) {
            System.out.println("Emperor Penguin");
        } else if (macaroni > emperor & macaroni > little) {
            System.out.println("Macaroni Penguin");
        } else {
            System.out.println("Little Penguin");
        }
        in.close();
    }
}
