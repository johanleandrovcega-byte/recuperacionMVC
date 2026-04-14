package vista;

import javax.swing.*;
import controlador.NavegacionControlador;
import controlador.PersonaControlador;
import util.Constantes;

public class VistaPrincipal extends JFrame {

    public VistaPrincipal() {

        setTitle(Constantes.APP_NOMBRE);
        setSize(300, 250);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        PersonaControlador controlador = new PersonaControlador();
        NavegacionControlador nav = new NavegacionControlador();

      
        JButton btnRegistro = new JButton("Registrar");
        JButton btnConsulta = new JButton("Consultar");
        JButton btnAcerca = new JButton("Acerca de");

        btnRegistro.setBounds(80, 30, 120, 30);
        btnConsulta.setBounds(80, 80, 120, 30);
        btnAcerca.setBounds(80, 130, 120, 30);

        add(btnRegistro);
        add(btnConsulta);
        add(btnAcerca);

       
        btnRegistro.addActionListener(e -> nav.abrirRegistro(controlador));

        btnConsulta.addActionListener(e -> nav.abrirConsulta(controlador));

        btnAcerca.addActionListener(e -> nav.abrirAcercaDe());

        setLocationRelativeTo(null); 
        setVisible(true);
    }
}
