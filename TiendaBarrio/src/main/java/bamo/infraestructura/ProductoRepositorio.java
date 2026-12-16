package bamo.infraestructura;

import bamo.dominio.Producto;
import java.util.List;

public interface ProductoRepositorio{
    List<Producto> getAll();
}
