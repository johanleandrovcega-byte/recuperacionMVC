package servicio;

import dto.PersonaDTO;
import modelo.CalculadoraIMC;
import modelo.ClasificacionIMC;

public class PersonaServicio {

    private CalculadoraIMC calc = new CalculadoraIMC();
    private ClasificacionIMC clas = new ClasificacionIMC();

    public void procesar(PersonaDTO p) {
        double imc = calc.calcular(p.getPeso(), p.getEstatura());
        p.setImc(imc);
        p.setClasificacion(clas.clasificar(imc));
    }
}
