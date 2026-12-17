package bamo.presentacion;

import bamo.dominio.Medicina;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class MedicinaVentana implements MedicinaSalida {
  // Atributos
  private String titulo;
  private int largo;
  private int alto;

  // Constructores
  public MedicinaVentana(String titulo, int largo, int alto) {
    this.titulo = titulo;
    this.largo = largo;
    this.alto = alto;
  }

  // Métodos
  @Override
  public void show(List<Medicina> lista) {
    SwingUtilities.invokeLater(() -> dibujar(lista));
  }

  private void dibujar(List<Medicina> lista) {
    JFrame ventana = new JFrame(titulo);
    // Configurar la geometria de la ventana
    ventana.setSize(largo, alto);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    ventana.setLocationRelativeTo(null);

    // Formulario a la izquierda
    MedicinaFormulario formulario = new MedicinaFormulario();
    JPanel izquierda = new JPanel();
    izquierda.add(formulario.getPanel());
    ventana.add(izquierda, BorderLayout.WEST);

    // Tabla de medicinas a la derecha
    MedicinaTabla tabla = new MedicinaTabla(lista);
    ventana.add(tabla.getPanel(), BorderLayout.CENTER);

    ventana.setVisible(true);
  }
}