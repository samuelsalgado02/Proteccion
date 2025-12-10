import java.util.Scanner;
import static java.lang.System.out;

public class pedriNota{

    public static double pedirNota(Scanner sc, String mensaje) {
        double nota;

        while (true) {
        out.print(mensaje);

        String entrada = sc.next().replace(",", ".");

            try {
                nota = Double.parseDouble(entrada);

                if (nota >= 0 && nota <= 5) {
                    return nota;
                } else {
                    final String ROJO = "\u001B[31m";
                    final String RESET = "\u001B[0m";
                    out.println(ROJO +"Error: la nota debe estar entre 0 y 5.\n" + RESET);
               }
            } catch (NumberFormatException e) {
                final String ROJO = "\u001B[31m";
                final String RESET = "\u001B[0m";
                out.println(ROJO +"Error: debes ingresar un número válido.\n"+ RESET);
            }
        }
    }
}
