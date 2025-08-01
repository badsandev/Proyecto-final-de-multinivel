
package vista;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;

public class frmActualizarInventario extends javax.swing.JInternalFrame {

    
    public frmActualizarInventario() {
        initComponents();
        
        
    }

    public JPanel getPnlEditar() {
        return pnlEditar;
    }
    
    public void setPnlEditar(JPanel pnlEditar) {
        this.pnlEditar = pnlEditar;
    }

    public JTable getTblInventario() {
        return tblInventario;
    }

    public void setTblInventario(JTable tblInventario) {
        this.tblInventario = tblInventario;
    }
    
    

    public JButton getBtnEditar() {
        return btnEditar;
    }

    public void setBtnEditar(JButton btnEditar) {
        this.btnEditar = btnEditar;
    }

    public JButton getBtnGuardarCambio() {
        return btnGuardarCambio;
    }

    public void setBtnGuardarCambio(JButton btnGuardarCambio) {
        this.btnGuardarCambio = btnGuardarCambio;
    }

    public JTextField getTxtCantidad() {
        return txtCantidad;
    }

    public void setTxtCantidad(JTextField txtCantidad) {
        this.txtCantidad = txtCantidad;
    }

    public JTextField getTxtID() {
        return txtID;
    }

    public void setTxtID(JTextField txtID) {
        this.txtID = txtID;
    }

    public JTextField getTxtNombre() {
        return txtNombre;
    }

    public void setTxtNombre(JTextField txtNombre) {
        this.txtNombre = txtNombre;
    }

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCliente = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblInventario = new javax.swing.JTable();
        title = new javax.swing.JLabel();
        pnlEditar = new javax.swing.JPanel();
        txtNombre = new javax.swing.JTextField();
        lblBNombre = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        btnGuardarCambio = new javax.swing.JButton();
        lblTelefono1 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnEditar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        pnlCliente.setBackground(new java.awt.Color(0, 0, 0));
        pnlCliente.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblInventario.setBackground(new java.awt.Color(153, 153, 153));
        tblInventario.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        tblInventario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id ingrediente", "Nombre", "Cantidad disponible "
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblInventario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblInventario.getTableHeader().setReorderingAllowed(false);
        tblInventario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tblInventarioMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(tblInventario);

        pnlCliente.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 1010, 250));

        title.setBackground(new java.awt.Color(255, 255, 255));
        title.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        title.setForeground(new java.awt.Color(204, 204, 204));
        title.setText("Actualiza el inventario de ingredientes");
        pnlCliente.add(title, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 100, 630, -1));

        pnlEditar.setBackground(new java.awt.Color(51, 51, 51));
        pnlEditar.setForeground(new java.awt.Color(51, 51, 51));
        pnlEditar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtNombre.setBackground(new java.awt.Color(153, 153, 153));
        pnlEditar.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 30, 180, 30));

        lblBNombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBNombre.setForeground(new java.awt.Color(204, 204, 204));
        lblBNombre.setText("Nombre");
        pnlEditar.add(lblBNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 10, 60, -1));

        txtCantidad.setBackground(new java.awt.Color(153, 153, 153));
        pnlEditar.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 30, 180, 30));

        lblApellido.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblApellido.setForeground(new java.awt.Color(204, 204, 204));
        lblApellido.setText("Cantidad disponible");
        pnlEditar.add(lblApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 10, 120, -1));

        btnGuardarCambio.setBackground(new java.awt.Color(51, 204, 0));
        btnGuardarCambio.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnGuardarCambio.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarCambio.setText("Guardar cambios");
        btnGuardarCambio.setBorderPainted(false);
        btnGuardarCambio.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlEditar.add(btnGuardarCambio, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 90, -1, -1));

        lblTelefono1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTelefono1.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono1.setText("Id del ingrediente");
        pnlEditar.add(lblTelefono1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, -1, -1));

        txtID.setBackground(new java.awt.Color(153, 153, 153));
        txtID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDActionPerformed(evt);
            }
        });
        pnlEditar.add(txtID, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 180, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/ahorrar.png"))); // NOI18N
        pnlEditar.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 90, -1, -1));

        pnlCliente.add(pnlEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 1060, 160));

        btnEditar.setBackground(new java.awt.Color(204, 204, 0));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setBorderPainted(false);
        btnEditar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlCliente.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 420, 84, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/editar.png"))); // NOI18N
        pnlCliente.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 420, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1060, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(pnlCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 630, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(pnlCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblInventarioMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblInventarioMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tblInventarioMousePressed

    private void txtIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIDActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnGuardarCambio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblBNombre;
    private javax.swing.JLabel lblTelefono1;
    private javax.swing.JPanel pnlCliente;
    private javax.swing.JPanel pnlEditar;
    private javax.swing.JTable tblInventario;
    private javax.swing.JLabel title;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
