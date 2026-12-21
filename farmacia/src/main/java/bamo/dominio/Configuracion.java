
package bamo.dominio;

import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Configuracion {

    private static final String ARCHIVOCONFIG = "config.json";

    private String tipoEntrada;
    private String tipoSalida;
    private String nombreArchivo;
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;
    private String DB_database;
    private String DB_User;
    private String DB_Password;

    public Configuracion() {

        try {
            String contenido = Files.readString(Path.of(ARCHIVOCONFIG));

            JsonElement elemento = JsonParser.parseString(contenido);
            JsonObject fila = elemento.getAsJsonObject();

            this.tipoEntrada = fila.get("tipoEntrada").getAsString();
            this.nombreArchivo = fila.get("nombreArchivo").getAsString();
            this.tipoSalida = fila.get("tipoSalida").getAsString();
            this.nombreArchivoHTML = fila.get("nombreArchivoHTML").getAsString();
            this.nombrePlantillaHTML = fila.get("nombrePlantillaHTML").getAsString();

            this.DB_database = fila.get("DB_database").getAsString();
            this.DB_User = fila.get("DB_User").getAsString();
            this.DB_Password = fila.get("DB_Password").getAsString();

        } catch (Exception e) {
            throw new RuntimeException("Error al leer el archivo de configuración", e);
        }
    }

    public String getTipoEntrada() { return tipoEntrada; }
    public String getNombreArchivo() { return nombreArchivo; }
    public String getTipoSalida() { return tipoSalida; }
    public String getNombreArchivoHTML() { return nombreArchivoHTML; }
    public String getNombrePlantillaHTML() { return nombrePlantillaHTML; }
    public String getDB_Database() { return DB_database; }
    public String getDB_User() { return DB_User; }
    public String getDB_Password() { return DB_Password; }
    public static Configuracion get() { return new Configuracion(); }
}
