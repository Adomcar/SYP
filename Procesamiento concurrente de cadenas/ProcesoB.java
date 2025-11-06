import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class ProcesoB {
    public static void main(String[] args) {
        try (
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                PrintWriter out = new PrintWriter(System.out, true)) {
            String line;
            while ((line = br.readLine()) != null) {
                // Contar caracteres de la cadena (longitud)
                int length = line.length();
                // Enviar "cadena,longitud"
                out.println(line + "," + length);
            }
            out.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}