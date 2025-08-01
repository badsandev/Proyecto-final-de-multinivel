
package vista;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTable;

public class frmNuevaVenta extends javax.swing.JInternalFrame {

    public frmNuevaVenta() {
        initComponents();
    }

    public JButton getBtnAnadirPlatillo() {
        return btnAnadirPlatillo;
    }
    
    

    public void setBtnAnadirPlatillo(JButton btnAnadirPlatillo) {
        this.btnAnadirPlatillo = btnAnadirPlatillo;
    }

    public JButton getBtnAsignarPedido() {
        return btnAsignarPedido;
    }

    public void setBtnAsignarPedido(JButton btnAsignarPedido) {
        this.btnAsignarPedido = btnAsignarPedido;
    }

    public JComboBox<String> getCmMedioPago() {
        return cmMedioPago;
    }

    public void setCmMedioPago(JComboBox<String> cmMedioPago) {
        this.cmMedioPago = cmMedioPago;
    }

    public JComboBox<String> getCmMenu() {
        return cmMenu;
    }

    public void setCmMenu(JComboBox<String> cmMenu) {
        this.cmMenu = cmMenu;
    }

    public JComboBox<String> getCmTipoMenu() {
        return cmTipoMenu;
    }

    public void setCmTipoMenu(JComboBox<String> cmTipoMenu) {
        this.cmTipoMenu = cmTipoMenu;
    }

    public JComboBox<String> getCmbCliente() {
        return cmbCliente;
    }

    public void setCmbCliente(JComboBox<String> cmbCliente) {
        this.cmbCliente = cmbCliente;
    }


    public JLabel getLblTotal() {
        return lblTotal;
    }

