package bamo.aplicacion;

import bamo.presentacion.ProductoConsola;
import bamo.presentacion.ProductoSalida;
import bamo.presentacion.ProductoHTML;

public class ProductoSalidaFactory {

    public ProductoSalida get(String tipo) {
        switch( tipo.toUpperCase()) {
            case "CONSOLA":
                return new ProductoConsola();
            case "HTML":
                return new ProductoHTML();
            default:
                throw new RuntimeException("El tipo de salida no esta disponible: " + tipo);
        }
    }
}
