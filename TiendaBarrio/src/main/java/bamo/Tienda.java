package bamo;

import com.google.gson.*;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

/** 1. Coordina el programa. */
public class Tienda {
    public static void main(String[] args) {
        if (args.length != 2) {
            Salida.mensaje("Se requiere el nombre del archivo y su tipo (json o txt)");
            return;
        }
        try {
            List<Producto> productos = new ArrayList<>();
            List<String> errores = new ArrayList<>();
            Validador validador = new Validador();
            int numero = 0;

            for (String[] datos : new Lector().leer(args[0], args[1])) {
                numero++;
                try {
                    productos.add(validador.validar(datos));
                } catch (RuntimeException e) {
                    errores.add("Registro " + numero + ": " + e.getMessage());
                }
            }
            new Salida().mostrar(productos, errores);
        } catch (Exception e) {
            Salida.mensaje("Error: " + e.getMessage());
        }
    }
}

/** 2. El dato. */
record Producto(String codigo, String nombre, String categoria, String marca,
        int cantidad, double precio, String unidad, int minimo, String vence) {

    String comoTexto() {
        return String.join(" | ", codigo, nombre, categoria, marca, "" + cantidad,
                "$" + precio, unidad, "" + minimo, vence);
    }
}

/** 3. Entrada: lee txt o json y devuelve los campos en el mismo orden. */
class Lector {
    private static final String[] CAMPOS = {"codigo", "nombre", "categoria", "marca",
        "cantidad", "precio", "unidad", "stock_minimo", "fecha_vencimiento"};

    List<String[]> leer(String archivo, String tipo) throws IOException {
        List<String[]> filas = new ArrayList<>();
        if (tipo.equalsIgnoreCase("txt")) {
            for (String linea : Files.readAllLines(Path.of(archivo))) {
                if (!linea.isBlank()) {
                    filas.add(linea.split(";"));
                }
            }
        } else if (tipo.equalsIgnoreCase("json")) {
            JsonElement raiz = JsonParser.parseString(Files.readString(Path.of(archivo)));
            JsonArray lista = raiz.isJsonArray() ? raiz.getAsJsonArray()
                    : raiz.getAsJsonObject().getAsJsonArray("productos");
            for (JsonElement fila : lista) {
                String[] datos = new String[CAMPOS.length];
                for (int i = 0; i < CAMPOS.length; i++) {
                    JsonElement valor = fila.getAsJsonObject().get(CAMPOS[i]);
                    datos[i] = valor == null || valor.isJsonNull() ? "" : valor.getAsString();
                }
                filas.add(datos);
            }
        } else {
            throw new IllegalArgumentException("Tipo no soportado: " + tipo);
        }
        return filas;
    }
}

/** 4. Valida los datos. */
class Validador {
    Producto validar(String[] d) {
        if (d.length < 8) {
            throw new IllegalArgumentException("faltan campos");
        }
        for (int i = 0; i < 8; i++) {
            if (d[i].isBlank()) {
                throw new IllegalArgumentException("hay un campo vacío");
            }
        }
        int cantidad = Integer.parseInt(d[4].trim());
        double precio = Double.parseDouble(d[5].trim());
        int minimo = Integer.parseInt(d[7].trim());
        if (cantidad < 0 || precio < 0 || minimo < 0) {
            throw new IllegalArgumentException("hay un número negativo");
        }
        String vence = d.length > 8 && !d[8].isBlank()
                ? LocalDate.parse(d[8].trim()).toString() : "-";
        return new Producto(d[0], d[1], d[2], d[3], cantidad, precio, d[6], minimo, vence);
    }
}

/** 5. Salida: pregunta el medio y escribe. */
class Salida {
    static void mensaje(String texto) {
        System.out.println(texto);
    }

    void mostrar(List<Producto> productos, List<String> errores) throws IOException {
        List<String> lineas = new ArrayList<>();
        productos.forEach(p -> lineas.add(p.comoTexto()));
        lineas.add("Total de productos: " + productos.size());
        lineas.addAll(errores);

        mensaje("Medio de salida (consola/log/html):");
        String medio = new Scanner(System.in).nextLine().trim().toLowerCase();

        switch (medio) {
            case "consola" -> lineas.forEach(Salida::mensaje);
            case "log" -> Files.write(Path.of("reporte.log"), lineas,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            case "html" -> Files.writeString(Path.of("reporte.html"),
                    "<meta charset=\"UTF-8\"><pre>" + String.join("\n", lineas)
                            .replace("&", "&amp;").replace("<", "&lt;") + "</pre>");
            default -> mensaje("Medio no soportado: " + medio);
        }
    }
}
