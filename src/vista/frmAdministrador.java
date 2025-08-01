
package vista;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

public class frmAdministrador extends javax.swing.JFrame {

    public frmAdministrador() {
        initComponents();
        FlatLightLaf.setup();

    }



    public JPanel getPnlFecha() {
        return pnlFecha;
    }

    public void setPnlFecha(JPanel pnlFecha) {
        this.pnlFecha = pnlFecha;
    }
    
    

    public JMenuBar getMenuBarr() {
        return menuBarr;
    }

    public void setMenuBarr(JMenuBar menuBarr) {
        this.menuBarr = menuBarr;
    }

    

    public void setMenuBar(JMenuBar menuBar) {
        this.menuBarr = menuBar;
    }
    
    

    public JMenuItem getBtnGestionarCliente() {
        return btnGestionarCliente;
    }

    public void setBtnGestionarCliente(JMenuItem btnGestionarCliente) {
        this.btnGestionarCliente = btnGestionarCliente;
    }

    public JMenuItem getBtnGestionarDomiciliario() {
        return btnGestionarDomiciliario;
    }

    public void setBtnGestionarDomiciliario(JMenuItem btnGestionarDomiciliario) {
        this.btnGestionarDomiciliario = btnGestionarDomiciliario;
    }

    public JMenuItem getBtnGestionarVentas() {
        return btnGestionarVentas;
    }

    public void setBtnGestionarVentas(JMenuItem btnGestionarVentas) {
        this.btnGestionarVentas = btnGestionarVentas;
    }

    public JMenuItem getBtnNuevaVenta() {
        return btnNuevaVenta;
    }

    public void setBtnNuevaVenta(JMenuItem btnNuevaVenta) {
        this.btnNuevaVenta = btnNuevaVenta;
    }


    public JMenuItem getBtnPedidosPendientes() {
        return btnPedidosPendientes;
    }

    public void setBtnPedidosPendientes(JMenuItem btnPedidosPendientes) {
        this.btnPedidosPendientes = btnPedidosPendientes;
    }

    public JMenu getBtnSalir() {
        return btnSalir;
    }

    public void setBtnSalir(JMenu btnSalir) {
        this.btnSalir = btnSalir;
    }

    
    public JDesktopPane getContenedor() {
        return contenedor;
    }

    public void setContenedor(JDesktopPane contenedor) {
        this.contenedor = contenedor;
    }

    public JMenuItem getBtnGestionarInventario() {
        return btnGestionarInventario;
    }

    public void setBtnGestionarInventario(JMenuItem btnGestionarInventario) {
        this.btnGestionarInventario = btnGestionarInventario;
    }

    public JButton getHbtnNuevoP() {
        return hbtnNuevoP;
    }

