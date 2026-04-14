package controlador;

import vista.VistaRegistro;
import vista.VistaConsulta;
import vista.VistaAcercaDe;

public class NavegacionControlador {

    
    public void abrirRegistro(PersonaControlador controlador) {
        new VistaRegistro(controlador);
    }

    
    public void abrirConsulta(PersonaControlador controlador) {
        new VistaConsulta(controlador);
    }

    
    public void abrirAcercaDe() {
        new VistaAcercaDe();
    }
}
