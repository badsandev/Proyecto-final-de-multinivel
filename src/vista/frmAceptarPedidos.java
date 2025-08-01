
package vista;

import javax.swing.JButton;
import javax.swing.JTable;

public class frmAceptarPedidos extends javax.swing.JInternalFrame {


    public frmAceptarPedidos() {
        initComponents();
    }

    public JButton getBtnAceptarPedido() {
        return btnAceptarPedido;
    }

    public void setBtnAceptarPedido(JButton btnAceptarPedido) {
        this.btnAceptarPedido = btnAceptarPedido;
    }

    public JButton getBtnDescartar() {
        return btnDescartar;
    }

    public void setBtnDescartar(JButton btnDescartar) {
        this.btnDescartar = btnDescartar;
    }

    public JTable getTblPedidos() {
        return tblPedidos;
    }

    public void setTblPedidos(JTable tblPedidos) {
        this.tblPedidos = tblPedidos;
    }

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCliente = new javax.swing.JPanel();
        btnDescartar = new javax.swing.JButton();
        title1 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblPedidos = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        btnAceptarPedido = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setMaximumSize(new java.awt.Dimension(1060, 645));
        setMinimumSize(new java.awt.Dimension(1060, 645));
        setPreferredSize(new java.awt.Dimension(1060, 645));

        pnlCliente.setBackground(new java.awt.Color(0, 0, 0));
        pnlCliente.setMaximumSize(new java.awt.Dimension(1010, 550));
        pnlCliente.setMinimumSize(new java.awt.Dimension(1010, 550));
        pnlCliente.setPreferredSize(new java.awt.Dimension(1010, 550));
        pnlCliente.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnDescartar.setBackground(new java.awt.Color(204, 0, 0));
        btnDescartar.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnDescartar.setForeground(new java.awt.Color(255, 255, 255));
        btnDescartar.setText("DESCARTAR");
        btnDescartar.setBorderPainted(false);
        btnDescartar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnDescartar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescartarActionPerformed(evt);
            }
        });
        pnlCliente.add(btnDescartar, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 550, 190, 30));

        title1.setBackground(new java.awt.Color(51, 153, 255));
        title1.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        title1.setForeground(new java.awt.Color(51, 153, 255));
        title1.setText("¡Pedidos por aceptar!");
        pnlCliente.add(title1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 90, 570, 90));

        tblPedidos.setBackground(new java.awt.Color(102, 102, 102));
        tblPedidos.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        tblPedidos.setForeground(new java.awt.Color(153, 153, 153));
        tblPedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Referencia", "Fecha", "Hora", "Cliente", "Dirección", "Platillo", "Cantidad", "Medio de pago", "Total a pagar"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, true, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPedidos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblPedidos.getTableHeader().setReorderingAllowed(false);
        jScrollPane3.setViewportView(tblPedidos);

        pnlCliente.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 240, 1020, 290));

        jPanel2.setBackground(new java.awt.Color(51, 153, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/eat_1624243 (1).png"))); // NOI18N
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -30, 260, 250));

        pnlCliente.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 290, 660));

        btnAceptarPedido.setBackground(new java.awt.Color(51, 255, 0));
        btnAceptarPedido.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnAceptarPedido.setText("ACEPTAR PEDIDO");
        btnAceptarPedido.setBorderPainted(false);
        btnAceptarPedido.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnAceptarPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAceptarPedidoActionPerformed(evt);
            }
        });
        pnlCliente.add(btnAceptarPedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 550, 190, 30));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/food_13999331.png"))); // NOI18N
        pnlCliente.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 550, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/food_13999388.png"))); // NOI18N
        pnlCliente.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 550, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlCliente, javax.swing.GroupLayout.DEFAULT_SIZE, 1042, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnlCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDescartarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescartarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDescartarActionPerformed

    private void btnAceptarPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAceptarPedidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAceptarPedidoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAceptarPedido;
    private javax.swing.JButton btnDescartar;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JPanel pnlCliente;
    private javax.swing.JTable tblPedidos;
    private javax.swing.JLabel title1;
    // End of variables declaration//GEN-END:variables
}
