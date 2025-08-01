
package vista;

import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;


public class frmDomiciliario extends javax.swing.JFrame {


    public frmDomiciliario() {
        initComponents();
    }

    public JMenuItem getBtnHistorialPedidos() {
        return btnHistorialPedidos;
    }

    public JMenu getBtnSalir() {
        return btnSalir;
    }

    public void setBtnSalir(JMenu btnSalir) {
        this.btnSalir = btnSalir;
    }

    public JButton getHbtnSalir() {
        return hbtnSalir;
    }

    public void setHbtnSalir(JButton hbtnSalir) {
        this.hbtnSalir = hbtnSalir;
    }
    
    

    public void setBtnHistorialPedidos(JMenuItem btnHistorialPedidos) {
        this.btnHistorialPedidos = btnHistorialPedidos;
    }

    public JMenuItem getBtnPedidosAceptados() {
        return btnPedidosAceptados;
    }

    public void setBtnPedidosAceptados(JMenuItem btnPedidosAceptados) {
        this.btnPedidosAceptados = btnPedidosAceptados;
    }

    public JMenuItem getBtnPedidosPendientes() {
        return btnPedidosPendientes;
    }

    public void setBtnPedidosPendientes(JMenuItem btnPedidosPendientes) {
        this.btnPedidosPendientes = btnPedidosPendientes;
    }

    public JLabel getLblFecha() {
        return lblFecha;
    }

    public void setLblFecha(JLabel lblFecha) {
        this.lblFecha = lblFecha;
    }

    public JLabel getLblHora() {
        return lblHora;
    }

    public void setLblHora(JLabel lblHora) {
        this.lblHora = lblHora;
    }

    public JDesktopPane getContenedor() {
        return contenedor;
    }

