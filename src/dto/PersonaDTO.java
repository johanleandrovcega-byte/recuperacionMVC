package dto;

public class PersonaDTO {

    private String nombre;
    private int edad;
    private double peso;
    private double estatura;
    private double imc;
    private String clasificacion;

    
    public PersonaDTO() {
    }

    public PersonaDTO(String nombre, int edad, double peso, double estatura) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.estatura = estatura;
    }

    
    public boolean datosCompletos() {
        return nombre != null && !nombre.isEmpty()
                && edad > 0
                && peso > 0
                && estatura > 0;
    }

    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getEstatura() {
        return estatura;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }

    public double getImc() {
        return imc;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

   
    public String mostrarResumen() {
        return "Nombre: " + nombre +
               ", Edad: " + edad +
               ", IMC: " + imc +
               ", Clasificación: " + clasificacion;
    }
}
