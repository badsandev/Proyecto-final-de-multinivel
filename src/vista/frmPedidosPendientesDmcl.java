
package vista;

import javax.swing.JButton;
import javax.swing.JTable;

public class frmPedidosPendientesDmcl extends javax.swing.JInternalFrame {

    public frmPedidosPendientesDmcl() {
        initComponents();
    }

    public JButton getBtnAsignar() {
        return btnAsignar;
    }

    public void setBtnAsignar(JButton btnAsignar) {
        this.btnAsignar = btnAsignar;
    }

    public JTable getTblPedidoP() {
        return tblPedidoP1;
    }

    public void setTblPedidoP(JTable tblPedidoP) {
        this.tblPedidoP1 = tblPedidoP;
    }

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCliente = new javax.swing.JPanel();
        btnAsignar = new javax.swing.JButton();
        title1 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblPedidoP1 = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setMaximumSize(new java.awt.Dimension(1087, 646));
        setMinimumSize(new java.awt.Dimension(1087, 646));

        pnlCliente.setBackground(new java.awt.Color(0, 0, 0));
        pnlCliente.setMaximumSize(new java.awt.Dimension(1010, 550));
        pnlCliente.setMinimumSize(new java.awt.Dimension(1010, 550));
        pnlCliente.setPreferredSize(new java.awt.Dimension(1010, 550));
        pnlCliente.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnAsignar.setBackground(new java.awt.Color(51, 255, 0));
        btnAsignar.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnAsignar.setText("ACEPTAR");
        btnAsignar.setBorderPainted(false);
        btnAsignar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnAsignar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsignarActionPerformed(evt);
            }
        });
        pnlCliente.add(btnAsignar, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 540, 190, 30));

        title1.setBackground(new java.awt.Color(204, 204, 0));
        title1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        title1.setForeground(new java.awt.Color(204, 204, 204));
        title1.setText("¡PEDIDOS POR ACEPTAR!");
        pnlCliente.add(title1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 120, 430, 80));

        tblPedidoP1.setBackground(new java.awt.Color(204, 204, 204));
        tblPedidoP1.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        tblPedidoP1.setForeground(new java.awt.Color(153, 153, 153));
        tblPedidoP1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Referencia", "Fecha", "Hora", "Dirección", "Nombre cliente", "Teléfono cliente", "Menú ", "Cantidad", "Medio de pago", "Total a pagar"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPedidoP1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblPedidoP1.getTableHeader().setReorderingAllowed(false);
        jScrollPane3.setViewportView(tblPedidoP1);

        pnlCliente.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 1050, 320));

        jPanel2.setBackground(new java.awt.Color(51, 153, 255));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 280, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 620, Short.MAX_VALUE)
        );

        pnlCliente.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 280, 620));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlCliente, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1075, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlCliente, javax.swing.GroupLayout.DEFAULT_SIZE, 604, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAsignarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAsignarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAsignar;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JPanel pnlCliente;
    private javax.swing.JTable tblPedidoP1;
    private javax.swing.JLabel title1;
    // End of variables declaration//GEN-END:variables
}
