package IGU;

import hotel.Habitacion;
import hotel.Hotel;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;

public class VentanaHabitaciones extends javax.swing.JFrame {

    private Hotel hotel;

    public VentanaHabitaciones(Hotel hotel) {
        initComponents();
        this.hotel = hotel;
        setTitle("Habitaciones");

        spinnerHab.setModel(new SpinnerNumberModel(1, 1, 10, 1));
        cargarHabitaciones();
    }
 
private void cargarHabitaciones() {
        panelGrid.removeAll();
        panelGrid.setLayout(new GridLayout(2, 5, 10, 10));

        for (int i = 0; i < hotel.listaHabitaciones.size(); i++) {
            Habitacion h = hotel.listaHabitaciones.elementAt(i);
            String estado = h.disponible ? "Disponible" : "No disponible";
            JLabel lbl = new JLabel("<html><center><b>Habitación " + h.numeroHabitacion
                    + "</b><br>" + estado + "</center></html>", SwingConstants.CENTER);
            lbl.setBorder(BorderFactory.createEtchedBorder());
            panelGrid.add(lbl);
        }

        panelGrid.revalidate();
        panelGrid.repaint();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelGrid = new javax.swing.JPanel();
        spinnerHab = new javax.swing.JSpinner();
        btnAceptar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        javax.swing.GroupLayout panelGridLayout = new javax.swing.GroupLayout(panelGrid);
        panelGrid.setLayout(panelGridLayout);
        panelGridLayout.setHorizontalGroup(
            panelGridLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        panelGridLayout.setVerticalGroup(
            panelGridLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 338, Short.MAX_VALUE)
        );

        btnAceptar.setText("Aceptar");
        btnAceptar.addActionListener(this::btnAceptarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelGrid, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addComponent(spinnerHab, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAceptar)
                .addGap(70, 70, 70))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelGrid, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAceptar)
                    .addComponent(spinnerHab, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAceptarActionPerformed
        int numHab = (int) spinnerHab.getValue();
        if (hotel.buscarHabitacionOcupada(numHab)) {
            JOptionPane.showMessageDialog(this, "La habitación está ocupada", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
        } else {
            dispose();
            VentanaIngreso ventIng = new VentanaIngreso(hotel, numHab);
            ventIng.setVisible(true);
            ventIng.setLocationRelativeTo(null);
        }
    }//GEN-LAST:event_btnAceptarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAceptar;
    private javax.swing.JPanel panelGrid;
    private javax.swing.JSpinner spinnerHab;
    // End of variables declaration//GEN-END:variables
}
