
package bamo.aplicacion;

import bamo.presentacion.MedicinaSalida;
import bamo.presentacion.MedicinaConsola;
import bamo.presentacion.MedicinaHTML;
import bamo.presentacion.MedicinaVentana;

public class MedicinaSalidaFactory {

    public static MedicinaSalida get(String tipo) {

        switch (tipo) {

            case "Consola" -> {
                return new MedicinaConsola();
            }

            case "HTML" -> {
                return new MedicinaHTML();
            }

            case "Ventana" -> {
                return new MedicinaVentana("Lista de Medicinas", 800, 600);
            }

            default -> {
                throw new RuntimeException("Error al crear la salida: " + tipo);
            }
        }
    }
}
