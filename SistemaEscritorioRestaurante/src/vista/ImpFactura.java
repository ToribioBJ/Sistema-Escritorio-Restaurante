package vista;

import java.awt.Color;
import java.awt.Image;
import java.awt.Toolkit;
import java.time.LocalDateTime;
import javax.swing.table.DefaultTableModel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.util.Vector;
import modelo.Sesion;

public class ImpFactura extends javax.swing.JFrame implements Printable {

    LocalDateTime hoy = LocalDateTime.now();

    int xMouse, yMouse;

    public CreacionOrden B1;

    public void setB1(CreacionOrden B1) {
        this.B1 = B1;
        Tiempo();
    }

    private String NombreCliente, CodigoPedido, STOTAL, Iva, vuelto, deben, Cobran, DNI, abono;

    private String usuario;
    private String nivelAcc;
    private int idEmpleado;

    public void setSTOTAL(String STOTAL) {
        this.STOTAL = STOTAL;
        STotal.setText(STOTAL);
    }

    public void setIva(String Iva) {
        this.Iva = Iva;
        IVA.setText(Iva);
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getNivelAcc() {
        return nivelAcc;
    }

    public void setNivelAcc(String nivelAcc) {
        this.nivelAcc = nivelAcc;
    }

    public String getAbono() {
        return abono;
    }

    public void setAbono(String abono) {
        this.abono = abono;
        ABONO.setText(aMoneda(abono));
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
        dni.setText("DNI: " + DNI);
    }

    public String getCobran() {
        return Cobran;
    }

    public void setCobran(String total) {
        this.Cobran = total;
        Total.setText(aMoneda(total));
    }

    public void setdeben(String deben) {
        this.deben = deben;
        Vuelto.setText(aMoneda(deben));
    }

    public void setvuelto(String vuelto) {
        this.vuelto = vuelto;
        Vuelto.setText(vuelto);
    }

    public void setNombreCliente(String NombreCliente) {
        this.NombreCliente = NombreCliente;
        Cliente.setText(NombreCliente);
    }

    public void setCodigoPedido(String CodigoPedido) {
        this.CodigoPedido = CodigoPedido;
        Codigo.setText(CodigoPedido);
    }

    public ImpFactura() {
        initComponents();
        this.setTitle("Factura");
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource(""));
        this.setIconImage(icono);
        this.setSize(610, 690);
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        BarraSuperior = new javax.swing.JPanel();
        Salir = new javax.swing.JPanel();
        BotSalir = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jTextField3 = new javax.swing.JTextField();
        dni = new javax.swing.JTextField();
        Año = new javax.swing.JTextField();
        Codigo = new javax.swing.JTextField();
        Dia = new javax.swing.JTextField();
        Mes = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Productos = new javax.swing.JTable();
        jTextField1 = new javax.swing.JTextField();
        Total = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        Cliente = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        Vuelto = new javax.swing.JTextField();
        TXTpA = new javax.swing.JTextField();
        ABONO = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        Vendedor = new javax.swing.JTextField();
        TXTpA1 = new javax.swing.JTextField();
        IVA = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        STotal = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);
        setUndecorated(true);
        setResizable(false);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BarraSuperior.setBackground(new java.awt.Color(204, 204, 204));
        BarraSuperior.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                BarraSuperiorMouseDragged(evt);
            }
        });
        BarraSuperior.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                BarraSuperiorMousePressed(evt);
            }
        });
        BarraSuperior.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Salir.setBackground(new java.awt.Color(255, 255, 255));
        Salir.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BotSalir.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BotSalir.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BotSalir.setText("X");
        BotSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        BotSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BotSalirMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BotSalirMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BotSalirMouseExited(evt);
            }
        });
        Salir.add(BotSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 40));

        BarraSuperior.add(Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 0, 40, 40));

        jButton1.setText("Regresar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        BarraSuperior.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, 20));

        jPanel1.add(BarraSuperior, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 610, -1));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTextField3.setEditable(false);
        jTextField3.setBackground(new java.awt.Color(255, 255, 255));
        jTextField3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField3.setText("FACTURA DE VENTA");
        jTextField3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });
        jPanel3.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 250, 40));

        dni.setEditable(false);
        dni.setBackground(new java.awt.Color(255, 255, 255));
        dni.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        dni.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        dni.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        dni.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dniActionPerformed(evt);
            }
        });
        jPanel3.add(dni, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 250, 40));

        Año.setEditable(false);
        Año.setBackground(new java.awt.Color(255, 255, 255));
        Año.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Año.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Año.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AñoActionPerformed(evt);
            }
        });
        jPanel3.add(Año, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 180, 70, 40));

        Codigo.setEditable(false);
        Codigo.setBackground(new java.awt.Color(255, 255, 255));
        Codigo.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Codigo.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Codigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CodigoActionPerformed(evt);
            }
        });
        jPanel3.add(Codigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 250, 40));

        Dia.setEditable(false);
        Dia.setBackground(new java.awt.Color(255, 255, 255));
        Dia.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Dia.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Dia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DiaActionPerformed(evt);
            }
        });
        jPanel3.add(Dia, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 70, 40));

        Mes.setEditable(false);
        Mes.setBackground(new java.awt.Color(255, 255, 255));
        Mes.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Mes.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Mes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MesActionPerformed(evt);
            }
        });
        jPanel3.add(Mes, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 180, 70, 40));

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Año:");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 160, 70, -1));

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Dia:");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 70, -1));

        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Mes:");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 160, 70, -1));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 270, 230));

        Productos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Producto", "Precio/u", "Cantidad", "Importe"
            }
        ));
        jScrollPane1.setViewportView(Productos);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, 570, 230));

        jTextField1.setEditable(false);
        jTextField1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField1.setText("TOTAL:");
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 550, 80, 30));

        Total.setEditable(false);
        Total.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Total.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TotalActionPerformed(evt);
            }
        });
        jPanel2.add(Total, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 550, 80, 30));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel8.setText("Vendedor:");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 240, 100, 30));

        Cliente.setEditable(false);
        Cliente.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Cliente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Cliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClienteActionPerformed(evt);
            }
        });
        jPanel2.add(Cliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, 270, 30));

        jTextField5.setEditable(false);
        jTextField5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField5.setText("Vuelto:");
        jTextField5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField5ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 550, 80, 30));

        Vuelto.setEditable(false);
        Vuelto.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel2.add(Vuelto, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 550, 90, 30));

        TXTpA.setEditable(false);
        TXTpA.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TXTpA.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TXTpA.setText("ABONÓ:");
        TXTpA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXTpAActionPerformed(evt);
            }
        });
        jPanel2.add(TXTpA, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 590, 80, 30));

        ABONO.setEditable(false);
        ABONO.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel2.add(ABONO, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 590, 80, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel10.setText("Cliente:");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 240, 100, 30));

        Vendedor.setEditable(false);
        Vendedor.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Vendedor.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Vendedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VendedorActionPerformed(evt);
            }
        });
        jPanel2.add(Vendedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 270, 270, 30));

        TXTpA1.setEditable(false);
        TXTpA1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TXTpA1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TXTpA1.setText("IGV:");
        TXTpA1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXTpA1ActionPerformed(evt);
            }
        });
        jPanel2.add(TXTpA1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 590, 80, 30));

        IVA.setEditable(false);
        IVA.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel2.add(IVA, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 590, 80, 30));

        jTextField2.setEditable(false);
        jTextField2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField2.setText("Sub. Total:");
        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 550, 80, 30));

        STotal.setEditable(false);
        STotal.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel2.add(STotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 550, 80, 30));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/logo.jpg"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 0, -1, 190));

        jLabel2.setText("Av. Los Planetas 666 Santa Clara, Ate");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 190, -1, -1));

        jLabel3.setText("Cel: (01) 3668154");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 210, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 590, 630));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void BotSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BotSalirMouseClicked
        System.exit(0);
    }//GEN-LAST:event_BotSalirMouseClicked

    private void BotSalirMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BotSalirMouseEntered
        Salir.setBackground(Color.red);
        BotSalir.setBackground(Color.white);
    }//GEN-LAST:event_BotSalirMouseEntered

    private void BotSalirMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BotSalirMouseExited
        Salir.setBackground(Color.white);
        BotSalir.setBackground(Color.black);
    }//GEN-LAST:event_BotSalirMouseExited

    private void BarraSuperiorMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BarraSuperiorMouseDragged
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        this.setLocation(x - xMouse, y - yMouse);
    }//GEN-LAST:event_BarraSuperiorMouseDragged

    private void BarraSuperiorMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BarraSuperiorMousePressed
        xMouse = evt.getX();
        yMouse = evt.getY();
    }//GEN-LAST:event_BarraSuperiorMousePressed

    private void dniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dniActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dniActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void CodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CodigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CodigoActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // Obtener el idEmpleado del Singleton
        int idEmpleado = Sesion.getInstancia().getIdEmpleado();
        MenúPrincipal menu = new MenúPrincipal();
        menu.setUsuario(usuario);
        menu.setNivelAcc(nivelAcc);
        menu.setVisible(true);
        menu.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void ClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClienteActionPerformed

    }//GEN-LAST:event_ClienteActionPerformed

    private void jTextField5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField5ActionPerformed

    private void TotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TotalActionPerformed

    private void DiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DiaActionPerformed

    }//GEN-LAST:event_DiaActionPerformed

    private void MesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MesActionPerformed

    }//GEN-LAST:event_MesActionPerformed

    private void AñoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AñoActionPerformed

    }//GEN-LAST:event_AñoActionPerformed

    private void TXTpAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXTpAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXTpAActionPerformed

    private void VendedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VendedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_VendedorActionPerformed

    private void TXTpA1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXTpA1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXTpA1ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    @Override
    public int print(Graphics g, PageFormat pf, int pageIndex) throws PrinterException {
        if (pageIndex > 0) {
            return NO_SUCH_PAGE;
        }
        // Ocultar//
        jButton1.setVisible(false);
        Graphics2D g2d = (Graphics2D) g;
        g2d.translate(pf.getImageableX(), pf.getImageableY());
        // iprimir 
        jPanel2.printAll(g);
        // mostrar //
        jButton1.setVisible(true);
        return PAGE_EXISTS;
    }

    private void Tiempo() {
        int dia = hoy.getDayOfMonth();
        Dia.setText(String.valueOf(dia));
        int mes = hoy.getMonthValue();
        Mes.setText(String.valueOf(mes));
        int año = hoy.getYear();
        Año.setText(String.valueOf(año));
    }

    public String aMoneda(String precio) {
        double c = Double.parseDouble(precio);
        return "S/." + Math.round(c * 100.0) / 100.0 + "PEN";
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ABONO;
    private javax.swing.JTextField Año;
    private javax.swing.JPanel BarraSuperior;
    private javax.swing.JLabel BotSalir;
    private javax.swing.JTextField Cliente;
    private javax.swing.JTextField Codigo;
    private javax.swing.JTextField Dia;
    private javax.swing.JTextField IVA;
    private javax.swing.JTextField Mes;
    private javax.swing.JTable Productos;
    private javax.swing.JTextField STotal;
    private javax.swing.JPanel Salir;
    private javax.swing.JTextField TXTpA;
    private javax.swing.JTextField TXTpA1;
    private javax.swing.JTextField Total;
    private javax.swing.JTextField Vendedor;
    private javax.swing.JTextField Vuelto;
    private javax.swing.JTextField dni;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField5;
    // End of variables declaration//GEN-END:variables

    DefaultTableModel modelo = new DefaultTableModel();

    public void transferirDatos(DefaultTableModel modeloTabla1) {
        DefaultTableModel modeloTabla2 = (DefaultTableModel) Productos.getModel();
        // Limpiar el modelo de jTable2 si es necesario
        modeloTabla2.setRowCount(0);

        // Copiar los datos del modeloTabla1 al modeloTabla2
        int rowCount = modeloTabla1.getRowCount();
        int columnCount = modeloTabla1.getColumnCount();

        for (int row = 0; row < rowCount; row++) {
            Vector<Object> rowData = new Vector<>();
            for (int col = 0; col < columnCount; col++) {
                rowData.add(modeloTabla1.getValueAt(row, col));
            }
            modeloTabla2.addRow(rowData);
        }
        // Refrescar jTable2 si es necesario
        modeloTabla2.fireTableDataChanged();
    }

}
