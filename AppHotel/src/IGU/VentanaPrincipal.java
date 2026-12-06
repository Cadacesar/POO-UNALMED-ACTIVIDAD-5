package IGU;

import hotel.Hotel;
import javax.swing.JOptionPane;

public class VentanaPrincipal extends javax.swing.JFrame {

    public Hotel hotel;

    public VentanaPrincipal() {
        initComponents();
        hotel = new Hotel();
        setTitle("Hotel");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        itemConsultar = new javax.swing.JMenuItem();
        itemSalida = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jMenu1.setText("Menú");

        itemConsultar.setText("Consultar habitaciones");
        itemConsultar.addActionListener(this::itemConsultarActionPerformed);
        jMenu1.add(itemConsultar);

        itemSalida.setText("Salida de huéspedes");
        itemSalida.addActionListener(this::itemSalidaActionPerformed);
        jMenu1.add(itemSalida);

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
            .addGap(0, 60, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemConsultarActionPerformed
        VentanaHabitaciones ventHab = new VentanaHabitaciones(hotel);
        ventHab.setVisible(true);
        ventHab.setLocationRelativeTo(null);
    }//GEN-LAST:event_itemConsultarActionPerformed

    private void itemSalidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemSalidaActionPerformed
        try {
            String numTexto = JOptionPane.showInputDialog(this,
                    "Ingrese número de habitación (1 - 10):",
                    "Salida de huéspedes", JOptionPane.QUESTION_MESSAGE);

            if (numTexto == null) {
                return; // Si el usuario presiona Cancelar
            }

            int numHab = Integer.parseInt(numTexto);
            if (numHab < 1 || numHab > 10) {
                JOptionPane.showMessageDialog(this, "El número de habitación debe estar entre 1 y 10", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (hotel.buscarHabitacionOcupada(numHab)) {
                VentanaSalida ventSal = new VentanaSalida(hotel, numHab);
                ventSal.setVisible(true);
                ventSal.setLocationRelativeTo(null);
            } else {
                JOptionPane.showMessageDialog(this, "La habitación ingresada no ha sido ocupada", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Campo nulo o error en formato de número", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_itemSalidaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem itemConsultar;
    private javax.swing.JMenuItem itemSalida;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    // End of variables declaration//GEN-END:variables
}
