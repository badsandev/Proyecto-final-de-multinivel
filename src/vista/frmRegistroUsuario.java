
package vista;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class frmRegistroUsuario extends javax.swing.JFrame {

    public frmRegistroUsuario() {
        initComponents();
    }

    public JButton getBtnRegistrar() {
        return btnRegistrar;
    }

    public void setBtnRegistrar(JButton btnRegistrar) {
        this.btnRegistrar = btnRegistrar;
    }

    public JComboBox<String> getCmTipoUsuario() {
        return cmTipoUsuario;
    }

    public void setCmTipoUsuario(JComboBox<String> cmTipoUsuario) {
        this.cmTipoUsuario = cmTipoUsuario;
    }

    public JComboBox<String> getCmTipoVehiculo() {
        return cmTipoVehiculo;
    }

    public void setCmTipoVehiculo(JComboBox<String> cmTipoVehiculo) {
        this.cmTipoVehiculo = cmTipoVehiculo;
    }

    public JPanel getPnlDomiciliario() {
        return pnlDomiciliario;
    }

    public void setPnlDomiciliario(JPanel pnlDomiciliario) {
        this.pnlDomiciliario = pnlDomiciliario;
    }

    public JTextField getTxtApellido() {
        return txtApellido;
    }

    public void setTxtApellido(JTextField txtApellido) {
        this.txtApellido = txtApellido;
    }

    public JTextField getTxtContrasena() {
        return txtContrasena;
    }

    public void setTxtContrasena(JTextField txtContrasena) {
        this.txtContrasena = txtContrasena;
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

    public JTextField getTxtNumeroId() {
        return txtNumeroId;
    }

    public void setTxtNumeroId(JTextField txtNumeroId) {
        this.txtNumeroId = txtNumeroId;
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

    
   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlRregistro = new javax.swing.JPanel();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        title = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        lblNombre1 = new javax.swing.JLabel();
        txtNumeroId = new javax.swing.JTextField();
        cmTipoUsuario = new javax.swing.JComboBox<>();
        lblNombre2 = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        lblNombre3 = new javax.swing.JLabel();
        lblNombre4 = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JTextField();
        lblNombre5 = new javax.swing.JLabel();
        pnlDomiciliario = new javax.swing.JPanel();
        txtPlaca = new javax.swing.JTextField();
        lblTelefono1 = new javax.swing.JLabel();
        lblApellido1 = new javax.swing.JLabel();
        cmTipoVehiculo = new javax.swing.JComboBox<>();
        txtCorreo = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1087, 670));
        setMinimumSize(new java.awt.Dimension(1087, 670));

        pnlRregistro.setBackground(new java.awt.Color(0, 0, 0));
        pnlRregistro.setMaximumSize(new java.awt.Dimension(1030, 458));
        pnlRregistro.setMinimumSize(new java.awt.Dimension(1030, 458));
        pnlRregistro.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblNombre.setBackground(new java.awt.Color(204, 204, 204));
        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(204, 204, 204));
        lblNombre.setText("NOMBRE");
        pnlRregistro.add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 310, 60, -1));

        txtNombre.setBackground(new java.awt.Color(153, 153, 153));
        pnlRregistro.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 340, 272, 40));

        lblApellido.setBackground(new java.awt.Color(204, 204, 204));
        lblApellido.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblApellido.setForeground(new java.awt.Color(204, 204, 204));
        lblApellido.setText("APELLIDO");
        pnlRregistro.add(lblApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 410, 90, -1));

        txtApellido.setBackground(new java.awt.Color(153, 153, 153));
        pnlRregistro.add(txtApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 440, 272, 40));

        txtTelefono.setBackground(new java.awt.Color(153, 153, 153));
        txtTelefono.setToolTipText("");
        pnlRregistro.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 540, 271, 40));

        lblTelefono.setBackground(new java.awt.Color(204, 204, 204));
        lblTelefono.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTelefono.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono.setText("TELÉFONO");
        pnlRregistro.add(lblTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 510, 90, -1));

        title.setBackground(new java.awt.Color(255, 255, 255));
        title.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        title.setForeground(new java.awt.Color(204, 204, 204));
        title.setText("REGISTRAR NUEVO USUARIO");
        pnlRregistro.add(title, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 30, 450, -1));

        jSeparator1.setForeground(new java.awt.Color(204, 204, 204));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator1.setPreferredSize(new java.awt.Dimension(200, 10));
        pnlRregistro.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(376, 104, 24, 503));

        lblNombre1.setBackground(new java.awt.Color(204, 204, 204));
        lblNombre1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNombre1.setForeground(new java.awt.Color(204, 204, 204));
        lblNombre1.setText("TIPO DE USUARIO");
        pnlRregistro.add(lblNombre1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, 180, -1));

        txtNumeroId.setBackground(new java.awt.Color(153, 153, 153));
        pnlRregistro.add(txtNumeroId, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 240, 272, 40));

        cmTipoUsuario.setBackground(new java.awt.Color(153, 153, 153));
        cmTipoUsuario.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        cmTipoUsuario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cliente", "Domiciliario" }));
        pnlRregistro.add(cmTipoUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, 272, 42));

        lblNombre2.setBackground(new java.awt.Color(204, 204, 204));
        lblNombre2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNombre2.setForeground(new java.awt.Color(204, 204, 204));
        lblNombre2.setText("NÚMERO DE IDENTIFICACIÓN");
        pnlRregistro.add(lblNombre2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 210, 200, -1));

        txtDireccion.setBackground(new java.awt.Color(153, 153, 153));
        pnlRregistro.add(txtDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 140, 272, 40));

        lblNombre3.setBackground(new java.awt.Color(204, 204, 204));
        lblNombre3.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNombre3.setForeground(new java.awt.Color(204, 204, 204));
        lblNombre3.setText("CORREO ELECTRÓNICO");
        pnlRregistro.add(lblNombre3, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 210, 180, -1));

        lblNombre4.setBackground(new java.awt.Color(204, 204, 204));
        lblNombre4.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNombre4.setForeground(new java.awt.Color(204, 204, 204));
        lblNombre4.setText("CONTRASEÑA");
        pnlRregistro.add(lblNombre4, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 310, 120, -1));

        txtContrasena.setBackground(new java.awt.Color(153, 153, 153));
        pnlRregistro.add(txtContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 340, 272, 40));

        lblNombre5.setBackground(new java.awt.Color(204, 204, 204));
        lblNombre5.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNombre5.setForeground(new java.awt.Color(204, 204, 204));
        lblNombre5.setText("DIRECCIÓN");
        pnlRregistro.add(lblNombre5, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 110, 180, -1));

        pnlDomiciliario.setBackground(new java.awt.Color(0, 0, 0));
        pnlDomiciliario.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtPlaca.setBackground(new java.awt.Color(204, 204, 204));
        txtPlaca.setToolTipText("");
        pnlDomiciliario.add(txtPlaca, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 273, 40));

        lblTelefono1.setBackground(new java.awt.Color(204, 204, 204));
        lblTelefono1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTelefono1.setForeground(new java.awt.Color(204, 204, 204));
        lblTelefono1.setText("NUMÉRO DE PLACA O IDENTIFICACIÓN DE V.");
        pnlDomiciliario.add(lblTelefono1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 290, -1));

        lblApellido1.setBackground(new java.awt.Color(204, 204, 204));
        lblApellido1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblApellido1.setForeground(new java.awt.Color(204, 204, 204));
        lblApellido1.setText("MEDIO DE TRANSPORTE");
        pnlDomiciliario.add(lblApellido1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 13, 162, -1));

        cmTipoVehiculo.setBackground(new java.awt.Color(204, 204, 204));
        cmTipoVehiculo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        cmTipoVehiculo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "Bicicleta", "Motocicleta", "Automóvil" }));
        pnlDomiciliario.add(cmTipoVehiculo, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 37, 274, 42));

        pnlRregistro.add(pnlDomiciliario, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 400, 300, 200));

        txtCorreo.setBackground(new java.awt.Color(153, 153, 153));
        pnlRregistro.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 240, 272, 40));

        jPanel2.setBackground(new java.awt.Color(51, 153, 255));

        btnRegistrar.setBackground(new java.awt.Color(51, 204, 0));
        btnRegistrar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnRegistrar.setText("REGISTRAR");
        btnRegistrar.setBorderPainted(false);
        btnRegistrar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(46, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(589, Short.MAX_VALUE)
                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );

        pnlRregistro.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(807, 0, 280, 670));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlRregistro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlRregistro, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cmTipoUsuario;
    private javax.swing.JComboBox<String> cmTipoVehiculo;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblApellido1;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblNombre1;
    private javax.swing.JLabel lblNombre2;
    private javax.swing.JLabel lblNombre3;
    private javax.swing.JLabel lblNombre4;
    private javax.swing.JLabel lblNombre5;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTelefono1;
    private javax.swing.JPanel pnlDomiciliario;
    private javax.swing.JPanel pnlRregistro;
    private javax.swing.JLabel title;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtContrasena;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNumeroId;
    private javax.swing.JTextField txtPlaca;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
