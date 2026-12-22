package bamo.infraestructura;

import bamo.dominio.Producto;
import java.util.List;

public interface ProductoRepositorio{
    public List<Producto> getAll();
    public boolean grabar(Producto producto);
}
