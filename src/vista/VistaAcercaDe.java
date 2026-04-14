package vista;

import javax.swing.*;

public class VistaAcercaDe extends JFrame {

    public VistaAcercaDe() {

        setTitle("Acerca de");
        setSize(300,200);
        setLayout(null);

        add(new JLabel("Desarrollador: Johan Vega")).setBounds(20,20,250,25);
        add(new JLabel("Programa: ADSO")).setBounds(20,50,250,25);
        add(new JLabel("Año: 2026")).setBounds(20,80,250,25);
        add(new JLabel("Sistema IMC MVC")).setBounds(20,110,250,25);

        setVisible(true);
    }
}
