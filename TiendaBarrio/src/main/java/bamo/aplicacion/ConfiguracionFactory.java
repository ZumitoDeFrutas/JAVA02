package bamo.aplicacion;

import bamo.dominio.Configuracion;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionFactory {

    public Configuracion get() {
        try {
            String contenido = Files.readString(Path.of("config.json"));
            JsonObject c = JsonParser.parseString(contenido).getAsJsonObject();

            return new Configuracion(
                c.get("tipoArchivo").getAsString(),
                c.get("nombreArchivo").getAsString(),
                c.get("tipoSalida").getAsString());
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo de configuracion: ", e);
        }
    }
}
