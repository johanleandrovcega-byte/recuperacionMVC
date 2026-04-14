package dao;

import dto.PersonaDTO;

public class MemoriaDAO {

    private PersonaDTO persona;

    public void guardar(PersonaDTO p) {
        this.persona = p;
    }

    public PersonaDTO obtener() {
        return persona;
    }
}
