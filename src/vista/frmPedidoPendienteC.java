package vista;

import javax.swing.JButton;
import javax.swing.JTable;

public class frmPedidoPendienteC extends javax.swing.JInternalFrame {

    public frmPedidoPendienteC() {
        initComponents();
    }

    public JTable getTblPedidoPendiente() {
        return tblPedidoPendiente;
    }

    public void setTblPedidoPendiente(JTable tblPedidoPendiente) {
        this.tblPedidoPendiente = tblPedidoPendiente;
    }

    public JButton getBtnActualizarPP() {
        return BtnActualizarPP;
    }

    public void setBtnActualizarPP(JButton BtnActualizarPP) {
        this.BtnActualizarPP = BtnActualizarPP;
    }
    
    

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPedidoPendiente = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        BtnActualizarPP = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setMaximumSize(new java.awt.Dimension(1087, 646));
        setMinimumSize(new java.awt.Dimension(1087, 646));
        setPreferredSize(new java.awt.Dimension(1087, 646));

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 204));
        jLabel1.setText("¡TUS PEDIDOS PENDIENTES!");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, -1, -1));

        tblPedidoPendiente.setBackground(new java.awt.Color(153, 153, 153));
        tblPedidoPendiente.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        tblPedidoPendiente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Referencia", "Menú", "Platillo", "Medio de pago", "Precio", "Estado"
            }
        ));
        jScrollPane1.setViewportView(tblPedidoPendiente);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 1030, 310));

        jPanel2.setBackground(new java.awt.Color(51, 153, 255));

        BtnActualizarPP.setBackground(new java.awt.Color(204, 102, 0));
        BtnActualizarPP.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        BtnActualizarPP.setText("ACTUALIZAR PEDIDOS PENDIENTES");
        BtnActualizarPP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnActualizarPPActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(BtnActualizarPP, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(22, 22, 22))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(544, Short.MAX_VALUE)
                .addComponent(BtnActualizarPP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 0, 300, 600));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnActualizarPPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnActualizarPPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnActualizarPPActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnActualizarPP;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPedidoPendiente;
    // End of variables declaration//GEN-END:variables
}
