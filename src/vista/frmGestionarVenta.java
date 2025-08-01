
package vista;


public class frmGestionarVenta extends javax.swing.JInternalFrame {

    public frmGestionarVenta() {
        initComponents();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCliente = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGestionarVenta = new javax.swing.JTable();
        title = new javax.swing.JLabel();
        btnEditarVenta = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();

        setClosable(true);
        setMaximumSize(new java.awt.Dimension(800, 400));
        setMinimumSize(new java.awt.Dimension(800, 400));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlCliente.setBackground(new java.awt.Color(0, 0, 0));
        pnlCliente.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblGestionarVenta.setBackground(new java.awt.Color(153, 153, 153));
        tblGestionarVenta.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        tblGestionarVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Referencia venta", "Fecha", "Cliente", "Tipo menú ", "Menú", "Ingresos"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblGestionarVenta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblGestionarVenta.getTableHeader().setReorderingAllowed(false);
        tblGestionarVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tblGestionarVentaMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(tblGestionarVenta);

        pnlCliente.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 89, 890, 270));

        title.setBackground(new java.awt.Color(255, 255, 255));
        title.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        title.setForeground(new java.awt.Color(204, 204, 204));
        title.setText("Gestionar ventas");
        pnlCliente.add(title, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 40, 260, -1));

        btnEditarVenta.setBackground(new java.awt.Color(51, 153, 255));
        btnEditarVenta.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnEditarVenta.setForeground(new java.awt.Color(255, 255, 255));
        btnEditarVenta.setText("CONSULTAR");
        btnEditarVenta.setBorderPainted(false);
        btnEditarVenta.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlCliente.add(btnEditarVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 370, 160, -1));

        jPanel1.setBackground(new java.awt.Color(51, 153, 255));
        pnlCliente.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 280, 410));

        getContentPane().add(pnlCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 1030, 430));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblGestionarVentaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGestionarVentaMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tblGestionarVentaMousePressed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditarVenta;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlCliente;
    private javax.swing.JTable tblGestionarVenta;
    private javax.swing.JLabel title;
    // End of variables declaration//GEN-END:variables
}
