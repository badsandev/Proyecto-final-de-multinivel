
package vista;

import com.formdev.flatlaf.FlatLightLaf;
import com.toedter.calendar.JCalendar;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.UIManager;

public class frmConsolidadoSemanal extends javax.swing.JInternalFrame {


    public frmConsolidadoSemanal() {
        initComponents();
    }
    
    public void iniciarEstilo (){
        FlatLightLaf.setup();
        UIManager.put( "Button.arc", 777 );
        UIManager.put( "TextComponent.arc", 777 );
        
    }

    public JButton getjButton1() {
        return jButton1;
    }

    public void setjButton1(JButton jButton1) {
        this.jButton1 = jButton1;
    }

    public JCalendar getjCalendar1() {
        return jCalendar1;
    }

    public void setjCalendar1(JCalendar jCalendar1) {
        this.jCalendar1 = jCalendar1;
    }

    public JLabel getjLabel1() {
        return jLabel1;
    }

    public void setjLabel1(JLabel jLabel1) {
        this.jLabel1 = jLabel1;
    }

    public JPanel getjPanel1() {
        return jPanel1;
    }

    public void setjPanel1(JPanel jPanel1) {
        this.jPanel1 = jPanel1;
    }

    public JScrollPane getjScrollPane1() {
        return jScrollPane1;
    }

    public void setjScrollPane1(JScrollPane jScrollPane1) {
        this.jScrollPane1 = jScrollPane1;
    }

    public JPanel getPnlCliente() {
        return pnlCliente;
    }

    public void setPnlCliente(JPanel pnlCliente) {
        this.pnlCliente = pnlCliente;
    }

    public JTable getTblGestionarVenta() {
        return tblGestionarVenta;
    }

    public void setTblGestionarVenta(JTable tblGestionarVenta) {
        this.tblGestionarVenta = tblGestionarVenta;
    }



    public void setTitle(JLabel title) {
        this.title = title;
    }

    public JPanel getGetjPanelGrafico() {
        return getjPanelGrafico;
    }

    public void setGetjPanelGrafico(JPanel getjPanelGrafico) {
        this.getjPanelGrafico = getjPanelGrafico;
    }
    
    
    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCliente = new javax.swing.JPanel();
        title = new javax.swing.JLabel();
        jCalendar1 = new com.toedter.calendar.JCalendar();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGestionarVenta = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        getjPanelGrafico = new javax.swing.JPanel();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setMaximumSize(new java.awt.Dimension(1060, 645));
        setMinimumSize(new java.awt.Dimension(1060, 645));
        setPreferredSize(new java.awt.Dimension(1060, 645));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlCliente.setBackground(new java.awt.Color(0, 0, 0));
        pnlCliente.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        title.setBackground(new java.awt.Color(255, 255, 255));
        title.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        title.setForeground(new java.awt.Color(204, 204, 204));
        title.setText("Conozca su consolidado semanal");
        pnlCliente.add(title, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 40, 560, -1));
        pnlCliente.add(jCalendar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, 220, 290));

        jPanel1.setBackground(new java.awt.Color(51, 153, 255));

        jButton1.setBackground(new java.awt.Color(51, 204, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("CONSULTAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        tblGestionarVenta.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        tblGestionarVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Referencia", "Fecha", "Cliente", "Menú ", "Cantidad", "Ingresos"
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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(297, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 472, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(80, 80, 80)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(56, 56, 56))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(110, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pnlCliente.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 1050, 210));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 204));
        jLabel1.setText("ESCOGER FECHA");
        pnlCliente.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 250, -1, -1));

        javax.swing.GroupLayout getjPanelGraficoLayout = new javax.swing.GroupLayout(getjPanelGrafico);
        getjPanelGrafico.setLayout(getjPanelGraficoLayout);
        getjPanelGraficoLayout.setHorizontalGroup(
            getjPanelGraficoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 670, Short.MAX_VALUE)
        );
        getjPanelGraficoLayout.setVerticalGroup(
            getjPanelGraficoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 330, Short.MAX_VALUE)
        );

        pnlCliente.add(getjPanelGrafico, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 90, 670, 330));

        getContentPane().add(pnlCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 1050, 630));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblGestionarVentaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGestionarVentaMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tblGestionarVentaMousePressed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel getjPanelGrafico;
    private javax.swing.JButton jButton1;
    private com.toedter.calendar.JCalendar jCalendar1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlCliente;
    private javax.swing.JTable tblGestionarVenta;
    private javax.swing.JLabel title;
    // End of variables declaration//GEN-END:variables


}
