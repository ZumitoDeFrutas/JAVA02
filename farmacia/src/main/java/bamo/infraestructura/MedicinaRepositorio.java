package bamo.infraestructura;

import java.util.List;
import bamo.dominio.Medicina;

public interface MedicinaRepositorio{

   public List<Medicina> getAll();

}