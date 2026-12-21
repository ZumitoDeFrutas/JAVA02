
package bamo.aplicacion;

import bamo.infraestructura.MedicinaRepositorioTXT;
import bamo.infraestructura.MedicinaRepositorioJSON;
import bamo.infraestructura.MedicinaRepositorio;
import bamo.infraestructura.MedicinaRepositorioDB;
import bamo.dominio.Configuracion;

public class MedicinaRepositorioFactory {

    public static MedicinaRepositorio get(Configuracion config) {

        String tipo = config.getTipoEntrada();

        switch (tipo) {

            case "TXT" -> {
                return new MedicinaRepositorioTXT(
                    config.getNombreArchivo()
                );
            }

            case "JSON" -> {
                return new MedicinaRepositorioJSON(
                    config.getNombreArchivo()
                );
            }

            case "DB" -> {
                return new MedicinaRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password()
                );
            }

            default -> {
                throw new RuntimeException(
                    "Error al crear el repositorio: " + tipo
                );
            }
        }
    }
}
