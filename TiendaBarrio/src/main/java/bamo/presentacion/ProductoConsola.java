package bamo.presentacion;

import bamo.dominio.Producto;
import java.util.List;

public class ProductoConsola implements ProductoSalida {

    @Override
    public void show(List<Producto> lista){
        String formato = "%-6s %-18s %-20s %6s %8s%n";
        System.out.printf(formato, "COD", "NOMBRE", "CATEGORIA", "CANT", "PRECIO");
        System.out.println("-".repeat(62));

        for( Producto p : lista ) {
            System.out.printf(formato, p.getCodigo(), p.getNombre(), p.getCategoria(),
                p.getCantidad(), "$" + String.format("%.2f", p.getPrecio()));
        }

        System.out.println("-".repeat(62));
        System.out.println("Total de productos: " + lista.size());
    }
}
