package bamo;

import bamo.dominio.Medicina;
import bamo.dominio.Configuracion;
import bamo.infraestructura.MedicinaRepositorio;
import bamo.presentacion.MedicinaSalida;
import bamo.aplicacion.ConfiguracionFactory;
import bamo.aplicacion.MedicinaRepositorioFactory;
import bamo.aplicacion.MedicinaSalidaFactory;

import java.util.List;

public class App {

   public static void main(String[] args) {

      Configuracion config = ConfiguracionFactory.get();

      MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
         config.getTipoArchivo(),
         config.getNombreArchivo()
      );

      List<Medicina> lista = repo.getAll();

      MedicinaSalidaFactory factory = new MedicinaSalidaFactory();
      MedicinaSalida salida = factory.get(config.getTipoSalida());
      salida.show(lista);
   }
}