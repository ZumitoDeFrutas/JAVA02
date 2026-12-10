package bamo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;

public class Tienda {

    static String texto(String linea, String campo) {
        String clave = "\"" + campo + "\": \"";
        int inicio = linea.indexOf(clave) + clave.length();
        int fin = linea.indexOf("\"", inicio);
        return linea.substring(inicio, fin);
    }

    static String numero(String linea, String campo) {
        String clave = "\"" + campo + "\": ";
        int inicio = linea.indexOf(clave) + clave.length();
        int fin = linea.indexOf(",", inicio);
        return linea.substring(inicio, fin).trim();
    }

    static String fecha(String linea) {
        String clave = "\"fecha_vencimiento\": ";
        int inicio = linea.indexOf(clave) + clave.length();
        String resto = linea.substring(inicio).trim();
        if (resto.startsWith("null")) {
            return "-";
        }
        return resto.substring(1, 11);
    }

    public static void main(String[] args) throws Exception {
        BufferedReader lector = new BufferedReader(
                new FileReader("productos.json", StandardCharsets.UTF_8));

        String formato = "%-5s %-16s %-18s %-20s %5s %7s %-14s %4s %-10s%n";

        System.out.printf(formato, "COD", "NOMBRE", "CATEGORIA", "MARCA",
                "CANT", "PRECIO", "UNIDAD", "MIN", "VENCE");
        System.out.println("-".repeat(107));

        int total = 0;
        String linea;

        while ((linea = lector.readLine()) != null) {
            if (linea.contains("\"codigo\"")) {

                System.out.printf(formato,
                        texto(linea, "codigo"),
                        texto(linea, "nombre"),
                        texto(linea, "categoria"),
                        texto(linea, "marca"),
                        numero(linea, "cantidad"),
                        "$" + numero(linea, "precio"),
                        texto(linea, "unidad"),
                        numero(linea, "stock_minimo"),
                        fecha(linea));
                total++;
            }
        }

        System.out.println("-".repeat(107));
        System.out.println("Total de productos: " + total);

        lector.close();
    }
}
