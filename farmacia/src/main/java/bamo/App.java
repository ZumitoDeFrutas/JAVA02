package bamo;

import bamo.dominio.Medicina;
import bamo.presentacion.MedicinaHTML;
import bamo.infraestructura.MedicinaRepositorio;
import bamo.aplicacion.MedicinaRepositorioFactory;
import bamo.dominio.Configuracion;

import java.util.List;
import java.util.ArrayList;

public class App{
   public static void main(String[] args){
	
        Configuracion config = Configuracion.get();

        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
                                               config.gettipoArchivo(),
                                               config.nombreArchivo());
        List<Medicina> lista = repo.getAll();

       MedicinaHTML html = new MedicinaHTML();
       html.show(lista);

   }
}