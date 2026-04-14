package controlador;

import dao.PersonaDAO;
import dto.PersonaDTO;
import servicio.IMCServicio;

public class PersonaControlador {

    private PersonaDAO dao;
    private IMCServicio servicio;

    public PersonaControlador() {
        dao = new PersonaDAO();
        servicio = new IMCServicio();
    }

    public void registrar(PersonaDTO dto) {
        servicio.calcularIMC(dto);
        dao.guardar(dto);
    }

    public PersonaDTO obtener() {
        return dao.consultar();
    }

    public boolean hayDatos() {
        return dao.existeRegistro();
    }
}
