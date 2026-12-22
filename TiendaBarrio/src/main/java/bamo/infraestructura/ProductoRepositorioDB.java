package bamo.infraestructura;

import bamo.dominio.Producto;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioDB implements ProductoRepositorio {

    // Atributos
    private String url;
    private String usuario;
    private String password;

    private String sqlConsulta = "SELECT codigo, nombre, categoria, marca, cantidad, "
        + "precio, unidad, stock_minimo, fecha_vencimiento FROM producto ORDER BY codigo";
    private String sqlConsultaPorCodigo = "SELECT 1 FROM producto WHERE codigo = ?";
    private String sqlInsert = "INSERT INTO producto (codigo, nombre, categoria, marca, cantidad, "
        + "precio, unidad, stock_minimo, fecha_vencimiento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private String sqlDelete = "DELETE FROM producto WHERE codigo = ?";
    private String sqlUpdate = "UPDATE producto "
        + "SET nombre = ?, categoria = ?, marca = ?, cantidad = ?, precio = ?, "
        + "unidad = ?, stock_minimo = ?, fecha_vencimiento = ? "
        + "WHERE codigo = ?";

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

    // Consultar si existe un producto en la DB
    public boolean existe(String codigo) {
        try (Connection conn = DriverManager.getConnection(url, usuario, password);
             PreparedStatement stm = conn.prepareStatement(sqlConsultaPorCodigo)) {

            stm.setString(1, codigo);
            try (ResultSet res = stm.executeQuery()) {
                return res.next();
            }

        } catch (Exception e) {
            throw new RuntimeException("Error al verificar si existe un producto en la DB", e);
        }
    }

    // Grabar un producto en la base de datos
    @Override
    public boolean grabar(Producto producto) {
        // Validar si el código es repetido
        if (existe(producto.getCodigo())) {
            throw new RuntimeException("El código del producto ya existe en la base de datos");
        }

        // Insertar el nuevo producto
        try (Connection conn = DriverManager.getConnection(url, usuario, password);
             PreparedStatement stm = conn.prepareStatement(sqlInsert)) {

            stm.setString(1, producto.getCodigo());
            stm.setString(2, producto.getNombre());
            stm.setString(3, producto.getCategoria());
            stm.setString(4, producto.getMarca());
            stm.setInt(5, producto.getCantidad());
            stm.setDouble(6, producto.getPrecio());
            stm.setString(7, producto.getUnidad());
            stm.setInt(8, producto.getStockMinimo());

            String fecha = producto.getFechaVencimiento();
            if (fecha == null || fecha.isBlank() || fecha.equals("-")) {
                stm.setNull(9, Types.DATE);
            } else {
                stm.setDate(9, Date.valueOf(fecha));
            }

            int noFilas = stm.executeUpdate();
            return noFilas > 0;

        } catch (Exception e) {
            throw new RuntimeException("Error al grabar un nuevo producto en la DB", e);
        }
    }
}
