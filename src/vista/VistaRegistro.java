package vista;

import javax.swing.*;
import controlador.PersonaControlador;
import dto.PersonaDTO;
import util.Constantes;

public class VistaRegistro extends JFrame {

    private PersonaControlador controlador;

    public VistaRegistro(PersonaControlador controlador) {

        this.controlador = controlador;

        setTitle(Constantes.APP_NOMBRE);
        setSize(300, 300);
        setLayout(null);

        JTextField nombre = new JTextField();
        JTextField edad = new JTextField();
        JTextField peso = new JTextField();
        JTextField estatura = new JTextField();

        JButton guardar = new JButton("Guardar");

        nombre.setBounds(100, 20, 150, 25);
        edad.setBounds(100, 60, 150, 25);
        peso.setBounds(100, 100, 150, 25);
        estatura.setBounds(100, 140, 150, 25);
        guardar.setBounds(80, 180, 120, 30);

        add(new JLabel("Nombre")).setBounds(20, 20, 80, 25);
        add(nombre);

        add(new JLabel("Edad")).setBounds(20, 60, 80, 25);
        add(edad);

        add(new JLabel("Peso")).setBounds(20, 100, 80, 25);
        add(peso);

        add(new JLabel("Estatura")).setBounds(20, 140, 80, 25);
        add(estatura);

        add(guardar);

        guardar.addActionListener(e -> {
            try {
                PersonaDTO dto = new PersonaDTO(
                    nombre.getText(),
                    Integer.parseInt(edad.getText()),
                    Double.parseDouble(peso.getText()),
                    Double.parseDouble(estatura.getText())
                );

                
                if (!dto.datosCompletos()) {
                    JOptionPane.showMessageDialog(null, Constantes.MENSAJE_ERROR);
                    return;
                }

                controlador.registrar(dto);

                JOptionPane.showMessageDialog(null, Constantes.MENSAJE_EXITO);

                
                nombre.setText("");
                edad.setText("");
                peso.setText("");
                estatura.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error en los datos");
            }
        });

        setVisible(true);
    }
}
