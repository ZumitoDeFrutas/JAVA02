package bamo.presentacion;

import bamo.dominio.Producto;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class ProductoVentana implements ProductoSalida {
   // Atributos
   private String titulo;
   private int largo;
   private int alto;

   // Constructor
   public ProductoVentana(String titulo, int largo, int alto) {
      this.titulo = titulo;
      this.largo = largo;
      this.alto = alto;
   }

   // Métodos
   @Override
   public void show(List<Producto> lista) {
      SwingUtilities.invokeLater(() -> dibujar(lista));
   }

   private void dibujar(List<Producto> lista) {
      JFrame ventana = new JFrame(titulo);
      ventana.setSize(largo, alto);
      ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      ventana.setLocationRelativeTo(null);

      // Formulario a la izquierda
      ProductoFormulario formulario = new ProductoFormulario();
      JPanel izquierda = new JPanel();
      izquierda.add(formulario.getPanel());
      ventana.add(izquierda, BorderLayout.WEST);

      // Tabla de productos a la derecha
      ProductoTabla tabla = new ProductoTabla(lista);
      ventana.add(tabla.getPanel(), BorderLayout.CENTER);

      ventana.setVisible(true);
   }
}
