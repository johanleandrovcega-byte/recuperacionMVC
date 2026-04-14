package vista;

import javax.swing.*;
import controlador.PersonaControlador;
import dto.PersonaDTO;

public class VistaConsulta extends JFrame {

    public VistaConsulta(PersonaControlador controlador) {

        setTitle("Consulta");
        setSize(300,300);
        setLayout(null);

        if (controlador.hayDatos()) {
            PersonaDTO p = controlador.obtener();

            add(new JLabel("Nombre: " + p.getNombre())).setBounds(20,20,250,25);
            add(new JLabel("IMC: " + p.getImc())).setBounds(20,50,250,25);
            add(new JLabel("Clasificación: " + p.getClasificacion())).setBounds(20,80,250,25);
        } else {
            add(new JLabel("No hay datos")).setBounds(20,20,200,25);
        }

        setVisible(true);
    }
}
