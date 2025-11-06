import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ProcesoC {
    public static void main(String[] args) {
        int totalVocales = 0;
        String vocales = "aeiou";
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Esperamos formato "cadena,longitud"
                int commaIndex = line.lastIndexOf(',');
                String cadena;
                String longitudStr = "";
                if (commaIndex >= 0) {
                    cadena = line.substring(0, commaIndex);
                    longitudStr = line.substring(commaIndex + 1);
                } else {
                    // Fallback si no viene el formato esperado
                    cadena = line;
                }
                // Contar vocales en la cadena
                int vocalesEnCadena = 0;
                char[] chars = cadena.toCharArray();
                for (char c : chars) {
                    if (vocales.indexOf(c) >= 0) {
                        vocalesEnCadena++;
                    }
                }
                totalVocales += vocalesEnCadena;
                // Mostrar resultado para cada cadena
                System.out.println("Cadena: '" + cadena + "'; Longitud:"
                        + (longitudStr.isEmpty() ? cadena.length() : longitudStr) + ";Vocales: " + vocalesEnCadena);
            }
            // Al finalizar, imprimir total de vocales procesadas
            System.out.println("Total vocales procesadas: " +
                    totalVocales);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
