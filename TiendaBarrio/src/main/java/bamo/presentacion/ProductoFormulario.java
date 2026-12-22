package bamo.presentacion;

import bamo.dominio.Producto;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ProductoFormulario {
   // Atributos
   private JPanel panel;

   private JTextField txtCodigo;
   private JTextField txtNombre;
   private JTextField txtCategoria;
   private JTextField txtMarca;
   private JTextField txtCantidad;
   private JTextField txtPrecio;
   private JTextField txtUnidad;
   private JTextField txtStockMinimo;
   private JTextField txtFechaVencimiento;

   private JButton btnGrabar;
   private JButton btnBorrar;

   // Constructor
   public ProductoFormulario() {
      this.txtCodigo = new JTextField(12);
      this.txtNombre = new JTextField(12);
      this.txtCategoria = new JTextField(12);
      this.txtMarca = new JTextField(12);
      this.txtCantidad = new JTextField(12);
      this.txtPrecio = new JTextField(12);
      this.txtUnidad = new JTextField(12);
      this.txtStockMinimo = new JTextField(12);
      this.txtFechaVencimiento = new JTextField(12);

      this.btnGrabar = new JButton("Grabar");
      this.btnBorrar = new JButton("Borrar");

      panel = new JPanel(new GridLayout(0, 2, 5, 5));

      panel.add(new JLabel("Codigo: "));
      panel.add(txtCodigo);

      panel.add(new JLabel("Producto: "));
      panel.add(txtNombre);

      panel.add(new JLabel("Categoria: "));
      panel.add(txtCategoria);

      panel.add(new JLabel("Marca: "));
      panel.add(txtMarca);

      panel.add(new JLabel("Cantidad: "));
      panel.add(txtCantidad);

      panel.add(new JLabel("Precio: "));
      panel.add(txtPrecio);

      panel.add(new JLabel("Unidad: "));
      panel.add(txtUnidad);

      panel.add(new JLabel("Stock minimo: "));
      panel.add(txtStockMinimo);

      panel.add(new JLabel("Vence: "));
      panel.add(txtFechaVencimiento);

      panel.add(btnGrabar);
      panel.add(btnBorrar);
   }

   // Métodos getters
   public JPanel getPanel() {
      return panel;
   }

   public JButton getBtnGrabar() {
      return btnGrabar;
   }

   public JButton getBtnBorrar() {
      return btnBorrar;
   }

   // Método para leer datos del formulario
   public Producto leerDatos() {
      String codigo = this.txtCodigo.getText();
      String nombre = this.txtNombre.getText();
      String categoria = this.txtCategoria.getText();
      String marca = this.txtMarca.getText();
      int cantidad = Integer.parseInt(this.txtCantidad.getText().trim());
      double precio = Double.parseDouble(this.txtPrecio.getText().trim());
      String unidad = this.txtUnidad.getText();
      int stockMinimo = Integer.parseInt(this.txtStockMinimo.getText().trim());
      String fechaVencimiento = this.txtFechaVencimiento.getText();

      return new Producto(codigo, nombre, categoria, marca, cantidad, precio, unidad, stockMinimo, fechaVencimiento);
   }

   // Método para cargar datos al formulario
   public void cargarDatos(Producto producto) {
      this.txtCodigo.setText(producto.getCodigo());
      this.txtNombre.setText(producto.getNombre());
      this.txtCategoria.setText(producto.getCategoria());
      this.txtMarca.setText(producto.getMarca());
      this.txtCantidad.setText(String.valueOf(producto.getCantidad()));
      this.txtPrecio.setText(String.valueOf(producto.getPrecio()));
      this.txtUnidad.setText(producto.getUnidad());
      this.txtStockMinimo.setText(String.valueOf(producto.getStockMinimo()));
      this.txtFechaVencimiento.setText(String.valueOf(producto.getFechaVencimiento()));
   }
}
