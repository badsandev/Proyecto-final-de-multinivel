package vista;

import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JToolBar;

public class frmCliente extends javax.swing.JFrame {

    public frmCliente() {
        initComponents();
    }

    public JMenuItem getBtnRealizarPedid() {
        return btnRealizarPedid;
    }

    public JToolBar getBarraBotones() {
        return BarraBotones;
    }

    public void setBarraBotones(JToolBar BarraBotones) {
        this.BarraBotones = BarraBotones;
    }

    public JMenuBar getMenuBarra() {
        return menuBarra;
    }

    public void setMenuBarra(JMenuBar menuBarra) {
        this.menuBarra = menuBarra;
    }
    
    

    public void setBtnRealizarPedid(JMenuItem btnRealizarPedid) {
        this.btnRealizarPedid = btnRealizarPedid;
    }

    public JMenuItem getBtnPedidosPendientes() {
        return btnPedidosPendientes;
    }

    public void setBtnPedidosPendientes(JMenuItem btnPedidosPendientes) {
        this.btnPedidosPendientes = btnPedidosPendientes;
    }

    public JDesktopPane getContenedor() {
        return contenedor;
    }

    public void setContenedor(JDesktopPane contenedor) {
        this.contenedor = contenedor;
    }

    public JMenuItem getBtnConsultarHistorialPedidos() {
        return btnConsultarHistorialPedidos;
    }

    public void setBtnConsultarHistorialPedidos(JMenuItem btnConsultarHistorialPedidos) {
        this.btnConsultarHistorialPedidos = btnConsultarHistorialPedidos;
    }

    public JMenu getBtnSalir() {
        return btnSalir;
    }

    public void setBtnSalir(JMenu btnSalir) {
        this.btnSalir = btnSalir;
    }

    public JMenu getBtnRealizarPedido() {
        return btnRealizarPedido;
    }

    public void setBtnRealizarPedido(JMenu btnRealizarPedido) {
        this.btnRealizarPedido = btnRealizarPedido;
    }

    public JButton getHbtnHistorial() {
        return hbtnHistorial;
    }

    public void setHbtnHistorial(JButton hbtnHistorial) {
        this.hbtnHistorial = hbtnHistorial;
    }

    public JButton getHbtnPedidosPend() {
        return hbtnPedidosPend;
    }

    public void setHbtnPedidosPend(JButton hbtnPedidosPend) {
        this.hbtnPedidosPend = hbtnPedidosPend;
    }

    public JButton getHbtnRealizarP() {
        return hbtnRealizarP;
    }

    public void setHbtnRealizarP(JButton hbtnRealizarP) {
        this.hbtnRealizarP = hbtnRealizarP;
    }

    public JButton getHbtnSalir() {
        return hbtnSalir;
    }

