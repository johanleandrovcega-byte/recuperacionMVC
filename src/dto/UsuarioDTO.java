package dto;

public class UsuarioDTO {

    private String username;
    private String password;
    private String rol;

    
    public UsuarioDTO() {
    }
    public UsuarioDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRol() {
        return rol;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

  
    public boolean esAdmin() {
        return "admin".equalsIgnoreCase(rol);
    }
}
