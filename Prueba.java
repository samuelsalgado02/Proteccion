import java.util.Scanner;
import static java.lang.System.out; 

public class Prueba {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double nota1 = pedriNota.pedirNota(sc, "ingrese nota 1: ");
        double nota2 = pedriNota.pedirNota(sc, "ingrese nota 2: ");
        double nota3 = pedriNota.pedirNota(sc, "ingrese nota 3: ");
        
        double promedio = (nota1 + nota2 + nota3) / 3;

        String categoria = " ";
        if (promedio >= 4.5) {
            categoria = "Sobresaliente";
        }else if ( promedio >= 3.5){
            categoria = "Bueno";
        }else if (promedio >= 3.0){
            categoria = "Regular";
        }else {
            categoria = "Deficiente";
        }

        double mayor = nota1;
        if (nota2 > mayor ) mayor = nota2;
        if (nota3 > mayor ) mayor = nota3;

        double menor = nota1;
        if (nota2 < menor ) menor = nota2;
        if (nota3 < menor ) menor = nota3;

        String tendencia = " ";
        if ( nota1 <= nota2 && nota2 <= nota3){
            tendencia = "Mejorando";
        } else if ( nota1 >= nota2 && nota2 >= nota3){
            tendencia = "Empeorando";
        } else {
            tendencia = "Inestable";
        }

        out.println("\nRESULTADOS: ");
        out.println("Nota 1: " + nota1);
        out.println("Nota 2: " + nota2);
        out.println("Nota 3: " + nota3);
        out.println("\nPromedio: " + String.format("%.2f", promedio));
        out.println("Categoria: " + categoria);
        out.println("Nota mas alta: " + mayor);
        out.println("Nota mas baja: " + menor);
        out.println("Tendencia: " + tendencia);
        out.println("");

        sc.close();
    } 
}
