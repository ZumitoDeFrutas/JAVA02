package bamo.presentacion;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ProductoFormulario {
   // Atributos
   private JPanel panel;

   // Constructor
   public ProductoFormulario() {
      String[] etiquetas = {"Codigo: ", "Producto: ", "Categoria: ", "Marca: ",
         "Cantidad: ", "Precio: ", "Unidad: ", "Stock minimo: ", "Vence: "};

      panel = new JPanel(new GridLayout(0, 2, 5, 5));

      for (String etiqueta : etiquetas) {
         panel.add(new JLabel(etiqueta));
         panel.add(new JTextField(12));
      }

      panel.add(new JButton("Grabar"));
      panel.add(new JButton("Borrar"));
   }

   // Métodos
   public JPanel getPanel() {
      return panel;
   }
}
