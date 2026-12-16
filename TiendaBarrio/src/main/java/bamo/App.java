package bamo;

import bamo.aplicacion.ConfiguracionFactory;
import bamo.aplicacion.ProductoRepositorioFactory;
import bamo.aplicacion.ProductoSalidaFactory;
import bamo.dominio.Configuracion;
import bamo.dominio.Producto;
import bamo.infraestructura.ProductoRepositorio;
import bamo.presentacion.ProductoSalida;
import java.util.List;

public class App {
   public static void main(String[] args) {

      Configuracion config = new ConfiguracionFactory().get();

      ProductoRepositorio repo = new ProductoRepositorioFactory()
      .get(config.getTipoArchivo(), config.getNombreArchivo());
      List<Producto> lista = repo.getAll();

      ProductoSalida salida = new ProductoSalidaFactory().get(config.getTipoSalida());
      salida.show(lista);
   }
}
