/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package vista;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 *
 * @author Juann
 */
public class frmGestionarCliente extends javax.swing.JInternalFrame {


    public frmGestionarCliente() {
        initComponents();
    }

    public JButton getBtnBorrar() {
        return btnBorrar;
    }

    public JPanel getPnlEditarCliente() {
        return pnlEditarCliente;
    }

    public void setPnlEditarCliente(JPanel pnlEditarCliente) {
        this.pnlEditarCliente = pnlEditarCliente;
    }

    public void setBtnBorrar(JButton btnBorrar) {
        this.btnBorrar = btnBorrar;
    }

    public JButton getBtnGuardarCambio() {
        return btnGuardarCambio;
    }

    public void setBtnGuardarCambio(JButton btnEditar) {
        this.btnGuardarCambio = btnEditar;
    }

    public JButton getBtnEditar() {
        return btnEditar;
    }

    public void setBtnEditar(JButton btnEditar) {
        this.btnEditar = btnEditar;
    }

    public JTextField getTxtID() {
        return txtID;
    }

    public void setTxtID(JTextField txtID) {
        this.txtID = txtID;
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

    public JTextField getTxtNombre() {
        return txtNombre;
    }

    public void setTxtNombre(JTextField txtNombre) {
        this.txtNombre = txtNombre;
    }

    public JTextField getTxtTelefono() {
        return txtTelefono;
    }

    public void setTxtTelefono(JTextField txtTelefono) {
        this.txtTelefono = txtTelefono;
    }

    public JTable getJtableClientes() {
        return tblClientes;
    }

    public void setJtableClientes(JTable JtableClientes) {
        this.tblClientes = JtableClientes;

    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCliente = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        title = new javax.swing.JLabel();
        btnBorrar = new javax.swing.JButton();
        pnlEditarCliente = new javax.swing.JPanel();
        txtNombre = new javax.swing.JTextField();
        lblBNombre = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        dateLbl1 = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        btnGuardarCambio = new javax.swing.JButton();
        lblTelefono1 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnEditar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setMaximumSize(new java.awt.Dimension(1060, 645));
        setMinimumSize(new java.awt.Dimension(1060, 645));
        setPreferredSize(new java.awt.Dimension(1060, 645));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlCliente.setBackground(new java.awt.Color(0, 0, 0));
        pnlCliente.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblClientes.setBackground(new java.awt.Color(153, 153, 153));
        tblClientes.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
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
        tblClientes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblClientes.getTableHeader().setReorderingAllowed(false);
        tblClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tblClientesMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(tblClientes);

        pnlCliente.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 1010, 250));

        title.setBackground(new java.awt.Color(255, 255, 255));
        title.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        title.setForeground(new java.awt.Color(204, 204, 204));
        title.setText("Clientes del sistema");
        pnlCliente.add(title, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 100, 310, -1));

        btnBorrar.setBackground(new java.awt.Color(255, 51, 0));
        btnBorrar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnBorrar.setForeground(new java.awt.Color(255, 255, 255));
        btnBorrar.setText("Borrar");
        btnBorrar.setBorderPainted(false);
        btnBorrar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlCliente.add(btnBorrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 420, 88, -1));

        pnlEditarCliente.setBackground(new java.awt.Color(51, 51, 51));
        pnlEditarCliente.setForeground(new java.awt.Color(51, 51, 51));
        pnlEditarCliente.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtNombre.setBackground(new java.awt.Color(153, 153, 153));
        pnlEditarCliente.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 30, 180, 30));

        lblBNombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBNombre.setForeground(new java.awt.Color(204, 204, 204));
        lblBNombre.setText("Nombre");
        pnlEditarCliente.add(lblBNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 60, -1));

        txtApellido.setBackground(new java.awt.Color(153, 153, 153));
        pnlEditarCliente.add(txtApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 30, 180, 30));

        lblApellido.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblApellido.setForeground(new java.awt.Color(204, 204, 204));
        lblApellido.setText("Apellido");
        pnlEditarCliente.add(lblApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 10, 60, -1));

        txtCorreo.setBackground(new java.awt.Color(153, 153, 153));
        txtCorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCorreoActionPerformed(evt);
            }
        });
        pnlEditarCliente.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 30, 180, 30));

        lblCorreo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCorreo.setForeground(new java.awt.Color(204, 204, 204));
        lblCorreo.setText("Correo electrónico");
        pnlEditarCliente.add(lblCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 10, -1, -1));

        dateLbl1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        dateLbl1.setForeground(new java.awt.Color(204, 204, 204));
        dateLbl1.setText("Dirección");
        pnlEditarCliente.add(dateLbl1, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 10, -1, -1));

        txtDireccion.setBackground(new java.awt.Color(153, 153, 153));
        txtDireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDireccionActionPerformed(evt);
            }
        });
        pnlEditarCliente.add(txtDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 30, 160, 30));

        lblTelefono.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTelefono.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono.setText("Teléfono");
        pnlEditarCliente.add(lblTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, -1, -1));

        txtTelefono.setBackground(new java.awt.Color(153, 153, 153));
        txtTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoActionPerformed(evt);
            }
        });
        pnlEditarCliente.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 180, 30));

        btnGuardarCambio.setBackground(new java.awt.Color(51, 204, 0));
        btnGuardarCambio.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnGuardarCambio.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarCambio.setText("Guardar cambios");
        btnGuardarCambio.setBorderPainted(false);
        btnGuardarCambio.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlEditarCliente.add(btnGuardarCambio, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 90, -1, -1));

        lblTelefono1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTelefono1.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono1.setText("Número de identificación");
        pnlEditarCliente.add(lblTelefono1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        txtID.setBackground(new java.awt.Color(153, 153, 153));
        txtID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDActionPerformed(evt);
            }
        });
        pnlEditarCliente.add(txtID, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 180, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/ahorrar.png"))); // NOI18N
        pnlEditarCliente.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 90, -1, -1));

        pnlCliente.add(pnlEditarCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 470, 1050, 160));

        btnEditar.setBackground(new java.awt.Color(204, 204, 0));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setBorderPainted(false);
        btnEditar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlCliente.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 420, 84, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/editar.png"))); // NOI18N
        pnlCliente.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 420, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/eliminar-usuario.png"))); // NOI18N
        pnlCliente.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 420, -1, -1));

        getContentPane().add(pnlCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -20, 1060, 630));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblClientesMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblClientesMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tblClientesMousePressed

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
    private javax.swing.JLabel dateLbl1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblBNombre;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTelefono1;
    private javax.swing.JPanel pnlCliente;
    private javax.swing.JPanel pnlEditarCliente;
    private javax.swing.JTable tblClientes;
    private javax.swing.JLabel title;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
