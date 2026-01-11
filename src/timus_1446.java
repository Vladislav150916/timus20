import java.util.Scanner;

public class timus_1446 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        StringBuilder slyt = new StringBuilder("Slytherin:\n");
        StringBuilder huff = new StringBuilder("Hufflepuff:\n");
        StringBuilder gryf = new StringBuilder("Gryffindor:\n");
        StringBuilder rave = new StringBuilder("Ravenclaw:\n");

        int N = in.nextInt();
        in.nextLine();

        for (int i = 0; i < N; i++){
            String name = in.nextLine();
            String facult = in.nextLine();
            switch (facult){
                case "Gryffindor":
                    gryf.append(name).append("\n");
                    break;
                case "Hufflepuff":
                    huff.append(name).append("\n");
                    break;
                case "Slytherin":
                    slyt.append(name).append("\n");
                    break;
                case "Ravenclaw":
                    rave.append(name).append("\n");
            }
        }

        StringBuilder result = new StringBuilder();
        result.append(slyt).append("\n").append(huff).append("\n").append(gryf).append("\n").append(rave);
        System.out.println(result.toString());
        in.close();
    }
}
