package bamo.aplicacion;

import bamo.dominio.Medicina;
import bamo.presentacion.MedicinaConsola;
import bamo.presentacion.MedicinaHTML;
import java.util.List;
import bamo.presentacion.MedicinaSalida;

public class MedicinaSalidaFactory{
   private String tipoSalida;
   public MedicinaSalidaFactory(String tipoSalida){
      this.tipoSalida = tipoSalida;
   }
   public MedicinaSalida get(String tipo){
      switch(tipo){
         case "Consola" -> {return new MedicinaConsola();}
         case "HTML"    -> {return new MedicinaHTML();}
         default        -> {throw new RuntimeException("El tipo de salida no esta disponible");}
      }
   }
}