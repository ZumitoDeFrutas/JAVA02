package bamo;

import bamo.dominio.Medicina;
import bamo.dominio.Configuracion;
import bamo.infraestructura.MedicinaRepositorio;
import bamo.presentacion.MedicinaSalida;
import bamo.aplicacion.MedicinaRepositorioFactory;
import bamo.aplicacion.MedicinaSalidaFactory;
import java.util.ArrayList;
import java.util.List;

public class App {

   public static void main(String[] args) {
      Configuracion config = new Configuracion();
      MedicinaRepositorio repo = MedicinaRepositorioFactory.get(config);
      List<Medicina> lista = repo.getAll();
      MedicinaSalida salida = MedicinaSalidaFactory.get(config.getTipoSalida());
      salida.show(lista);
   }
}