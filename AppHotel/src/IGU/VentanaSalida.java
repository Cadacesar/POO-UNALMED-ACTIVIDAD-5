package IGU;

import hotel.Habitacion;
import hotel.Hotel;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class VentanaSalida extends javax.swing.JFrame {

    private Hotel hotel;
    private int numeroHabitacion;
    private Habitacion habitacionOcupada;

    public VentanaSalida(Hotel hotel, int numeroHabitacion) {
        initComponents();
        this.hotel = hotel;
        this.numeroHabitacion = numeroHabitacion;
        this.habitacionOcupada = hotel.listaHabitaciones.elementAt(numeroHabitacion - 1);

        setTitle("Salida huéspedes");
        salHab.setText("Habitación: " + numeroHabitacion);
        salFechaIng.setText("Fecha de ingreso: " + hotel.buscarFechaIngresoHabitacion(numeroHabitacion));
        btnRegistrar.setEnabled(false); // Deshabilitado hasta calcular correctamente
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        salHab = new javax.swing.JLabel();
        salFechaIng = new javax.swing.JTextField();
        subtittle1 = new javax.swing.JLabel();
        subtittle2 = new javax.swing.JLabel();
        salDias = new javax.swing.JLabel();
        inputFechaSal = new javax.swing.JTextField();
        salTotal = new javax.swing.JLabel();
        btnCalcular = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        salHab.setText("Habitación: ");

        subtittle1.setText("Fecha de ingreso:");

        subtittle2.setText("Fecha de salida:");

        salDias.setText("Cantidad de días:");

        salTotal.setText("Total: $");

        btnCalcular.setText("Calcular");
        btnCalcular.addActionListener(this::btnCalcularActionPerformed);

        btnRegistrar.setText("Registrar Salida");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(subtittle1)
                                    .addComponent(subtittle2))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(salFechaIng, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(inputFechaSal, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(salHab, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(salDias, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(salTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(105, 105, 105)
                        .addComponent(btnCalcular))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addComponent(btnRegistrar)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(salHab)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(subtittle1)
                    .addComponent(salFechaIng, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(subtittle2)
                    .addComponent(inputFechaSal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCalcular)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addComponent(salDias)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(salTotal)
                .addGap(18, 18, 18)
                .addComponent(btnRegistrar)
                .addGap(28, 28, 28))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularActionPerformed
        String fechaS = inputFechaSal.getText();
        SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
        formatoFecha.setLenient(false);

        try {
            Date fechaSalida = formatoFecha.parse(fechaS);
            Date fechaIngreso = habitacionOcupada.huesped.fechaIngreso;

            if (fechaSalida.compareTo(fechaIngreso) > 0) {
                habitacionOcupada.huesped.fechaSalida = fechaSalida;
                int dias = habitacionOcupada.huesped.obtenerDiasAlojamiento();
                double total = dias * habitacionOcupada.precioDia;

                salDias.setText("Cantidad de días: " + dias);
                salTotal.setText("Total: $" + String.format("%.2f", total));
                btnRegistrar.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(this, "La fecha de salida es menor o igual que la de ingreso", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "La fecha no está en el formato solicitado (aaaa-mm-dd)", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnCalcularActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        habitacionOcupada.huesped = null;
        habitacionOcupada.disponible = true;
        JOptionPane.showMessageDialog(this, "Se ha registrado la salida del huésped", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }//GEN-LAST:event_btnRegistrarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCalcular;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JTextField inputFechaSal;
    private javax.swing.JLabel salDias;
    private javax.swing.JTextField salFechaIng;
    private javax.swing.JLabel salHab;
    private javax.swing.JLabel salTotal;
    private javax.swing.JLabel subtittle1;
    private javax.swing.JLabel subtittle2;
    // End of variables declaration//GEN-END:variables
}
