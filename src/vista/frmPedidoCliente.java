
package vista;

import javax.swing.*;


public class frmPedidoCliente extends javax.swing.JInternalFrame {

    public frmPedidoCliente() {
        initComponents();
    }

    public JButton getBtnConfirmarPedido() {
        return btnConfirmarPedido;
    }

    public JButton getBtnpdf() {
        return btnpdf;
    }

    public void setBtnpdf(JButton btnpdf) {
        this.btnpdf = btnpdf;
    }

    public JPanel getPnlPDF() {
        return pnlPDF;
    }

    public void setPnlPDF(JPanel pnlPDF) {
        this.pnlPDF = pnlPDF;
    }
    
    

    public void setBtnConfirmarPedido(JButton btnConfirmarPedido) {
        this.btnConfirmarPedido = btnConfirmarPedido;
    }

    public JButton getBtnNuevoPlatillo() {
        return btnNuevoPlatillo;
    }

    public JLabel getLblTotal() {
        return lblTotal;
    }

    public void setLblTotal(JLabel lblTotal) {
        this.lblTotal = lblTotal;
    }
    
    

    public void setBtnNuevoPlatillo(JButton btnNuevoPlatillo) {
        this.btnpdf = btnNuevoPlatillo;
    }

    public JComboBox<String> getCmMedioPago() {
        return cmMedioPago;
    }

    public void setCmMedioPago(JComboBox<String> cmMedioPago) {
        this.cmMedioPago = cmMedioPago;
    }

    public JComboBox<String> getCmPlatillo() {
        return cmPlatillo;
    }

    public void setCmPlatillo(JComboBox<String> cmPlatillo) {
        this.cmPlatillo = cmPlatillo;
    }

    public JComboBox<String> getCmTipoMenu() {
        return cmTipoMenu;
    }

    public void setCmTipoMenu(JComboBox<String> cmTipoMenu) {
        this.cmTipoMenu = cmTipoMenu;
    }

    public JSpinner getSpinnerCantidad() {
        return spinnerCantidad;
    }

    public void setSpinnerCantidad(JSpinner spinnerCantidad) {
        this.spinnerCantidad = spinnerCantidad;
    }

    public JTable getTblPedidos() {
        return tblPedidos;
    }

    public void setTblPedidos(JTable tblPedidos) {
        this.tblPedidos = tblPedidos;
    }

    public JLabel getInHora() {
        return InHora;
    }

    public void setInHora(JLabel InHora) {
        this.InHora = InHora;
    }

    public JLabel getLblFecha() {
        return lblFecha;
    }

    public void setLblFecha(JLabel lblFecha) {
        this.lblFecha = lblFecha;
    }
    
    

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cmTipoMenu = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cmPlatillo = new javax.swing.JComboBox<>();
        cmMedioPago = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        spinnerCantidad = new javax.swing.JSpinner();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        InHora = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        btnConfirmarPedido = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPedidos = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        pnlPDF = new javax.swing.JPanel();
        btnpdf = new javax.swing.JButton();
        btnNuevoPlatillo = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setMaximumSize(new java.awt.Dimension(1080, 645));
        setMinimumSize(new java.awt.Dimension(1080, 645));
        setPreferredSize(new java.awt.Dimension(1080, 645));

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 204));
        jLabel1.setText("¡VAMOS A ALISTAR TU PEDIDO!");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 60, -1, -1));

        cmTipoMenu.setBackground(new java.awt.Color(153, 153, 153));
        cmTipoMenu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cmTipoMenu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));
        jPanel1.add(cmTipoMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 210, 43));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("ESCOGE EL PLATILLO");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 150, -1, -1));

        cmPlatillo.setBackground(new java.awt.Color(153, 153, 153));
        cmPlatillo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        cmPlatillo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));
        cmPlatillo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmPlatilloActionPerformed(evt);
            }
        });
        jPanel1.add(cmPlatillo, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 180, 227, 42));

        cmMedioPago.setBackground(new java.awt.Color(153, 153, 153));
        cmMedioPago.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        cmMedioPago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "Efectivo", "Tarjeta de crédito / débito", "Transferencia bancaria", "Nequi" }));
        jPanel1.add(cmMedioPago, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 180, 227, 42));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(204, 204, 204));
        jLabel3.setText("ESCOGE EL MEDIO DE PAGO");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 150, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(204, 204, 204));
        jLabel4.setText("Cantidad");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 230, -1, -1));

        spinnerCantidad.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jPanel1.add(spinnerCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 190, 52, 30));

        jPanel2.setBackground(new java.awt.Color(51, 153, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Fecha:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 20, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Hora:");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 42, -1, -1));

        InHora.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jPanel2.add(InHora, new org.netbeans.lib.awtextra.AbsoluteConstraints(47, 42, 99, 20));

        lblFecha.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFecha.setText(" ");
        jPanel2.add(lblFecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(56, 20, 90, -1));

        btnConfirmarPedido.setBackground(new java.awt.Color(102, 204, 0));
        btnConfirmarPedido.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnConfirmarPedido.setText("CONFIRMAR MI PEDIDO");
        btnConfirmarPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarPedidoActionPerformed(evt);
            }
        });
        jPanel2.add(btnConfirmarPedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 540, 190, 40));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Precio final");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 510, 80, -1));

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jPanel2.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(92, 512, 113, 20));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(845, 0, 240, 620));

        tblPedidos.setBackground(new java.awt.Color(153, 153, 153));
        tblPedidos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tblPedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fecha", "Menú", "Platillo", "Cantidad", "Precio unitario", "Precio total"
            }
        ));
        jScrollPane1.setViewportView(tblPedidos);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 810, 250));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(204, 204, 204));
        jLabel9.setText("ESCOGE EL TIPO DE MENÚ");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, -1, -1));

        pnlPDF.setBackground(new java.awt.Color(0, 0, 0));

        btnpdf.setBackground(new java.awt.Color(204, 204, 0));
        btnpdf.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnpdf.setText("GENERAR PDF DE MI PEDIDO");

        javax.swing.GroupLayout pnlPDFLayout = new javax.swing.GroupLayout(pnlPDF);
        pnlPDF.setLayout(pnlPDFLayout);
        pnlPDFLayout.setHorizontalGroup(
            pnlPDFLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlPDFLayout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(btnpdf)
                .addGap(19, 19, 19))
        );
        pnlPDFLayout.setVerticalGroup(
            pnlPDFLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPDFLayout.createSequentialGroup()
                .addComponent(btnpdf, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 10, Short.MAX_VALUE))
        );

        jPanel1.add(pnlPDF, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 540, 260, 50));

        btnNuevoPlatillo.setBackground(new java.awt.Color(204, 102, 0));
        btnNuevoPlatillo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnNuevoPlatillo.setText("AÑADIR PLATILLO");
        jPanel1.add(btnNuevoPlatillo, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 540, 170, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmPlatilloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmPlatilloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmPlatilloActionPerformed

    private void btnConfirmarPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarPedidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnConfirmarPedidoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel InHora;
    private javax.swing.JButton btnConfirmarPedido;
    private javax.swing.JButton btnNuevoPlatillo;
    private javax.swing.JButton btnpdf;
    private javax.swing.JComboBox<String> cmMedioPago;
    private javax.swing.JComboBox<String> cmPlatillo;
    private javax.swing.JComboBox<String> cmTipoMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel pnlPDF;
    private javax.swing.JSpinner spinnerCantidad;
    private javax.swing.JTable tblPedidos;
    // End of variables declaration//GEN-END:variables
}
