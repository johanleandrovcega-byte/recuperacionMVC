package modelo;

import dto.PersonaDTO;

public class Persona {

    public void calcular(PersonaDTO dto) {
        double imc = dto.getPeso() / (dto.getEstatura() * dto.getEstatura());
        dto.setImc(imc);
        dto.setClasificacion(clasificar(imc));
    }

    private String clasificar(double imc) {
        if (imc < 18.5) return "Bajo peso";
        if (imc < 25) return "Normal";
        if (imc < 30) return "Sobrepeso";
        return "Obesidad";
    }
}
