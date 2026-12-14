package validador;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidadorEcuador {

    private static final String PATRON_CELULAR = "09\\d{8}";
    private static final String PATRON_CEDULA = "\\d{10}";
    private static final String PATRON_CORREO = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";

    public boolean validarCelular(String numero) {
        if (numero == null) {
            return false;
        }
        return numero.trim().matches(PATRON_CELULAR);
    }

    public boolean validarCedula(String cedula) {
        if (cedula == null) {
            return false;
        }
        return cedula.trim().matches(PATRON_CEDULA);
    }

    public List<String> extraerCorreos(String texto) {
        List<String> correosEncontrados = new ArrayList<>();
        if (texto == null || texto.isEmpty()) {
            return correosEncontrados;
        }

        Pattern patron = Pattern.compile(PATRON_CORREO);
        Matcher buscador = patron.matcher(texto);

        while (buscador.find()) {
            correosEncontrados.add(buscador.group());
        }
        return correosEncontrados;
    }

    public String obtenerEstado(boolean esValido) {
        return esValido ? "VÁLIDO" : "INVÁLIDO";
    }
}