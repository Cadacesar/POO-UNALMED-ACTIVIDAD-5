package IGU;

import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import nomina.Empleado;
import nomina.ListaEmpleados;

public class VentanaAgregarEmpleado extends javax.swing.JFrame {

    private ListaEmpleados lista;

    public VentanaAgregarEmpleado(ListaEmpleados lista) {
        initComponents();
        this.lista = lista;
        setTitle("Agregar Empleado");

        // Configura el JSpinner de 1 a 31
        SpinnerNumberModel modeloSpinner = new SpinnerNumberModel(30, 1, 31, 1);
        spinnerDias.setModel(modeloSpinner);
        radioMasculino.setSelected(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grupoGenero = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        input1 = new javax.swing.JTextField();
        subtittle1 = new javax.swing.JLabel();
        subtittle2 = new javax.swing.JLabel();
        input2 = new javax.swing.JTextField();
        comboCargo = new javax.swing.JComboBox<>();
        subtittle3 = new javax.swing.JLabel();
        radioMasculino = new javax.swing.JRadioButton();
        radioFemenino = new javax.swing.JRadioButton();
        subtittle4 = new javax.swing.JLabel();
        inputSalario = new javax.swing.JTextField();
        spinnerDias = new javax.swing.JSpinner();
        subtittle5 = new javax.swing.JLabel();
        inputOtros = new javax.swing.JTextField();
        subtittle6 = new javax.swing.JLabel();
        subtittle7 = new javax.swing.JLabel();
        subtittle8 = new javax.swing.JLabel();
        inputSalud = new javax.swing.JTextField();
        subtittle9 = new javax.swing.JLabel();
        inputPensiones = new javax.swing.JTextField();
        btn1 = new javax.swing.JButton();
        btn2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        subtittle1.setText("Nombre:");

        subtittle2.setText("Apellidos:");

        comboCargo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Directivo", "Estratégico", "Operativo" }));

        subtittle3.setText("Perfil:");

        grupoGenero.add(radioMasculino);
        radioMasculino.setText("Masculino");

        grupoGenero.add(radioFemenino);
        radioFemenino.setText("Femenino");

        subtittle4.setText("Salario por día:");

        subtittle5.setText("Días trabajados:");

        inputOtros.addActionListener(this::inputOtrosActionPerformed);

        subtittle6.setText("Otros ingresos:");

        subtittle7.setText("Género:");

        subtittle8.setText("Pagos por salud:");

        inputSalud.addActionListener(this::inputSaludActionPerformed);

        subtittle9.setText("Pagos por pensión:");

        inputPensiones.addActionListener(this::inputPensionesActionPerformed);

        btn1.setText("Agregar");
        btn1.addActionListener(this::btn1ActionPerformed);

        btn2.setText("Borrar");
        btn2.addActionListener(this::btn2ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(subtittle9)
                        .addGap(18, 18, 18)
                        .addComponent(inputPensiones, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(subtittle2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(subtittle3))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(input2, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(comboCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(subtittle1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(input1, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(75, 75, 75))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(subtittle5)
                            .addComponent(subtittle4)
                            .addComponent(subtittle6)
                            .addComponent(subtittle7)
                            .addComponent(subtittle8))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(radioFemenino, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(radioMasculino, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(31, 31, 31)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(spinnerDias, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(inputOtros, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 1, Short.MAX_VALUE)
                                        .addComponent(inputSalud, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(inputSalario, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGap(62, 62, 62))))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addComponent(btn1)
                .addGap(42, 42, 42)
                .addComponent(btn2)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(input1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(subtittle1))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(input2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(subtittle2))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(subtittle3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(subtittle7)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(radioMasculino)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(radioFemenino)))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(subtittle4, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(inputSalario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(spinnerDias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(subtittle5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(inputOtros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(subtittle6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(subtittle8)
                    .addComponent(inputSalud, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(subtittle9)
                    .addComponent(inputPensiones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn1)
                    .addComponent(btn2))
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void inputOtrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputOtrosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_inputOtrosActionPerformed

    private void inputSaludActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputSaludActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_inputSaludActionPerformed

    private void inputPensionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputPensionesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_inputPensionesActionPerformed

    private void btn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn1ActionPerformed
        try {
            String nombre = input1.getText();
            String apellidos = input2.getText();
            String cargo = (String) comboCargo.getSelectedItem();
            String genero = radioMasculino.isSelected() ? "Masculino" : "Femenino";
            double salarioDia = Double.parseDouble(inputSalario.getText());
            int dias = (int) spinnerDias.getValue();
            double otros = Double.parseDouble(inputOtros.getText());
            double salud = Double.parseDouble(inputSalud.getText());
            double pensiones = Double.parseDouble(inputPensiones.getText());

            if (nombre.isEmpty() || apellidos.isEmpty()) {
                throw new Exception("El nombre y los apellidos son obligatorios.");
            }

            Empleado e = new Empleado(nombre, apellidos, cargo, genero, salarioDia, dias, otros, salud, pensiones);
            lista.agregarEmpleado(e);

            JOptionPane.showMessageDialog(this, "El empleado ha sido agregado", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Campo nulo o error en formato de número", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn1ActionPerformed

    private void btn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn2ActionPerformed
        limpiarCampos();
    }                                    

    private void limpiarCampos() {
        input1.setText("");
        input2.setText("");
        inputSalario.setText("");
        spinnerDias.setValue(30);
        inputOtros.setText("");
        inputSalud.setText("");
        inputPensiones.setText("");
    }//GEN-LAST:event_btn2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn1;
    private javax.swing.JButton btn2;
    private javax.swing.JComboBox<String> comboCargo;
    private javax.swing.ButtonGroup grupoGenero;
    private javax.swing.JTextField input1;
    private javax.swing.JTextField input2;
    private javax.swing.JTextField inputOtros;
    private javax.swing.JTextField inputPensiones;
    private javax.swing.JTextField inputSalario;
    private javax.swing.JTextField inputSalud;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JRadioButton radioFemenino;
    private javax.swing.JRadioButton radioMasculino;
    private javax.swing.JSpinner spinnerDias;
    private javax.swing.JLabel subtittle1;
    private javax.swing.JLabel subtittle2;
    private javax.swing.JLabel subtittle3;
    private javax.swing.JLabel subtittle4;
    private javax.swing.JLabel subtittle5;
    private javax.swing.JLabel subtittle6;
    private javax.swing.JLabel subtittle7;
    private javax.swing.JLabel subtittle8;
    private javax.swing.JLabel subtittle9;
    // End of variables declaration//GEN-END:variables
}