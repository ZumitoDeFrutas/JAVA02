package bamo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;

public class Tienda {

    // Saca un campo de texto (va entre comillas)
    // Ejemplo: "nombre": "Leche"  ->  Leche
    static String texto(String linea, String campo) {
        String clave = "\"" + campo + "\": \"";
        int inicio = linea.indexOf(clave) + clave.length();
        int fin = linea.indexOf("\"", inicio);
        return linea.substring(inicio, fin);
    }

    // Saca un campo numérico (va sin comillas, termina en coma)
    // Ejemplo: "cantidad": 3,  ->  3
    static String numero(String linea, String campo) {
        String clave = "\"" + campo + "\": ";
        int inicio = linea.indexOf(clave) + clave.length();
        int fin = linea.indexOf(",", inicio);
        return linea.substring(inicio, fin).trim();
    }

    // La fecha puede ser "2027-01-15" o null (si el producto no vence)
    static String fecha(String linea) {
        String clave = "\"fecha_vencimiento\": ";
        int inicio = linea.indexOf(clave) + clave.length();
        String resto = linea.substring(inicio).trim();
        if (resto.startsWith("null")) {
            return "-";
        }
        return resto.substring(1, 11); // los 10 caracteres de la fecha
    }

    public static void main(String[] args) throws Exception {
        BufferedReader lector = new BufferedReader(
                new FileReader("productos.json", StandardCharsets.UTF_8));

        // Ancho de cada columna (el signo - alinea a la izquierda)
        String formato = "%-5s %-16s %-18s %-20s %5s %7s %-14s %4s %-10s%n";

        System.out.printf(formato, "COD", "NOMBRE", "CATEGORIA", "MARCA",
                "CANT", "PRECIO", "UNIDAD", "MIN", "VENCE");
        System.out.println("-".repeat(107));

        int total = 0;
        String linea;

        while ((linea = lector.readLine()) != null) {
            // Solo las líneas que son productos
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
