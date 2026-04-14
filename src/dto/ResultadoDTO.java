package dto;

public class ResultadoDTO {

    private double imc;
    private String clasificacion;

    public ResultadoDTO(double imc, String clasificacion) {
        this.imc = imc;
        this.clasificacion = clasificacion;
    }

    public double getImc() { return imc; }
    public String getClasificacion() { return clasificacion; }
}
