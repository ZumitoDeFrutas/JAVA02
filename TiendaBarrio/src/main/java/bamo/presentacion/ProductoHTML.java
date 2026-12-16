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

        String html = "<!DOCTYPE html>\n<html lang=\"es\">\n<head>\n<meta charset=\"UTF-8\">\n"
            + "<title>Productos</title>\n</head>\n<body>\n<h1>Productos</h1>\n"
            + "<table border=\"1\">\n"
            + "<tr><th>COD</th><th>NOMBRE</th><th>CATEGORIA</th><th>MARCA</th>"
            + "<th>CANT</th><th>PRECIO</th><th>VENCE</th></tr>\n"
            + filas
            + "</table>\n<p>Total de productos: " + lista.size() + "</p>\n</body>\n</html>\n";

        try {
            Files.writeString(Path.of("salida.html"), html);
            System.out.println("Archivo HTML generado correctamente: salida.html");
        } catch (Exception e) {
            throw new RuntimeException("Error al escribir el HTML: ", e);
        }
    }

    private String celda(String texto) {
        String seguro = texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        return "<td>" + seguro + "</td>";
    }
}