    public void setContenedor(JDesktopPane contenedor) {
        this.contenedor = contenedor;
    }

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        contenedor = new javax.swing.JDesktopPane();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        lblHora = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jToolBar1 = new javax.swing.JToolBar();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        hbtnSalir = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        fileMenu1 = new javax.swing.JMenu();
        btnPedidosPendientes = new javax.swing.JMenuItem();
        btnPedidosAceptados = new javax.swing.JMenuItem();
        fileMenu2 = new javax.swing.JMenu();
        btnHistorialPedidos = new javax.swing.JMenuItem();
        btnSalir = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1100, 750));
        setMinimumSize(new java.awt.Dimension(1100, 750));

        contenedor.setBackground(new java.awt.Color(0, 0, 0));

        jLabel2.setBackground(new java.awt.Color(204, 204, 204));
        jLabel2.setForeground(new java.awt.Color(204, 204, 0));
        contenedor.add(jLabel2);
        jLabel2.setBounds(20, 360, 1060, 30);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/18157292-removebg-preview.png"))); // NOI18N
        contenedor.add(jLabel1);
        jLabel1.setBounds(510, 170, 570, 430);

        jLabel4.setBackground(new java.awt.Color(204, 204, 204));
        jLabel4.setForeground(new java.awt.Color(51, 153, 255));
        jLabel4.setText("🌟 ¡Nos enorgullece tenerte en nuestro equipo de domiciliarios.  ! 🌟");
        contenedor.add(jLabel4);
        jLabel4.setBounds(20, 520, 390, 30);

        jLabel7.setBackground(new java.awt.Color(204, 204, 204));
        jLabel7.setForeground(new java.awt.Color(51, 153, 255));
        jLabel7.setText("Tu dedicación hará posible que nuestros clientes disfruten de un servicio rápido y confiable.");
        contenedor.add(jLabel7);
        jLabel7.setBounds(20, 550, 500, 30);

        jPanel1.setBackground(new java.awt.Color(51, 153, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(51, 153, 255));

        jLabel8.setBackground(new java.awt.Color(204, 204, 204));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Fecha: ");

        jLabel3.setBackground(new java.awt.Color(204, 204, 204));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Hora:");

        lblFecha.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N

        lblHora.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblFecha, javax.swing.GroupLayout.DEFAULT_SIZE, 102, Short.MAX_VALUE)
                    .addComponent(lblHora, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(186, 186, 186))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHora, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 200, 110));

        contenedor.add(jPanel1);
        jPanel1.setBounds(780, 0, 320, 610);

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/user.png"))); // NOI18N
        contenedor.add(jLabel6);
        jLabel6.setBounds(30, 20, 140, 140);

        jLabel5.setBackground(new java.awt.Color(255, 255, 0));
        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 153, 255));
        jLabel5.setText("¡Bienvenido/a nombre! ");
        contenedor.add(jLabel5);
        jLabel5.setBounds(170, 40, 540, 60);

        jButton5.setToolTipText("Gestionar clientes");
        jButton5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton5.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        contenedor.add(jButton5);
        jButton5.setBounds(1060, 150, 72, 7);

        jToolBar1.setRollover(true);

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/fast-delivery_3246640.png"))); // NOI18N
        jButton1.setToolTipText("Nueva venta");
        jButton1.setFocusable(false);
        jButton1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton1.setMaximumSize(new java.awt.Dimension(230, 35));
        jButton1.setMinimumSize(new java.awt.Dimension(230, 35));
        jButton1.setName(""); // NOI18N
        jButton1.setPreferredSize(new java.awt.Dimension(100, 30));
        jButton1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(jButton1);

        jButton2.setToolTipText("Pedidos pendientes");
        jButton2.setFocusable(false);
        jButton2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton2.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jToolBar1.add(jButton2);

        jButton14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/food_5977253.png"))); // NOI18N
        jButton14.setToolTipText("Pedidos pendientes");
        jButton14.setFocusable(false);
        jButton14.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton14.setMaximumSize(new java.awt.Dimension(230, 35));
        jButton14.setMinimumSize(new java.awt.Dimension(230, 35));
        jButton14.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        jToolBar1.add(jButton14);

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/menu_1277782.png"))); // NOI18N
        jButton3.setToolTipText("Gestionar carta");
        jButton3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton3.setMaximumSize(new java.awt.Dimension(230, 35));
        jButton3.setMinimumSize(new java.awt.Dimension(230, 35));
        jButton3.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jToolBar1.add(jButton3);

        hbtnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/emergency-exit_4008990.png"))); // NOI18N
        hbtnSalir.setToolTipText("Nuevo cliente");
        hbtnSalir.setFocusable(false);
        hbtnSalir.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnSalir.setMaximumSize(new java.awt.Dimension(230, 35));
        hbtnSalir.setMinimumSize(new java.awt.Dimension(230, 35));
        hbtnSalir.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(hbtnSalir);

        jButton6.setToolTipText("Nuevo domiciliario");
        jButton6.setFocusable(false);
        jButton6.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton6.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(jButton6);

        jButton9.setToolTipText("Actualizar inventario");
        jButton9.setFocusable(false);
        jButton9.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton9.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(jButton9);

        menuBar.setBackground(new java.awt.Color(204, 204, 204));

        fileMenu1.setMnemonic('f');
        fileMenu1.setText("Pedidos");
        fileMenu1.setMaximumSize(new java.awt.Dimension(160, 45));
        fileMenu1.setMinimumSize(new java.awt.Dimension(160, 45));
        fileMenu1.setPreferredSize(new java.awt.Dimension(160, 45));

        btnPedidosPendientes.setMnemonic('x');
        btnPedidosPendientes.setText("Pendientes");
        fileMenu1.add(btnPedidosPendientes);

        btnPedidosAceptados.setMnemonic('x');
        btnPedidosAceptados.setText("Aceptados");
        fileMenu1.add(btnPedidosAceptados);

        menuBar.add(fileMenu1);

        fileMenu2.setMnemonic('f');
        fileMenu2.setText("Historial de pedidos");
        fileMenu2.setMaximumSize(new java.awt.Dimension(160, 45));
        fileMenu2.setMinimumSize(new java.awt.Dimension(160, 45));
        fileMenu2.setPreferredSize(new java.awt.Dimension(160, 45));

        btnHistorialPedidos.setMnemonic('x');
        btnHistorialPedidos.setText("Consultar");
        btnHistorialPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistorialPedidosActionPerformed(evt);
            }
        });
        fileMenu2.add(btnHistorialPedidos);

        menuBar.add(fileMenu2);

        btnSalir.setMnemonic('f');
        btnSalir.setText("Salir");
        btnSalir.setMaximumSize(new java.awt.Dimension(160, 45));
        btnSalir.setMinimumSize(new java.awt.Dimension(160, 45));
        btnSalir.setPreferredSize(new java.awt.Dimension(160, 45));
        menuBar.add(btnSalir);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, 1100, Short.MAX_VALUE)
            .addComponent(jToolBar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, 648, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHistorialPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialPedidosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnHistorialPedidosActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton14ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem btnHistorialPedidos;
    private javax.swing.JMenuItem btnPedidosAceptados;
    private javax.swing.JMenuItem btnPedidosPendientes;
    private javax.swing.JMenu btnSalir;
    private javax.swing.JDesktopPane contenedor;
    private javax.swing.JMenu fileMenu1;
    private javax.swing.JMenu fileMenu2;
    private javax.swing.JButton hbtnSalir;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblHora;
    private javax.swing.JMenuBar menuBar;
    // End of variables declaration//GEN-END:variables

}
