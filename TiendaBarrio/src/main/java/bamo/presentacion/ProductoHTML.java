package bamo.presentacion;

import bamo.dominio.Producto;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ProductoHTML implements ProductoSalida {
    @Override
    public void show(List<Producto> lista) {
        StringBuilder filas = new StringBuilder();
        for (Producto p : lista) {
            filas.append("<tr>")
                .append(celda(p.getCodigo()))
                .append(celda(p.getNombre()))
                .append(celda(p.getCategoria()))
                .append(celda(p.getMarca()))
                .append(celda(String.valueOf(p.getCantidad())))
                .append(celda("$" + String.format("%.2f", p.getPrecio())))
                .append(celda(p.getFechaVencimiento()))
                .append("</tr>\n");
        }

        String tabla = "<table border='1'>\n"
            + "<tr><th>COD</th><th>NOMBRE</th><th>CATEGORIA</th><th>MARCA</th>"
            + "<th>CANT</th><th>PRECIO</th><th>VENCE</th></tr>\n"
            + filas
            + "</table>\n<p>Total de productos: " + lista.size() + "</p>";

        try {
            String plantilla = Files.readString(
                Path.of("formatos/plantillaHTML.txt"));
            plantilla = plantilla.replace("</ListaProductos>", tabla);

            Path carpeta = Path.of("resultados");
            Files.createDirectories(carpeta);
            Path destino = carpeta.resolve("salida.html");
            Files.writeString(destino, plantilla);

            System.out.println("Archivo HTML generado correctamente: " + destino);
        } catch (Exception e) {
            throw new RuntimeException("Error al generar archivos de salida HTML", e);
        }
    }

    private String celda(String texto) {
        String seguro = texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        return "<td>" + seguro + "</td>";
    }
}
