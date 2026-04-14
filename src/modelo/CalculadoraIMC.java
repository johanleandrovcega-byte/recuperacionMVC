package modelo;

public class CalculadoraIMC {

    public double calcular(double peso, double estatura) {
        return peso / (estatura * estatura);
    }
}
