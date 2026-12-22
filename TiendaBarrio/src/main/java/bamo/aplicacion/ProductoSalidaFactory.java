package bamo.aplicacion;

import bamo.presentacion.ProductoConsola;
import bamo.presentacion.ProductoSalida;
import bamo.presentacion.ProductoHTML;
import bamo.presentacion.ProductoVentana;

public class ProductoSalidaFactory {

    public ProductoSalida get(String tipo) {
        switch( tipo.toUpperCase()) {
            case "CONSOLA":
                return new ProductoConsola();
            case "HTML":
                return new ProductoHTML();
            case "VENTANA":
                return new ProductoVentana("Lista de Productos", 1100, 600);
            default:
                throw new RuntimeException("El tipo de salida no esta disponible: " + tipo);
        }
    }
}