    public void setHbtnSalir(JButton hbtnSalir) {
        this.hbtnSalir = hbtnSalir;
    }
    
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        contenedor = new javax.swing.JDesktopPane();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        BarraBotones = new javax.swing.JToolBar();
        hbtnRealizarP = new javax.swing.JButton();
        hbtnPedidosPend = new javax.swing.JButton();
        hbtnHistorial = new javax.swing.JButton();
        hbtnSalir = new javax.swing.JButton();
        menuBarra = new javax.swing.JMenuBar();
        btnRealizarPedido = new javax.swing.JMenu();
        btnRealizarPedid = new javax.swing.JMenuItem();
        btnPedidosPendientes = new javax.swing.JMenuItem();
        editMenu = new javax.swing.JMenu();
        btnConsultarHistorialPedidos = new javax.swing.JMenuItem();
        btnSalir = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1100, 750));
        setMinimumSize(new java.awt.Dimension(1100, 750));

        contenedor.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setBackground(new java.awt.Color(51, 153, 255));
        jLabel1.setForeground(new java.awt.Color(51, 153, 255));
        jLabel1.setText(" 🍽️ ¡Gracias por elegirnos! 🍷  Estamos encantados de tenerte aquí. En nuestro sistema, podrás explorar nuestro delicioso menú,  realizar pedidos de manera");
        contenedor.add(jLabel1);
        jLabel1.setBounds(20, 530, 1060, 30);

        jLabel2.setBackground(new java.awt.Color(51, 153, 255));
        jLabel2.setForeground(new java.awt.Color(51, 153, 255));
        jLabel2.setText("¡ El equipo de La tienda de mi tía!");
        contenedor.add(jLabel2);
        jLabel2.setBounds(20, 590, 230, 30);

        jLabel3.setBackground(new java.awt.Color(51, 153, 255));
        jLabel3.setForeground(new java.awt.Color(51, 153, 255));
        jLabel3.setText(" rápida y disfrutar de una experiencia gastronómica única.  ¡Que disfrutes de tu comida!  Bon appétit,");
        contenedor.add(jLabel3);
        jLabel3.setBounds(20, 560, 910, 30);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/plato1.png"))); // NOI18N
        contenedor.add(jLabel4);
        jLabel4.setBounds(660, 140, 630, 380);

        jLabel5.setBackground(new java.awt.Color(51, 153, 255));
        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 153, 255));
        jLabel5.setText("¡Bienvenido/a nombre! ");
        contenedor.add(jLabel5);
        jLabel5.setBounds(170, 110, 540, 60);

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/user.png"))); // NOI18N
        contenedor.add(jLabel6);
        jLabel6.setBounds(30, 60, 140, 140);

        BarraBotones.setRollover(true);

        hbtnRealizarP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/add-cart_3101471.png"))); // NOI18N
        hbtnRealizarP.setToolTipText("Nueva venta");
        hbtnRealizarP.setFocusable(false);
        hbtnRealizarP.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnRealizarP.setMaximumSize(new java.awt.Dimension(230, 35));
        hbtnRealizarP.setMinimumSize(new java.awt.Dimension(230, 35));
        hbtnRealizarP.setName(""); // NOI18N
        hbtnRealizarP.setPreferredSize(new java.awt.Dimension(100, 30));
        hbtnRealizarP.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BarraBotones.add(hbtnRealizarP);

        hbtnPedidosPend.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/delivery-time_1411502.png"))); // NOI18N
        hbtnPedidosPend.setToolTipText("Pedidos pendientes");
        hbtnPedidosPend.setFocusable(false);
        hbtnPedidosPend.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnPedidosPend.setMaximumSize(new java.awt.Dimension(230, 35));
        hbtnPedidosPend.setMinimumSize(new java.awt.Dimension(230, 35));
        hbtnPedidosPend.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        hbtnPedidosPend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hbtnPedidosPendActionPerformed(evt);
            }
        });
        BarraBotones.add(hbtnPedidosPend);

        hbtnHistorial.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/menu_1277782.png"))); // NOI18N
        hbtnHistorial.setToolTipText("Gestionar carta");
        hbtnHistorial.setFocusable(false);
        hbtnHistorial.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnHistorial.setMaximumSize(new java.awt.Dimension(230, 35));
        hbtnHistorial.setMinimumSize(new java.awt.Dimension(230, 35));
        hbtnHistorial.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        hbtnHistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hbtnHistorialActionPerformed(evt);
            }
        });
        BarraBotones.add(hbtnHistorial);

        hbtnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/emergency-exit_4008990.png"))); // NOI18N
        hbtnSalir.setToolTipText("Nuevo cliente");
        hbtnSalir.setFocusable(false);
        hbtnSalir.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnSalir.setMaximumSize(new java.awt.Dimension(230, 35));
        hbtnSalir.setMinimumSize(new java.awt.Dimension(230, 35));
        hbtnSalir.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BarraBotones.add(hbtnSalir);

        menuBarra.setBackground(new java.awt.Color(204, 204, 204));

        btnRealizarPedido.setBackground(new java.awt.Color(204, 204, 204));
        btnRealizarPedido.setMnemonic('f');
        btnRealizarPedido.setText("Realizar pedido");
        btnRealizarPedido.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnRealizarPedido.setMaximumSize(new java.awt.Dimension(160, 45));
        btnRealizarPedido.setMinimumSize(new java.awt.Dimension(160, 45));
        btnRealizarPedido.setPreferredSize(new java.awt.Dimension(160, 45));

        btnRealizarPedid.setMnemonic('x');
        btnRealizarPedid.setText("Nuevo");
        btnRealizarPedido.add(btnRealizarPedid);

        btnPedidosPendientes.setMnemonic('x');
        btnPedidosPendientes.setText("Pendientes");
        btnPedidosPendientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPedidosPendientesActionPerformed(evt);
            }
        });
        btnRealizarPedido.add(btnPedidosPendientes);

        menuBarra.add(btnRealizarPedido);

        editMenu.setBackground(new java.awt.Color(204, 204, 204));
        editMenu.setMnemonic('e');
        editMenu.setText("Historial de pedidos");
        editMenu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        editMenu.setMaximumSize(new java.awt.Dimension(160, 45));
        editMenu.setMinimumSize(new java.awt.Dimension(160, 45));
        editMenu.setPreferredSize(new java.awt.Dimension(160, 45));

        btnConsultarHistorialPedidos.setMnemonic('y');
        btnConsultarHistorialPedidos.setText("Consultar");
        editMenu.add(btnConsultarHistorialPedidos);

        menuBarra.add(editMenu);

        btnSalir.setBackground(new java.awt.Color(153, 153, 153));
        btnSalir.setMnemonic('h');
        btnSalir.setText("Salir");
        btnSalir.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnSalir.setMaximumSize(new java.awt.Dimension(160, 45));
        btnSalir.setMinimumSize(new java.awt.Dimension(160, 45));
        btnSalir.setPreferredSize(new java.awt.Dimension(160, 45));
        menuBarra.add(btnSalir);

        setJMenuBar(menuBarra);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, 1100, Short.MAX_VALUE)
            .addComponent(BarraBotones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(BarraBotones, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, 654, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPedidosPendientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPedidosPendientesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnPedidosPendientesActionPerformed

    private void hbtnPedidosPendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hbtnPedidosPendActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hbtnPedidosPendActionPerformed

    private void hbtnHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hbtnHistorialActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hbtnHistorialActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToolBar BarraBotones;
    private javax.swing.JMenuItem btnConsultarHistorialPedidos;
    private javax.swing.JMenuItem btnPedidosPendientes;
    private javax.swing.JMenuItem btnRealizarPedid;
    private javax.swing.JMenu btnRealizarPedido;
    private javax.swing.JMenu btnSalir;
    private javax.swing.JDesktopPane contenedor;
    private javax.swing.JMenu editMenu;
    private javax.swing.JButton hbtnHistorial;
    private javax.swing.JButton hbtnPedidosPend;
    private javax.swing.JButton hbtnRealizarP;
    private javax.swing.JButton hbtnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JMenuBar menuBarra;
    // End of variables declaration//GEN-END:variables

}
