package bamo.presentacion;

import bamo.dominio.Producto;
import bamo.infraestructura.ProductoRepositorio;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class ProductoVentana implements ProductoSalida {
   // Atributos
   private ProductoRepositorio repo;
   private String titulo;
   private int largo;
   private int alto;

   // Constructor
   public ProductoVentana(ProductoRepositorio repo, String titulo, int largo, int alto) {
      this.repo = repo;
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
      JFrame ventana = new JFrame(this.titulo);
      ventana.setSize(this.largo, this.alto);
      ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      ventana.setLocationRelativeTo(null);

      // Formulario a la izquierda
      ProductoFormulario formulario = new ProductoFormulario();
      JPanel izquierda = new JPanel(new BorderLayout());
      izquierda.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
      izquierda.add(formulario.getPanel(), BorderLayout.NORTH);
      ventana.add(izquierda, BorderLayout.WEST);

      // Tabla de productos a la derecha
      ProductoTabla tabla = new ProductoTabla(lista);
      ventana.add(tabla.getPanel(), BorderLayout.CENTER);

      // Evento click en la tabla para cargar datos al formulario
      tabla.getTabla().getSelectionModel().addListSelectionListener(
         e -> {
            if (!e.getValueIsAdjusting()) {
               Producto producto = tabla.getProductoSeleccionado();
               if (producto != null) {
                  formulario.cargarDatos(producto);
               }
            }
         }
      );

      // Evento click en el botón Grabar del formulario
      formulario.getBtnGrabar().addActionListener(
         e -> {
            Producto producto = formulario.leerDatos();
            repo.grabar(producto);
         }
      );

      ventana.setVisible(true);
   }
}
