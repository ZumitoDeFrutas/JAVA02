package bamo.infraestructura;

import bamo.infraestructura.ProductoRepositorio;
import bamo.dominio.Producto;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioTXT implements ProductoRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ProductoRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public boolean grabar(Producto producto) {
        // TODO: falta grabar el producto en el archivo TXT
        return true;
    }

    @Override
    public List<Producto> getAll() {
        try {
            List<Producto> lista = new ArrayList<>();
            for (String fila : Files.readAllLines(Path.of(nombreArchivo))) {
                String[] c = fila.split(";");
                String fecha = c.length > 8 ? c[8] : "-";
                lista.add(new Producto(c[0], c[1], c[2], c[3],
                    Integer.parseInt(c[4]), Double.parseDouble(c[5]),
                    c[6], Integer.parseInt(c[7]), fecha));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
