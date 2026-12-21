
package bamo.infraestructura;

import bamo.dominio.Medicina;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class MedicinaRepositorioDB implements MedicinaRepositorio {

    // Atributos
    private String DB_Database;
    private String DB_User;
    private String DB_Password;
    private String sqlConsutl = "Select codigo, nombre, laboratorio from medicina;";

    // Constructor
    public MedicinaRepositorioDB(String DB_Database, String DB_User, String DB_Password) {
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // Métodos
    @Override
    public List<Medicina> getAll() {
        try{
           conection conn = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
           Statement stm = conn.getStatement(this.sqlConsulta);
           ResulSet res = stm.executeQuery();
           
           While(res.next()) {
              Medicina medicina = new Medicina(
                 res.String("codigo"),
                 res.String("nombre"),
                 res.String("laboratorio")
              );
              lista.add(medicina)
           }
           
        } catch ( Exception e ) {
           String mensaje = "Error al consultar la base de datos";
           throw new RuntimeException(mensaje, e);
        }

        // TODO: implementar el código para la base de datos
        List<Medicina> lista = new ArrayList<>();

        return lista;
    }
}
