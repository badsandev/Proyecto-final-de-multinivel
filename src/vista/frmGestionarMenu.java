package vista;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JTable;

public class frmGestionarMenu extends javax.swing.JInternalFrame {

    public frmGestionarMenu() {
        initComponents();
    }
    
    
    
    
    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCliente = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGestionarMenu = new javax.swing.JTable();
        title = new javax.swing.JLabel();
        pnlEditarCliente = new javax.swing.JPanel();
        txtID = new javax.swing.JTextField();
        lblBNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        Nombre = new javax.swing.JLabel();
        txtCategoria = new javax.swing.JTextField();
        lblDescripcion = new javax.swing.JLabel();
        dateLbl1 = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        dateLbl2 = new javax.swing.JLabel();
        btnBorrarMenu = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        cmbTipoMenu = new javax.swing.JComboBox<>();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setMaximumSize(new java.awt.Dimension(1060, 645));
        setMinimumSize(new java.awt.Dimension(1060, 645));
        setPreferredSize(new java.awt.Dimension(1060, 645));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlCliente.setBackground(new java.awt.Color(0, 0, 0));
        pnlCliente.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblGestionarMenu.setBackground(new java.awt.Color(153, 153, 153));
        tblGestionarMenu.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        tblGestionarMenu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Categoria", "Precio unitario"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblGestionarMenu.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblGestionarMenu.getTableHeader().setReorderingAllowed(false);
        tblGestionarMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tblGestionarMenuMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(tblGestionarMenu);

        pnlCliente.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 1020, 350));

        title.setBackground(new java.awt.Color(255, 255, 255));
        title.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        title.setForeground(new java.awt.Color(204, 204, 204));
        title.setText("Gestionar menús");
        pnlCliente.add(title, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 30, 260, -1));

        pnlEditarCliente.setBackground(new java.awt.Color(51, 51, 51));
        pnlEditarCliente.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtID.setBackground(new java.awt.Color(102, 102, 102));
        pnlEditarCliente.add(txtID, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 180, 30));

        lblBNombre.setBackground(new java.awt.Color(0, 0, 0));
        lblBNombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBNombre.setForeground(new java.awt.Color(153, 153, 153));
        lblBNombre.setText("Identificación del menú");
        pnlEditarCliente.add(lblBNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 140, -1));

        txtNombre.setBackground(new java.awt.Color(102, 102, 102));
        pnlEditarCliente.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 30, 180, 30));

        Nombre.setBackground(new java.awt.Color(0, 0, 0));
        Nombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Nombre.setForeground(new java.awt.Color(153, 153, 153));
        Nombre.setText("Nombre");
        pnlEditarCliente.add(Nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 10, 60, -1));

        txtCategoria.setBackground(new java.awt.Color(102, 102, 102));
        txtCategoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCategoriaActionPerformed(evt);
            }
        });
        pnlEditarCliente.add(txtCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 30, 180, 30));

        lblDescripcion.setBackground(new java.awt.Color(0, 0, 0));
        lblDescripcion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDescripcion.setForeground(new java.awt.Color(153, 153, 153));
        lblDescripcion.setText("Descripción");
        pnlEditarCliente.add(lblDescripcion, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 10, -1, -1));

        dateLbl1.setBackground(new java.awt.Color(0, 0, 0));
        dateLbl1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        dateLbl1.setForeground(new java.awt.Color(153, 153, 153));
        dateLbl1.setText("Precio");
        pnlEditarCliente.add(dateLbl1, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 10, -1, -1));

        txtPrecio.setBackground(new java.awt.Color(102, 102, 102));
        txtPrecio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrecioActionPerformed(evt);
            }
        });
        pnlEditarCliente.add(txtPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 30, 180, 30));

        btnRegistrar.setBackground(new java.awt.Color(51, 255, 51));
        btnRegistrar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnRegistrar.setText("Guardar cambios");
        btnRegistrar.setBorderPainted(false);
        btnRegistrar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlEditarCliente.add(btnRegistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(856, 49, -1, 30));

        dateLbl2.setBackground(new java.awt.Color(0, 0, 0));
        dateLbl2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        dateLbl2.setForeground(new java.awt.Color(153, 153, 153));
        dateLbl2.setText("Precio");
        pnlEditarCliente.add(dateLbl2, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 10, -1, -1));

        pnlCliente.add(pnlEditarCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 510, 1050, 120));

        btnBorrarMenu.setBackground(new java.awt.Color(80, 181, 208));
        btnBorrarMenu.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnBorrarMenu.setForeground(new java.awt.Color(255, 255, 255));
        btnBorrarMenu.setText("Borrar");
        btnBorrarMenu.setBorderPainted(false);
        btnBorrarMenu.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlCliente.add(btnBorrarMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 460, 84, -1));

        btnEditar.setBackground(new java.awt.Color(80, 181, 208));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(255, 255, 255));
        btnEditar.setText("Editar");
        btnEditar.setBorderPainted(false);
        btnEditar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlCliente.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 460, 100, -1));

        cmbTipoMenu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbTipoMenu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "Menú del día", "Menú infantil", "Menú ejecutivo", "" }));
        pnlCliente.add(cmbTipoMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 480, 190, -1));

        getContentPane().add(pnlCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 1050, 630));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblGestionarMenuMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGestionarMenuMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tblGestionarMenuMousePressed

    private void txtPrecioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecioActionPerformed

    private void txtCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCategoriaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCategoriaActionPerformed

    public JButton getBtnBorrarMenu() {
        return btnBorrarMenu;
    }

    public JTable getTblGestionarMenu() {
        return tblGestionarMenu;
    }

    public void setTblGestionarMenu(JTable tblGestionarMenu) {
        this.tblGestionarMenu = tblGestionarMenu;
    }

    
    
    public void setBtnBorrarMenu(JButton btnBorrarMenu) {
        this.btnBorrarMenu = btnBorrarMenu;
    }

    public JButton getBtnEditarMenu() {
        return btnRegistrar;
    }

    public void setBtnEditarMenu(JButton btnEditarMenu) {
        this.btnRegistrar = btnEditarMenu;
    }

    public JButton getBtnRegistrar() {
        return btnRegistrar;
    }

    public void setBtnRegistrar(JButton btnRegistrar) {
        this.btnRegistrar = btnRegistrar;
    }

    public JButton getBtnEditar() {
        return btnEditar;
    }

    public void setBtnEditar(JButton btnEditar) {
        this.btnEditar = btnEditar;
    }

    public JTextField getTxtCategoria() {
        return txtCategoria;
    }

    public void setTxtCategoria(JTextField txtCategoria) {
        this.txtCategoria = txtCategoria;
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

    public JTextField getTxtPrecio() {
        return txtPrecio;
    }

    public void setTxtPrecio(JTextField txtPrecio) {
        this.txtPrecio = txtPrecio;
    }

    public JComboBox<String> getCmbTipoMenu() {
        return cmbTipoMenu;
    }

    public void setCmbTipoMenu(JComboBox<String> cmbTipoMenu) {
        this.cmbTipoMenu = cmbTipoMenu;
    }

    
    
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Nombre;
    private javax.swing.JButton btnBorrarMenu;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cmbTipoMenu;
    private javax.swing.JLabel dateLbl1;
    private javax.swing.JLabel dateLbl2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBNombre;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JPanel pnlCliente;
    private javax.swing.JPanel pnlEditarCliente;
    private javax.swing.JTable tblGestionarMenu;
    private javax.swing.JLabel title;
    private javax.swing.JTextField txtCategoria;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
