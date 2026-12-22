package bamo;

import bamo.aplicacion.ProductoRepositorioFactory;
import bamo.aplicacion.ProductoSalidaFactory;
import bamo.dominio.Configuracion;
import bamo.dominio.Producto;
import bamo.infraestructura.ProductoRepositorio;
import bamo.presentacion.ProductoSalida;
import java.util.List;

public class App {
   public static void main(String[] args) {

      Configuracion config = new Configuracion();
      ProductoRepositorio repo = ProductoRepositorioFactory.get(config);
      List<Producto> lista = repo.getAll();

      ProductoSalida salida = new ProductoSalidaFactory().get(config.getTipoSalida(), repo);
      salida.show(lista);
   }
}
