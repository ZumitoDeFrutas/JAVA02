package bamo.aplicacion;

import bamo.dominio.Configuracion;
import bamo.infraestructura.ProductoRepositorio;
import bamo.infraestructura.ProductoRepositorioDB;
import bamo.infraestructura.ProductoRepositorioTXT;
import bamo.infraestructura.ProductoRepositorioJSON;

public class ProductoRepositorioFactory {

    public static ProductoRepositorio get(Configuracion config) {
        String tipo = config.getTipoEntrada();
        String nombreArchivo = config.getNombreArchivo();
        switch(tipo.toUpperCase()) {
            case "TXT":
                return new ProductoRepositorioTXT(nombreArchivo);
            case "JSON":
                return new ProductoRepositorioJSON(nombreArchivo);
            case "DB":
                return new ProductoRepositorioDB(
                    config.getDB_Database(), config.getDB_User(), config.getDB_Password());
            default:
                throw new RuntimeException("El tipo de archivo no esta disponible: " + tipo);
        }
    }
}
