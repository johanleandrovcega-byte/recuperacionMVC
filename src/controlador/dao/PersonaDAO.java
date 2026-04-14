package dao;

import dto.PersonaDTO;

public class PersonaDAO {

    private PersonaDTO persona;

    public void guardar(PersonaDTO persona) {
        this.persona = persona;
    }

    public PersonaDTO consultar() {
        return persona;
    }

    public boolean existeRegistro() {
        return persona != null;
    }
}
