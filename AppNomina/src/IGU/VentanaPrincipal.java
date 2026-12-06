package IGU;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import nomina.ListaEmpleados;

public class VentanaPrincipal extends javax.swing.JFrame {

    public ListaEmpleados empleados;

    public VentanaPrincipal() {
        initComponents();
        empleados = new ListaEmpleados();
        setTitle("Nómina");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        itemAgregar = new javax.swing.JMenuItem();
        itemCalcular = new javax.swing.JMenuItem();
        itemGuardar = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jMenu1.setText("Menú");

        itemAgregar.setText("Agregar empleado");
        itemAgregar.addActionListener(this::itemAgregarActionPerformed);
        jMenu1.add(itemAgregar);

        itemCalcular.setText("Calcular nómina");
        itemCalcular.addActionListener(this::itemCalcularActionPerformed);
        jMenu1.add(itemCalcular);

        itemGuardar.setText("Guardar archivo");
        itemGuardar.addActionListener(this::itemGuardarActionPerformed);
        jMenu1.add(itemGuardar);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 69, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemGuardarActionPerformed
        JFileChooser fc = new JFileChooser();
        fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int respuesta = fc.showOpenDialog(this);

        if (respuesta == JFileChooser.APPROVE_OPTION) {
            File directorioElegido = fc.getSelectedFile();
            try {
                String contenido = empleados.convertirTexto();
                File file = new File(directorioElegido.getAbsolutePath() + File.separator + "Nómina.txt");
                file.createNewFile();
                FileWriter fw = new FileWriter(file);
                BufferedWriter bw = new BufferedWriter(fw);
                bw.write(contenido);
                bw.close();

                JOptionPane.showMessageDialog(this,
                        "El archivo Nómina.txt se ha creado en:\n" + directorioElegido.getAbsolutePath(),
                        "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Error al guardar el archivo: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_itemGuardarActionPerformed

    private void itemAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemAgregarActionPerformed
        VentanaAgregarEmpleado ventAgregar = new VentanaAgregarEmpleado(empleados);
        ventAgregar.setVisible(true);
        ventAgregar.setLocationRelativeTo(null);
    }//GEN-LAST:event_itemAgregarActionPerformed

    private void itemCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCalcularActionPerformed
        VentanaNomina ventNomina = new VentanaNomina(empleados);
        ventNomina.setVisible(true);
        ventNomina.setLocationRelativeTo(null);
    }//GEN-LAST:event_itemCalcularActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem itemAgregar;
    private javax.swing.JMenuItem itemCalcular;
    private javax.swing.JMenuItem itemGuardar;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    // End of variables declaration//GEN-END:variables
}
