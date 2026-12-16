package bamo.dominio;

public class Configuracion {
    //Atributos
    private String tipoArchivo;
    private String nombreArchivo;
    private String tipoSalida;

    //Constructor
    public Configuracion(String tipoArchivo, String nombreArchivo, String tipoSalida) {
        this.tipoArchivo = tipoArchivo;
        this.nombreArchivo = nombreArchivo;
        this.tipoSalida = tipoSalida;
    }

    //Métodos
    public String getTipoArchivo() { return tipoArchivo; }
    public String getNombreArchivo() { return nombreArchivo; }
    public String getTipoSalida() { return tipoSalida; }
}
