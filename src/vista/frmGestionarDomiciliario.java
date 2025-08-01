
package vista;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class frmGestionarDomiciliario extends javax.swing.JInternalFrame {

    public frmGestionarDomiciliario() {
        initComponents();
    }

    public JButton getBtnBorrar() {
        return btnBorrar;
    }

    public void setBtnBorrar(JButton btnBorrar) {
        this.btnBorrar = btnBorrar;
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

    public JLabel getDateLbl2() {
        return dateLbl2;
    }

    public void setDateLbl2(JLabel dateLbl2) {
        this.dateLbl2 = dateLbl2;
    }

    public JLabel getjLabel1() {
        return jLabel1;
    }

    public void setjLabel1(JLabel jLabel1) {
        this.jLabel1 = jLabel1;
    }

    public JLabel getjLabel2() {
        return jLabel2;
    }

    public void setjLabel2(JLabel jLabel2) {
        this.jLabel2 = jLabel2;
    }

    public JLabel getjLabel3() {
        return jLabel3;
    }

    public void setjLabel3(JLabel jLabel3) {
        this.jLabel3 = jLabel3;
    }

    public JScrollPane getjScrollPane1() {
        return jScrollPane1;
    }

    public void setjScrollPane1(JScrollPane jScrollPane1) {
        this.jScrollPane1 = jScrollPane1;
    }

    public JLabel getLblApellido2() {
        return lblApellido2;
    }

    public void setLblApellido2(JLabel lblApellido2) {
        this.lblApellido2 = lblApellido2;
    }

    public JLabel getLblApellido3() {
        return lblApellido3;
    }

    public void setLblApellido3(JLabel lblApellido3) {
        this.lblApellido3 = lblApellido3;
    }

    public JLabel getLblBNombre3() {
        return lblBNombre3;
    }

    public void setLblBNombre3(JLabel lblBNombre3) {
        this.lblBNombre3 = lblBNombre3;
    }

    public JLabel getLblBNombre4() {
        return lblBNombre4;
    }

    public void setLblBNombre4(JLabel lblBNombre4) {
        this.lblBNombre4 = lblBNombre4;
    }

    public JLabel getLblCorreo1() {
        return lblCorreo1;
    }

    public void setLblCorreo1(JLabel lblCorreo1) {
        this.lblCorreo1 = lblCorreo1;
    }

    public JLabel getLblTelefono1() {
        return lblTelefono1;
    }

    public void setLblTelefono1(JLabel lblTelefono1) {
        this.lblTelefono1 = lblTelefono1;
    }

    public JLabel getLblTelefono2() {
        return lblTelefono2;
    }

    public void setLblTelefono2(JLabel lblTelefono2) {
        this.lblTelefono2 = lblTelefono2;
    }

    public JPanel getPnlDomiciliario() {
        return pnlDomiciliario;
    }

    public void setPnlDomiciliario(JPanel pnlDomiciliario) {
        this.pnlDomiciliario = pnlDomiciliario;
    }

    public JPanel getPnlEditarDomiciliario() {
        return pnlEditarDomiciliario;
    }

    public void setPnlEditarDomiciliario(JPanel pnlEditarDomiciliario) {
        this.pnlEditarDomiciliario = pnlEditarDomiciliario;
    }

    public JTable getTblDomiciliario() {
        return tblDomiciliario;
    }

    public void setTblDomiciliario(JTable tblDomiciliario) {
        this.tblDomiciliario = tblDomiciliario;
    }


    public void setTitle(JLabel title) {
        this.title = title;
    }

    public JTextField getTxtApellido() {
        return txtApellido;
    }

    public void setTxtApellido(JTextField txtApellido) {
        this.txtApellido = txtApellido;
    }

    public JTextField getTxtCorreo() {
        return txtCorreo;
    }

    public void setTxtCorreo(JTextField txtCorreo) {
        this.txtCorreo = txtCorreo;
    }

    public JTextField getTxtDireccion() {
        return txtDireccion;
    }

    public void setTxtDireccion(JTextField txtDireccion) {
        this.txtDireccion = txtDireccion;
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

    public JTextField getTxtPlaca() {
        return txtPlaca;
    }

    public void setTxtPlaca(JTextField txtPlaca) {
        this.txtPlaca = txtPlaca;
    }

    public JTextField getTxtTelefono() {
        return txtTelefono;
    }

    public void setTxtTelefono(JTextField txtTelefono) {
        this.txtTelefono = txtTelefono;
    }

    public JTextField getTxtTipoVehiculo() {
        return txtTipoVehiculo;
    }

    public void setTxtTipoVehiculo(JTextField txtTipoVehiculo) {
        this.txtTipoVehiculo = txtTipoVehiculo;
    }

    
    
    
    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDomiciliario = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDomiciliario = new javax.swing.JTable();
        title = new javax.swing.JLabel();
        btnBorrar = new javax.swing.JButton();
        pnlEditarDomiciliario = new javax.swing.JPanel();
        txtNombre = new javax.swing.JTextField();
        lblBNombre3 = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblApellido2 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblCorreo1 = new javax.swing.JLabel();
        dateLbl2 = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        lblTelefono1 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        btnGuardarCambio = new javax.swing.JButton();
        lblTelefono2 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        lblBNombre4 = new javax.swing.JLabel();
        txtPlaca = new javax.swing.JTextField();
        txtTipoVehiculo = new javax.swing.JTextField();
        lblApellido3 = new javax.swing.JLabel();
        btnEditar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(0, 0, 0));
        setClosable(true);
        setMaximumSize(new java.awt.Dimension(1060, 645));
        setMinimumSize(new java.awt.Dimension(1060, 645));
        setPreferredSize(new java.awt.Dimension(1060, 645));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlDomiciliario.setBackground(new java.awt.Color(0, 0, 0));
        pnlDomiciliario.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblDomiciliario.setBackground(new java.awt.Color(153, 153, 153));
        tblDomiciliario.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        tblDomiciliario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No. identificación", "Nombre", "Apellido ", "Correo eletrónico", "Dirección", "Teléfono"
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
        tblDomiciliario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblDomiciliario.getTableHeader().setReorderingAllowed(false);
        tblDomiciliario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tblDomiciliarioMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(tblDomiciliario);

        pnlDomiciliario.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 990, 250));

        title.setBackground(new java.awt.Color(255, 255, 255));
        title.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        title.setForeground(new java.awt.Color(204, 204, 204));
        title.setText("Domiciliarios del sistema");
        pnlDomiciliario.add(title, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 90, 370, -1));

        btnBorrar.setBackground(new java.awt.Color(255, 51, 0));
        btnBorrar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnBorrar.setForeground(new java.awt.Color(255, 255, 255));
        btnBorrar.setText("Borrar");
        btnBorrar.setBorderPainted(false);
        btnBorrar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlDomiciliario.add(btnBorrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 430, 88, -1));

        pnlEditarDomiciliario.setBackground(new java.awt.Color(51, 51, 51));
        pnlEditarDomiciliario.setForeground(new java.awt.Color(51, 51, 51));
        pnlEditarDomiciliario.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtNombre.setBackground(new java.awt.Color(153, 153, 153));
        pnlEditarDomiciliario.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 30, 180, 30));

        lblBNombre3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBNombre3.setForeground(new java.awt.Color(204, 204, 204));
        lblBNombre3.setText("Nombre");
        pnlEditarDomiciliario.add(lblBNombre3, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 60, -1));

        txtApellido.setBackground(new java.awt.Color(153, 153, 153));
        pnlEditarDomiciliario.add(txtApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 30, 180, 30));

        lblApellido2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblApellido2.setForeground(new java.awt.Color(204, 204, 204));
        lblApellido2.setText("Apellido");
        pnlEditarDomiciliario.add(lblApellido2, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 10, 60, -1));

        txtCorreo.setBackground(new java.awt.Color(153, 153, 153));
        txtCorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCorreoActionPerformed(evt);
            }
        });
        pnlEditarDomiciliario.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 30, 180, 30));

        lblCorreo1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCorreo1.setForeground(new java.awt.Color(204, 204, 204));
        lblCorreo1.setText("Correo electrónico");
        pnlEditarDomiciliario.add(lblCorreo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 10, -1, -1));

        dateLbl2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        dateLbl2.setForeground(new java.awt.Color(204, 204, 204));
        dateLbl2.setText("Dirección");
        pnlEditarDomiciliario.add(dateLbl2, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 10, -1, -1));

        txtDireccion.setBackground(new java.awt.Color(153, 153, 153));
        txtDireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDireccionActionPerformed(evt);
            }
        });
        pnlEditarDomiciliario.add(txtDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 30, 160, 30));

        lblTelefono1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTelefono1.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono1.setText("Teléfono");
        pnlEditarDomiciliario.add(lblTelefono1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, -1, -1));

        txtTelefono.setBackground(new java.awt.Color(153, 153, 153));
        txtTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoActionPerformed(evt);
            }
        });
        pnlEditarDomiciliario.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 180, 30));

        btnGuardarCambio.setBackground(new java.awt.Color(51, 204, 0));
        btnGuardarCambio.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnGuardarCambio.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarCambio.setText("Guardar cambios");
        btnGuardarCambio.setBorderPainted(false);
        btnGuardarCambio.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlEditarDomiciliario.add(btnGuardarCambio, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 90, -1, -1));

        lblTelefono2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTelefono2.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono2.setText("Número de identificación");
        pnlEditarDomiciliario.add(lblTelefono2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        txtID.setBackground(new java.awt.Color(153, 153, 153));
        txtID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDActionPerformed(evt);
            }
        });
        pnlEditarDomiciliario.add(txtID, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 180, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/ahorrar.png"))); // NOI18N
        pnlEditarDomiciliario.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 90, -1, -1));

        lblBNombre4.setBackground(new java.awt.Color(204, 204, 204));
        lblBNombre4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBNombre4.setForeground(new java.awt.Color(204, 204, 204));
        lblBNombre4.setText("Placa");
        pnlEditarDomiciliario.add(lblBNombre4, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 70, 60, 20));

        txtPlaca.setBackground(new java.awt.Color(153, 153, 153));
        pnlEditarDomiciliario.add(txtPlaca, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 90, 180, 30));

        txtTipoVehiculo.setBackground(new java.awt.Color(153, 153, 153));
        pnlEditarDomiciliario.add(txtTipoVehiculo, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 90, 180, 30));

        lblApellido3.setBackground(new java.awt.Color(204, 204, 204));
        lblApellido3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblApellido3.setForeground(new java.awt.Color(204, 204, 204));
        lblApellido3.setText("Tipo vehiculo");
        pnlEditarDomiciliario.add(lblApellido3, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 70, 90, -1));

        pnlDomiciliario.add(pnlEditarDomiciliario, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 490, 1060, 160));

        btnEditar.setBackground(new java.awt.Color(204, 204, 0));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setBorderPainted(false);
        btnEditar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlDomiciliario.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 430, 84, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/editar.png"))); // NOI18N
        pnlDomiciliario.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 430, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/eliminar-usuario.png"))); // NOI18N
        pnlDomiciliario.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 430, -1, -1));

        getContentPane().add(pnlDomiciliario, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 1030, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblDomiciliarioMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDomiciliarioMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tblDomiciliarioMousePressed

    private void txtCorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCorreoActionPerformed

    private void txtDireccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDireccionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDireccionActionPerformed

    private void txtTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoActionPerformed

    private void txtIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIDActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBorrar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnGuardarCambio;
    private javax.swing.JLabel dateLbl2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellido2;
    private javax.swing.JLabel lblApellido3;
    private javax.swing.JLabel lblBNombre3;
    private javax.swing.JLabel lblBNombre4;
    private javax.swing.JLabel lblCorreo1;
    private javax.swing.JLabel lblTelefono1;
    private javax.swing.JLabel lblTelefono2;
    private javax.swing.JPanel pnlDomiciliario;
    private javax.swing.JPanel pnlEditarDomiciliario;
    private javax.swing.JTable tblDomiciliario;
    private javax.swing.JLabel title;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPlaca;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtTipoVehiculo;
    // End of variables declaration//GEN-END:variables
}
