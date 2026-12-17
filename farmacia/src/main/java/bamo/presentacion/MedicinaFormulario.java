package bamo.presentacion;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MedicinaFormulario {
   // Atributos
   private JPanel panel;

   // Constructor
   public MedicinaFormulario() {
      JLabel lblCodigo = new JLabel("Codigo: ");
      JTextField txtCodigo = new JTextField(12);

      JLabel lblNombre = new JLabel("Medicina: ");
      JTextField txtNombre = new JTextField(12);

      JLabel lblLaboratorio = new JLabel("Laboratorio: ");
      JTextField txtLaboratorio = new JTextField(12);

      JButton btnGrabar = new JButton("Grabar");
      JButton btnBorrar = new JButton("Borrar");

      panel = new JPanel(new GridLayout(0, 2, 5, 5));

      panel.add(lblCodigo);
      panel.add(txtCodigo);

      panel.add(lblNombre);
      panel.add(txtNombre);

      panel.add(lblLaboratorio);
      panel.add(txtLaboratorio);

      panel.add(btnGrabar);
      panel.add(btnBorrar);
   }

   // Métodos
   public JPanel getPanel() {
      return panel;
   }
}