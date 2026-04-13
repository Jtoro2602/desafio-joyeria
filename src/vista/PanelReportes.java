
package vista;
import javax.swing.JOptionPane;
public class PanelReportes extends javax.swing.JPanel {

  
    public PanelReportes() {
        initComponents();
    }

    public javax.swing.JButton getBtnActualizarReporte() {
        return btnActualizarReporte;
    }

    public void setTotalVentas(String valor) {
        lblTotalVentas.setText(valor);
    }

    public void setJoyaMasVendida(String valor) {
        lblJoyaMasVendida.setText(valor);
    }

    public void setClienteTop(String valor) {
        lblClienteTop.setText(valor);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblTotalVentas = new javax.swing.JLabel();
        lblJoyaMasVendida = new javax.swing.JLabel();
        lblClienteTop = new javax.swing.JLabel();
        btnActualizarReporte = new javax.swing.JButton();

        jLabel1.setText("Total de ventas");

        jLabel2.setText("Joya más vendida");

        jLabel3.setText("Cliente con más compras");

        lblTotalVentas.setText("0");

        lblJoyaMasVendida.setText("Sin ventas");

        lblClienteTop.setText("Sin compras");

        btnActualizarReporte.setText("Actualizar Reporte");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnActualizarReporte)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel3)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblClienteTop))
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel1)
                                .addComponent(jLabel2))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblJoyaMasVendida, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lblTotalVentas, javax.swing.GroupLayout.Alignment.TRAILING)))))
                .addContainerGap(156, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(lblTotalVentas))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(lblJoyaMasVendida))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(lblClienteTop))
                .addGap(18, 18, 18)
                .addComponent(btnActualizarReporte)
                .addContainerGap(164, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarReporte;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lblClienteTop;
    private javax.swing.JLabel lblJoyaMasVendida;
    private javax.swing.JLabel lblTotalVentas;
    // End of variables declaration//GEN-END:variables
}
