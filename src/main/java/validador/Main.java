package validador;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ValidadorEcuador validador = new ValidadorEcuador();

        System.out.println("=== SISTEMA DE VALIDACIÓN DE DATOS ECUADOR ===");

        // 1. Validación de teléfono celular
        System.out.print("\nIngrese un número de celular (ej. 0991234567): ");
        String celular = scanner.nextLine();
        boolean celularValido = validador.validarCelular(celular);
        System.out.println("Resultado celular: " + validador.obtenerEstado(celularValido));

        // 2. Validación de cédula de identidad
        System.out.print("\nIngrese un número de cédula (10 dígitos): ");
        String cedula = scanner.nextLine();
        boolean cedulaValida = validador.validarCedula(cedula);
        System.out.println("Resultado cédula: " + validador.obtenerEstado(cedulaValida));

        // 3. Extracción de correos desde un bloque de texto
        String comunicado = "Para soporte técnico escriba a soporte@empresa.ec o "
                + "contacte a la coordinación académica mediante coord.sistemas@universidad.edu.ec "
                + "antes del viernes.";

        System.out.println("\nTexto analizado:");
        System.out.println("\"" + comunicado + "\"");

        List<String> correos = validador.extraerCorreos(comunicado);
        System.out.println("\nCorreos electrónicos extraídos (" + correos.size() + "):");
        for (String correo : correos) {
            System.out.println(" - " + correo);
        }

        scanner.close();
    }
}