    public void setHbtnNuevoP(JButton hbtnNuevoP) {
        this.hbtnNuevoP = hbtnNuevoP;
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

    public JMenuItem getBtnConsolidadoSemanal() {
        return btnConsolidadoSemanal;
    }

    public void setBtnConsolidadoSemanal(JMenuItem btnConsolidadoSemanal) {
        this.btnConsolidadoSemanal = btnConsolidadoSemanal;
    }

    public JButton getHbtnConsolidadoS() {
        return hbtnConsolidadoS;
    }

    public void setHbtnConsolidadoS(JButton hbtnConsolidadoS) {
        this.hbtnConsolidadoS = hbtnConsolidadoS;
    }

    public JButton getHbtnGestionarC() {
        return hbtnGestionarC;
    }

    public void setHbtnGestionarC(JButton hbtnGestionarC) {
        this.hbtnGestionarC = hbtnGestionarC;
    }

    public JButton getHbtnGestionarCarta() {
        return hbtnGestionarCarta;
    }

    public void setHbtnGestionarCarta(JButton hbtnGestionarCarta) {
        this.hbtnGestionarCarta = hbtnGestionarCarta;
    }

    public JButton getHbtnGestionarD() {
        return hbtnGestionarD;
    }

    public void setHbtnGestionarD(JButton hbtnGestionarD) {
        this.hbtnGestionarD = hbtnGestionarD;
    }

    public JButton getHbtnGestionarInv() {
        return hbtnGestionarInv;
    }

    public void setHbtnGestionarInv(JButton hbtnGestionarInv) {
        this.hbtnGestionarInv = hbtnGestionarInv;
    }

    public JButton getHbtnHoraFecha() {
        return hbtnHoraFecha;
    }

    public void setHbtnHoraFecha(JButton hbtnHoraFecha) {
        this.hbtnHoraFecha = hbtnHoraFecha;
    }

    public JButton getHbtnNuevoC() {
        return hbtnNuevoC;
    }

    public void setHbtnNuevoC(JButton hbtnNuevoC) {
        this.hbtnNuevoC = hbtnNuevoC;
    }

    public JButton getHbtnPedidosP() {
        return hbtnPedidosP;
    }

    public void setHbtnPedidosP(JButton hbtnPedidosP) {
        this.hbtnPedidosP = hbtnPedidosP;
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
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        pnlFecha = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblHora = new javax.swing.JLabel();
        jToolBar1 = new javax.swing.JToolBar();
        hbtnNuevoP = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        hbtnPedidosP = new javax.swing.JButton();
        hbtnGestionarCarta = new javax.swing.JButton();
        hbtnNuevoC = new javax.swing.JButton();
        hbtnGestionarC = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        hbtnGestionarD = new javax.swing.JButton();
        hbtnConsolidadoS = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        hbtnGestionarInv = new javax.swing.JButton();
        hbtnHoraFecha = new javax.swing.JButton();
        hbtnSalir = new javax.swing.JButton();
        menuBarr = new javax.swing.JMenuBar();
        mnDespacho = new javax.swing.JMenu();
        btnNuevaVenta = new javax.swing.JMenuItem();
        btnPedidosPendientes = new javax.swing.JMenuItem();
        mnMenu = new javax.swing.JMenu();
        opcGestionarMenu = new javax.swing.JMenuItem();
        mnCliente = new javax.swing.JMenu();
        btnGestionarCliente = new javax.swing.JMenuItem();
        mnDomiciliario = new javax.swing.JMenu();
        btnGestionarDomiciliario = new javax.swing.JMenuItem();
        mnVentas = new javax.swing.JMenu();
        btnGestionarVentas = new javax.swing.JMenuItem();
        btnConsolidadoSemanal = new javax.swing.JMenuItem();
        mnInventario = new javax.swing.JMenu();
        btnGestionarInventario = new javax.swing.JMenuItem();
        btnSalir = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1144, 836));
        setMinimumSize(new java.awt.Dimension(1144, 836));

        contenedor.setBackground(new java.awt.Color(0, 0, 0));
        contenedor.setMaximumSize(new java.awt.Dimension(1100, 740));
        contenedor.setMinimumSize(new java.awt.Dimension(1100, 740));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/—Pngtree—grandma cooking vector_18163673 (1).png"))); // NOI18N
        contenedor.add(jLabel2);
        jLabel2.setBounds(290, 40, 810, 800);

        jLabel1.setBackground(new java.awt.Color(204, 204, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 204));
        jLabel1.setText("La tienda de mi tía");
        contenedor.add(jLabel1);
        jLabel1.setBounds(10, 70, 410, 70);