    public void setLblTotal(JLabel lblTotal) {
        this.lblTotal = lblTotal;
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
    
    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCliente = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPedidos = new javax.swing.JTable();
        cmbCliente = new javax.swing.JComboBox<>();
        cmTipoMenu = new javax.swing.JComboBox<>();
        lblTelefono3 = new javax.swing.JLabel();
        lblTelefono6 = new javax.swing.JLabel();
        cmMedioPago = new javax.swing.JComboBox<>();
        title1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        btnAnadirPlatillo = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        btnAsignarPedido = new javax.swing.JButton();
        lblTotal = new javax.swing.JLabel();
        lblTelefono5 = new javax.swing.JLabel();
        cmMenu = new javax.swing.JComboBox<>();
        spinnerCantidad = new javax.swing.JSpinner();
        lblTelefono2 = new javax.swing.JLabel();
        lblTelefono7 = new javax.swing.JLabel();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setMaximumSize(new java.awt.Dimension(1061, 636));
        setMinimumSize(new java.awt.Dimension(1061, 636));
        setPreferredSize(new java.awt.Dimension(1061, 636));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlCliente.setBackground(new java.awt.Color(0, 0, 0));
        pnlCliente.setMaximumSize(new java.awt.Dimension(1010, 600));
        pnlCliente.setMinimumSize(new java.awt.Dimension(1010, 600));
        pnlCliente.setPreferredSize(new java.awt.Dimension(1010, 600));
        pnlCliente.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblPedidos.setBackground(new java.awt.Color(153, 153, 153));
        tblPedidos.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        tblPedidos.setForeground(new java.awt.Color(102, 102, 102));
        tblPedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Referencia", "Fecha", "Cliente", "Dirección", "Menú ", "Cantidad", "Medio de pago", "Precio unitario", "Total a pagar"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.String.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, true, false, false, true, false, true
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
        jScrollPane1.setViewportView(tblPedidos);

        pnlCliente.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 390, 1000, 170));

        cmbCliente.setBackground(new java.awt.Color(153, 153, 153));
        cmbCliente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cmbCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "10", "20", "30", "40", "50", "60", "70", "80", "90", "100" }));
        cmbCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbClienteActionPerformed(evt);
            }
        });
        pnlCliente.add(cmbCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 320, 30));

        cmTipoMenu.setBackground(new java.awt.Color(153, 153, 153));
        cmTipoMenu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cmTipoMenu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));
        pnlCliente.add(cmTipoMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 170, 320, 30));

        lblTelefono3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTelefono3.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono3.setText("TIPO DE MENÚ:");
        pnlCliente.add(lblTelefono3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 170, -1, 30));

        lblTelefono6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTelefono6.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono6.setText("MEDIO DE PAGO: ");
        pnlCliente.add(lblTelefono6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 320, -1, 30));

        cmMedioPago.setBackground(new java.awt.Color(153, 153, 153));
        cmMedioPago.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cmMedioPago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "Efectivo", "Nequi" }));
        cmMedioPago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmMedioPagoActionPerformed(evt);
            }
        });
        pnlCliente.add(cmMedioPago, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 320, 320, 30));

        title1.setBackground(new java.awt.Color(204, 204, 204));
        title1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        title1.setForeground(new java.awt.Color(204, 204, 204));
        title1.setText("Facturación");
        pnlCliente.add(title1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 40, 180, 40));

        jPanel1.setBackground(new java.awt.Color(51, 153, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnAnadirPlatillo.setBackground(new java.awt.Color(204, 102, 0));
        btnAnadirPlatillo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAnadirPlatillo.setText("AGREGAR PLATILLO");
        btnAnadirPlatillo.setBorderPainted(false);
        btnAnadirPlatillo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnAnadirPlatillo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnadirPlatilloActionPerformed(evt);
            }
        });
        jPanel1.add(btnAnadirPlatillo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 560, 160, 30));

        jLabel4.setBackground(new java.awt.Color(204, 204, 204));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("TOTAL A PAGAR:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, 100, 30));

        btnAsignarPedido.setBackground(new java.awt.Color(102, 204, 0));
        btnAsignarPedido.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAsignarPedido.setText("ASIGNAR PEDIDO");
        btnAsignarPedido.setBorderPainted(false);
        btnAsignarPedido.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel1.add(btnAsignarPedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 560, 160, 30));

        lblTotal.setBackground(new java.awt.Color(204, 204, 204));
        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jPanel1.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 330, 180, 30));

        pnlCliente.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 20, 440, 600));

        lblTelefono5.setBackground(new java.awt.Color(0, 0, 0));
        lblTelefono5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTelefono5.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono5.setText("PLATILLOS:");
        pnlCliente.add(lblTelefono5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 230, 90, 30));

        cmMenu.setBackground(new java.awt.Color(153, 153, 153));
        cmMenu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cmMenu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "10", "20", "30", "40", "50", "60", "70", "80", "90", "100" }));
        cmMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmMenuActionPerformed(evt);
            }
        });
        pnlCliente.add(cmMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 230, 320, 30));

        spinnerCantidad.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        pnlCliente.add(spinnerCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 270, 50, 20));

        lblTelefono2.setBackground(new java.awt.Color(0, 0, 0));
        lblTelefono2.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblTelefono2.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono2.setText("Cantidad");
        pnlCliente.add(lblTelefono2, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 290, 50, 20));

        lblTelefono7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTelefono7.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono7.setText("CLIENTE:");
        pnlCliente.add(lblTelefono7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, -1, 30));

        getContentPane().add(pnlCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 1050, 620));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmMenuActionPerformed

    }//GEN-LAST:event_cmMenuActionPerformed

    private void cmMedioPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmMedioPagoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmMedioPagoActionPerformed

    private void btnAnadirPlatilloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnadirPlatilloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAnadirPlatilloActionPerformed

    private void cmbClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbClienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbClienteActionPerformed

    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnadirPlatillo;
    private javax.swing.JButton btnAsignarPedido;
    private javax.swing.JComboBox<String> cmMedioPago;
    private javax.swing.JComboBox<String> cmMenu;
    private javax.swing.JComboBox<String> cmTipoMenu;
    private javax.swing.JComboBox<String> cmbCliente;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTelefono2;
    private javax.swing.JLabel lblTelefono3;
    private javax.swing.JLabel lblTelefono5;
    private javax.swing.JLabel lblTelefono6;
    private javax.swing.JLabel lblTelefono7;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel pnlCliente;
    private javax.swing.JSpinner spinnerCantidad;
    private javax.swing.JTable tblPedidos;
    private javax.swing.JLabel title1;
    // End of variables declaration//GEN-END:variables
}
