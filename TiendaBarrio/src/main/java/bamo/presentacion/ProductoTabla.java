package bamo.presentacion;

import bamo.dominio.Producto;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ProductoTabla {
   // Atributos
   private JScrollPane panel;
   private JTable tabla;
   private List<Producto> lista;

   // Constructor
   public ProductoTabla(List<Producto> lista) {
      this.lista = lista;

      String[] columnas = {"Codigo", "Producto", "Categoria", "Marca",
         "Cantidad", "Precio", "Unidad", "Stock min.", "Vence"};

      DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

      if (lista != null) {
         for (Producto p : lista) {
            Object[] fila = {
               p.getCodigo(), p.getNombre(), p.getCategoria(), p.getMarca(),
               p.getCantidad(), String.format("$%.2f", p.getPrecio()),
               p.getUnidad(), p.getStockMinimo(), p.getFechaVencimiento()
            };
            modelo.addRow(fila);
         }
      }

      this.tabla = new JTable(modelo);
      this.panel = new JScrollPane(tabla);
   }

   // Métodos
   public JScrollPane getPanel() {
      return panel;
   }

   public JTable getTabla() {
      return tabla;
   }

   public Producto getProductoSeleccionado() {
      int fila = tabla.getSelectedRow();
      if (fila == -1 || lista == null) return null;
      int indice = tabla.convertRowIndexToModel(fila);

      return lista.get(indice);
   }
}
