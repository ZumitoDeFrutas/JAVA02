package bamo;

import bamo.dominio.Medicina;
import bamo.infraestructura.MedicinaRepositorio;
import bamo.presentacion.MedicinaSalida;
import bamo.aplicacion.MedicinaSalidaFactory;
import bamo.aplicacion.MedicinaRepositorioFactory;
import bamo.dominio.Configuracion;

import java.util.List;

public class App {

   public static void main(String[] args) {

      Configuracion config = Configuracion.get();

      MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
         config.getTipoArchivo(),
         config.getNombreArchivo()
      );

      List<Medicina> lista = repo.getAll();

     MedicinaSalidaFactory factory = new MedicinaSalidaFactory(config.getTipoSalida());
     MedicinaSalida salida = factory.get(config.getTipoSalida());salida.show(lista);
     salida.show(lista);
   }
}
