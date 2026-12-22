package bamo.infraestructura;

import bamo.dominio.Producto;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioJSON implements ProductoRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ProductoRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public boolean grabar(Producto producto) {
        // TODO: falta grabar el producto en el archivo JSON
        return true;
    }

    @Override
    public List<Producto> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

            List<Producto> lista = new ArrayList<>();
            for (JsonElement fila : datos) {
                JsonObject c = fila.getAsJsonObject();

                JsonElement f = c.get("fecha_vencimiento");
                String fecha = (f == null || f.isJsonNull()) ? "-" : f.getAsString();

                lista.add(new Producto(
                    c.get("codigo").getAsString(),
                    c.get("nombre").getAsString(),
                    c.get("categoria").getAsString(),
                    c.get("marca").getAsString(),
                    c.get("cantidad").getAsInt(),
                    c.get("precio").getAsDouble(),
                    c.get("unidad").getAsString(),
                    c.get("stock_minimo").getAsInt(),
                    fecha));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON", e);
        }
    }
}
