package util;

public class Validador {

    public boolean validarNumeroPositivo(double valor) {
        return valor > 0;
    }

    public boolean validarTexto(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
}
