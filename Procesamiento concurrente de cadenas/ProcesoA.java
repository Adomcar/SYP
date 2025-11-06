import java.io.PrintWriter;
import java.util.Random;

public class ProcesoA {
    public static void main(String[] args) {
        String alfabeto = "abcdefghijklmnopqrstuvwxyz";
        Random rand = new Random();
        int total = 15;
        PrintWriter out = new PrintWriter(System.out, true);
        for (int i = 0; i < total; i++) {
            int len = 5 + rand.nextInt(11); // 5..15
            StringBuilder sb = new StringBuilder(len);
            for (int j = 0; j < len; j++) {

                sb.append(alfabeto.charAt(rand.nextInt(alfabeto.length())));
            }
            out.println(sb.toString());
        }
        out.flush();
    }
}