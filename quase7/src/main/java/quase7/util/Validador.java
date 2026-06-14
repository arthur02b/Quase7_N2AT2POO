package quase7.util;

public class Validador {

    public static boolean notaValida(double valor) {
        return valor >= 0 && valor <= 10;
    }

    public static boolean textoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    public static boolean semestreValido(int semestre) {
        return semestre >= 1 && semestre <= 8;
    }

    public static double parsearDouble(String texto) {
        return Double.parseDouble(texto.replace(",", "."));
    }
}