package bamo.infraestructura;

import bamo.dominio.Producto;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioDB implements ProductoRepositorio {

    // Atributos
    private String url;
    private String usuario;
    private String password;
    private String sqlConsulta = "SELECT codigo, nombre, categoria, marca, cantidad, "
        + "precio, unidad, stock_minimo, fecha_vencimiento FROM producto ORDER BY codigo";

    // Constructor
    public ProductoRepositorioDB(String database, String usuario, String password) {
        this.url = "jdbc:mysql://localhost:3309/" + database;
        this.usuario = usuario;
        this.password = password;
    }

    // Métodos
    @Override
    public List<Producto> getAll() {
        try (Connection conn = DriverManager.getConnection(url, usuario, password);
             Statement stm = conn.createStatement();
             ResultSet res = stm.executeQuery(sqlConsulta)) {

            List<Producto> lista = new ArrayList<>();
            while (res.next()) {
                String fecha = res.getString("fecha_vencimiento");
                lista.add(new Producto(
                    res.getString("codigo"),
                    res.getString("nombre"),
                    res.getString("categoria"),
                    res.getString("marca"),
                    res.getInt("cantidad"),
                    res.getDouble("precio"),
                    res.getString("unidad"),
                    res.getInt("stock_minimo"),
                    fecha == null ? "-" : fecha));
            }
            return lista;

        } catch (Exception e) {
            throw new RuntimeException("Error al consultar la base de datos", e);
        }
    }
}
