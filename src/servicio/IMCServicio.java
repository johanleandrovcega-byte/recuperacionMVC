package servicio;

import modelo.Persona;
import dto.PersonaDTO;

public class IMCServicio {

    private Persona modelo;

    public IMCServicio() {
        modelo = new Persona();
    }

    public void calcularIMC(PersonaDTO dto) {
        modelo.calcular(dto);
    }
}
