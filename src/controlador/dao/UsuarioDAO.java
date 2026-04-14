package dao;

import dto.UsuarioDTO;
import util.Conexion;
import java.sql.*;

public class UsuarioDAO {

    public UsuarioDTO validar(UsuarioDTO user) {

        UsuarioDTO encontrado = null;

        try {
            Connection con = Conexion.conectar();

            String sql = "SELECT * FROM usuario WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                encontrado = new UsuarioDTO();
                encontrado.setRol(rs.getString("rol"));
                encontrado = new UsuarioDTO(rs.getString("username"), rs.getString("password"));
                encontrado.setRol(rs.getString("rol"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error login: " + e.getMessage());
        }

        return encontrado;
    }
}
