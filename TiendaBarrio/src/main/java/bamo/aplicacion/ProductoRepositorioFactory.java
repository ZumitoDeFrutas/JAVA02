package bamo.aplicacion;

import bamo.infraestructura.ProductoRepositorio;
import bamo.infraestructura.ProductoRepositorioTXT;
import bamo.infraestructura.ProductoRepositorioJSON;

public class ProductoRepositorioFactory {

    public ProductoRepositorio get(String tipo, String nombreArchivo) {
        switch(tipo.toUpperCase()) {
            case "TXT":
                return new ProductoRepositorioTXT(nombreArchivo);
            case "JSON":
                return new ProductoRepositorioJSON(nombreArchivo);
            default:
                throw new RuntimeException("El tipo de archivo no esta disponible: " + tipo);
        }
    }
}
