package clase;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author Eldrick
 */
public class Inventario_Venta {

    // Función recursiva
    public static int suma(int n) {
        if (n == 1) {
            return 1;
        } else {
            return n + suma(n - 1);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el valor de n: ");
        int n = scanner.nextInt();

        int resultado = suma(n);

        String texto = "La suma de 1 hasta " + n + " es: " + resultado;

        try {
            FileWriter archivo = new FileWriter("Carnet.txt");
            archivo.write(texto);
            archivo.close();

            System.out.println("Archivo guardado correctamente.\n");

            BufferedReader lector = new BufferedReader(new FileReader("Carnet.txt"));
            String linea;

            System.out.println("Contenido del archivo:");
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }

            lector.close();

        } catch (IOException e) {
            System.out.println("Error al manejar el archivo.");
        }

        scanner.close();
    }
}