        jPanel1.setBackground(new java.awt.Color(51, 153, 255));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1150, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 260, Short.MAX_VALUE)
        );

        contenedor.add(jPanel1);
        jPanel1.setBounds(0, 420, 1150, 260);

        pnlFecha.setBackground(new java.awt.Color(0, 0, 0));

        jLabel8.setBackground(new java.awt.Color(204, 204, 204));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 153, 255));
        jLabel8.setText("Fecha: ");

        lblFecha.setBackground(new java.awt.Color(204, 204, 204));
        lblFecha.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFecha.setForeground(new java.awt.Color(51, 153, 255));

        jLabel4.setBackground(new java.awt.Color(204, 204, 204));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 153, 255));
        jLabel4.setText("Hora:");

        lblHora.setBackground(new java.awt.Color(204, 204, 204));
        lblHora.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblHora.setForeground(new java.awt.Color(51, 153, 255));

        javax.swing.GroupLayout pnlFechaLayout = new javax.swing.GroupLayout(pnlFecha);
        pnlFecha.setLayout(pnlFechaLayout);
        pnlFechaLayout.setHorizontalGroup(
            pnlFechaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFechaLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(pnlFechaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlFechaLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addGap(7, 7, 7)
                        .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlFechaLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(6, 6, 6)
                        .addComponent(lblHora, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        pnlFechaLayout.setVerticalGroup(
            pnlFechaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFechaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFechaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(pnlFechaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(lblHora, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        contenedor.add(pnlFecha);
        pnlFecha.setBounds(10, 10, 190, 70);

        jToolBar1.setRollover(true);

        hbtnNuevoP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/online-order_3246740.png"))); // NOI18N
        hbtnNuevoP.setToolTipText("Nueva venta");
        hbtnNuevoP.setFocusable(false);
        hbtnNuevoP.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnNuevoP.setMaximumSize(new java.awt.Dimension(100, 35));
        hbtnNuevoP.setMinimumSize(new java.awt.Dimension(100, 35));
        hbtnNuevoP.setName(""); // NOI18N
        hbtnNuevoP.setPreferredSize(new java.awt.Dimension(100, 30));
        hbtnNuevoP.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(hbtnNuevoP);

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

        hbtnPedidosP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/time_2884608.png"))); // NOI18N
        hbtnPedidosP.setToolTipText("Pedidos pendientes");
        hbtnPedidosP.setFocusable(false);
        hbtnPedidosP.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnPedidosP.setMaximumSize(new java.awt.Dimension(100, 35));
        hbtnPedidosP.setMinimumSize(new java.awt.Dimension(100, 35));
        hbtnPedidosP.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        hbtnPedidosP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hbtnPedidosPActionPerformed(evt);
            }
        });
        jToolBar1.add(hbtnPedidosP);

        hbtnGestionarCarta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/restaurant_10919983.png"))); // NOI18N
        hbtnGestionarCarta.setToolTipText("Gestionar carta");
        hbtnGestionarCarta.setFocusable(false);
        hbtnGestionarCarta.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnGestionarCarta.setMaximumSize(new java.awt.Dimension(100, 35));
        hbtnGestionarCarta.setMinimumSize(new java.awt.Dimension(100, 35));
        hbtnGestionarCarta.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        hbtnGestionarCarta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hbtnGestionarCartaActionPerformed(evt);
            }
        });
        jToolBar1.add(hbtnGestionarCarta);

        hbtnNuevoC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/new-employee_15597851.png"))); // NOI18N
        hbtnNuevoC.setToolTipText("Nuevo cliente");
        hbtnNuevoC.setFocusable(false);
        hbtnNuevoC.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnNuevoC.setMaximumSize(new java.awt.Dimension(100, 35));
        hbtnNuevoC.setMinimumSize(new java.awt.Dimension(100, 35));
        hbtnNuevoC.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(hbtnNuevoC);

        hbtnGestionarC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/retention_18416127.png"))); // NOI18N
        hbtnGestionarC.setToolTipText("Gestionar carta");
        hbtnGestionarC.setFocusable(false);
        hbtnGestionarC.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnGestionarC.setMaximumSize(new java.awt.Dimension(100, 35));
        hbtnGestionarC.setMinimumSize(new java.awt.Dimension(100, 35));
        hbtnGestionarC.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        hbtnGestionarC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hbtnGestionarCActionPerformed(evt);
            }
        });
        jToolBar1.add(hbtnGestionarC);

        jButton5.setToolTipText("Gestionar clientes");
        jButton5.setFocusable(false);
        jButton5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton5.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(jButton5);

        jButton6.setToolTipText("Nuevo domiciliario");
        jButton6.setFocusable(false);
        jButton6.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton6.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(jButton6);

        hbtnGestionarD.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/human-resources_1329399.png"))); // NOI18N
        hbtnGestionarD.setToolTipText("Gestionar domiciliarios");
        hbtnGestionarD.setFocusable(false);
        hbtnGestionarD.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnGestionarD.setMaximumSize(new java.awt.Dimension(100, 35));
        hbtnGestionarD.setMinimumSize(new java.awt.Dimension(100, 35));
        hbtnGestionarD.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(hbtnGestionarD);

        hbtnConsolidadoS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/calendar_2064999.png"))); // NOI18N
        hbtnConsolidadoS.setToolTipText("Consultar consolidado semanal");
        hbtnConsolidadoS.setFocusable(false);
        hbtnConsolidadoS.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnConsolidadoS.setMaximumSize(new java.awt.Dimension(100, 35));
        hbtnConsolidadoS.setMinimumSize(new java.awt.Dimension(100, 35));
        hbtnConsolidadoS.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(hbtnConsolidadoS);

        jButton9.setToolTipText("Actualizar inventario");
        jButton9.setFocusable(false);
        jButton9.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton9.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(jButton9);

        hbtnGestionarInv.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/return_8278191.png"))); // NOI18N
        hbtnGestionarInv.setToolTipText("Gestionar inventario");
        hbtnGestionarInv.setFocusable(false);
        hbtnGestionarInv.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnGestionarInv.setMaximumSize(new java.awt.Dimension(100, 35));
        hbtnGestionarInv.setMinimumSize(new java.awt.Dimension(100, 35));
        hbtnGestionarInv.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(hbtnGestionarInv);

        hbtnHoraFecha.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/calendar_675627.png"))); // NOI18N
        hbtnHoraFecha.setToolTipText("Consultar hora y fecha");
        hbtnHoraFecha.setFocusable(false);
        hbtnHoraFecha.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnHoraFecha.setMaximumSize(new java.awt.Dimension(100, 35));
        hbtnHoraFecha.setMinimumSize(new java.awt.Dimension(100, 35));
        hbtnHoraFecha.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(hbtnHoraFecha);

        hbtnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/emergency-exit_4008990.png"))); // NOI18N
        hbtnSalir.setToolTipText("Nuevo cliente");
        hbtnSalir.setFocusable(false);
        hbtnSalir.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        hbtnSalir.setMaximumSize(new java.awt.Dimension(100, 35));
        hbtnSalir.setMinimumSize(new java.awt.Dimension(100, 35));
        hbtnSalir.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jToolBar1.add(hbtnSalir);

        menuBarr.setBackground(new java.awt.Color(204, 204, 204));

        mnDespacho.setBackground(new java.awt.Color(0, 102, 255));
        mnDespacho.setMnemonic('f');
        mnDespacho.setText("Despacho");
        mnDespacho.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mnDespacho.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mnDespacho.setMaximumSize(new java.awt.Dimension(160, 45));
        mnDespacho.setMinimumSize(new java.awt.Dimension(160, 45));
        mnDespacho.setPreferredSize(new java.awt.Dimension(160, 45));

        btnNuevaVenta.setMnemonic('o');
        btnNuevaVenta.setText("Nueva venta");
        mnDespacho.add(btnNuevaVenta);

        btnPedidosPendientes.setMnemonic('a');
        btnPedidosPendientes.setText("Pendientes");
        mnDespacho.add(btnPedidosPendientes);

        menuBarr.add(mnDespacho);

        mnMenu.setMnemonic('e');
        mnMenu.setText("Menú");
        mnMenu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mnMenu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mnMenu.setMaximumSize(new java.awt.Dimension(160, 45));
        mnMenu.setMinimumSize(new java.awt.Dimension(160, 45));
        mnMenu.setPreferredSize(new java.awt.Dimension(160, 45));

        opcGestionarMenu.setMnemonic('y');
        opcGestionarMenu.setText("Gestionar carta");
        mnMenu.add(opcGestionarMenu);

        menuBarr.add(mnMenu);

        mnCliente.setMnemonic('h');
        mnCliente.setText("Cliente");
        mnCliente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mnCliente.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mnCliente.setMaximumSize(new java.awt.Dimension(160, 45));
        mnCliente.setMinimumSize(new java.awt.Dimension(160, 45));
        mnCliente.setPreferredSize(new java.awt.Dimension(160, 45));

        btnGestionarCliente.setMnemonic('a');
        btnGestionarCliente.setText("Gestionar cliente");
        btnGestionarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGestionarClienteActionPerformed(evt);
            }
        });
        mnCliente.add(btnGestionarCliente);

        menuBarr.add(mnCliente);

        mnDomiciliario.setMnemonic('h');
        mnDomiciliario.setText("Domiciliarios");
        mnDomiciliario.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mnDomiciliario.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mnDomiciliario.setMaximumSize(new java.awt.Dimension(160, 45));
        mnDomiciliario.setMinimumSize(new java.awt.Dimension(160, 45));
        mnDomiciliario.setPreferredSize(new java.awt.Dimension(160, 45));

        btnGestionarDomiciliario.setMnemonic('a');
        btnGestionarDomiciliario.setText("Gestionar domiciliario");
        btnGestionarDomiciliario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGestionarDomiciliarioActionPerformed(evt);
            }
        });
        mnDomiciliario.add(btnGestionarDomiciliario);

        menuBarr.add(mnDomiciliario);

        mnVentas.setMnemonic('f');
        mnVentas.setText("Gestionar");
        mnVentas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mnVentas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mnVentas.setMaximumSize(new java.awt.Dimension(160, 45));
        mnVentas.setMinimumSize(new java.awt.Dimension(160, 45));
        mnVentas.setPreferredSize(new java.awt.Dimension(160, 45));

        btnGestionarVentas.setMnemonic('o');
        btnGestionarVentas.setText("Gestionar ventas");
        btnGestionarVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGestionarVentasActionPerformed(evt);
            }
        });
        mnVentas.add(btnGestionarVentas);

        btnConsolidadoSemanal.setMnemonic('a');
        btnConsolidadoSemanal.setText("Consolidado semanal");
        btnConsolidadoSemanal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsolidadoSemanalActionPerformed(evt);
            }
        });
        mnVentas.add(btnConsolidadoSemanal);

        menuBarr.add(mnVentas);

        mnInventario.setMnemonic('h');
        mnInventario.setText("Inventario");
        mnInventario.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        mnInventario.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mnInventario.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mnInventario.setMaximumSize(new java.awt.Dimension(160, 45));
        mnInventario.setMinimumSize(new java.awt.Dimension(160, 45));
        mnInventario.setPreferredSize(new java.awt.Dimension(160, 45));

        btnGestionarInventario.setMnemonic('a');
        btnGestionarInventario.setText("Actualizar stock");
        btnGestionarInventario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGestionarInventarioActionPerformed(evt);
            }
        });
        mnInventario.add(btnGestionarInventario);

        menuBarr.add(mnInventario);

        btnSalir.setMnemonic('h');
        btnSalir.setText("Salir");
        btnSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnSalir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSalir.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnSalir.setMaximumSize(new java.awt.Dimension(160, 45));
        btnSalir.setMinimumSize(new java.awt.Dimension(160, 45));
        btnSalir.setPreferredSize(new java.awt.Dimension(160, 45));
        menuBarr.add(btnSalir);

        setJMenuBar(menuBarr);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, 1144, Short.MAX_VALUE)
            .addComponent(jToolBar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, 740, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnGestionarDomiciliarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionarDomiciliarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGestionarDomiciliarioActionPerformed

    private void btnGestionarVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionarVentasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGestionarVentasActionPerformed

    private void btnGestionarInventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionarInventarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGestionarInventarioActionPerformed

    private void btnGestionarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionarClienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGestionarClienteActionPerformed

    private void btnConsolidadoSemanalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsolidadoSemanalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnConsolidadoSemanalActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void hbtnGestionarCartaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hbtnGestionarCartaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hbtnGestionarCartaActionPerformed

    private void hbtnGestionarCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hbtnGestionarCActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hbtnGestionarCActionPerformed

    private void hbtnPedidosPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hbtnPedidosPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hbtnPedidosPActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem btnConsolidadoSemanal;
    private javax.swing.JMenuItem btnGestionarCliente;
    private javax.swing.JMenuItem btnGestionarDomiciliario;
    private javax.swing.JMenuItem btnGestionarInventario;
    private javax.swing.JMenuItem btnGestionarVentas;
    private javax.swing.JMenuItem btnNuevaVenta;
    private javax.swing.JMenuItem btnPedidosPendientes;
    private javax.swing.JMenu btnSalir;
    private javax.swing.JDesktopPane contenedor;
    private javax.swing.JButton hbtnConsolidadoS;
    private javax.swing.JButton hbtnGestionarC;
    private javax.swing.JButton hbtnGestionarCarta;
    private javax.swing.JButton hbtnGestionarD;
    private javax.swing.JButton hbtnGestionarInv;
    private javax.swing.JButton hbtnHoraFecha;
    private javax.swing.JButton hbtnNuevoC;
    private javax.swing.JButton hbtnNuevoP;
    private javax.swing.JButton hbtnPedidosP;
    private javax.swing.JButton hbtnSalir;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblHora;
    private javax.swing.JMenuBar menuBarr;
    private javax.swing.JMenu mnCliente;
    private javax.swing.JMenu mnDespacho;
    private javax.swing.JMenu mnDomiciliario;
    private javax.swing.JMenu mnInventario;
    private javax.swing.JMenu mnMenu;
    private javax.swing.JMenu mnVentas;
    private javax.swing.JMenuItem opcGestionarMenu;
    private javax.swing.JPanel pnlFecha;
    // End of variables declaration//GEN-END:variables

}
