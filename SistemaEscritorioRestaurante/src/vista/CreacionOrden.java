package vista;

import dao.DAOClienteImpl;
import dao.DAOPedidoImpl;
import dao.DAOPlatoImpl;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;
import modelo.Pedido;
import modelo.Plato;


public class CreacionOrden extends javax.swing.JFrame {

    DAOPlatoImpl daoplato = new DAOPlatoImpl();
    DefaultTableModel modelo = new DefaultTableModel();
    ArrayList<Pedido> ListaVenta = new ArrayList<Pedido>();
    private List<Plato> listaPlatos = new ArrayList<>();

    private int idEmpleado;
    private int idCliente;
    private int idPlato;
    private double precio = 0.0;
    private int cantidad = 0;
    private String usuario, nivelAcc;
    private String NombreCliente, Dni;
    public AgreCliente C1;
    private Cliente cliente;
    private Cliente clienteRegistrado;

    public CreacionOrden(Cliente cliente, int idCliente, int idEmpleado, int idPlato) {
        this.idPlato = idPlato;
        this.cliente = cliente;
        this.idEmpleado = idEmpleado; // Asignar idEmpleado correctamente
        this.idCliente = cliente.getId();
        this.clienteRegistrado = cliente; // Asignar cliente registrado;
// Obtener el idCliente desde el objeto cliente
        initComponents();
        this.setTitle("Creación de Orden");
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource(""));
        this.setIconImage(icono);
        this.setSize(750, 500);
        this.setLocationRelativeTo(null);
        modelo.addColumn("Producto");
        modelo.addColumn("Precio/u");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Importe");
        this.usuario = usuario;   // Asignar Usuario
        this.nivelAcc = nivelAcc; // Asignar NivelAcc
        this.cliente = cliente;
        cargarNombresPlatos();
        mostrarDatosCliente();
        actualizarTabla();
        calcularprecio();
    }

    public Cliente getClienteRegistrado() {
        return clienteRegistrado;
    }

    public void setClienteRegistrado(Cliente clienteRegistrado) {
        this.clienteRegistrado = clienteRegistrado;
    }

    private void mostrarDatosCliente() {
        Cod.setText(cliente.getDni());  // Muestra el DNI en Cod
        DNI.setText(cliente.getDni());  // Muestra el DNI en RUC
        NombreCliente1.setText(cliente.getNombreCompleto());
    }

    private void cargarNombresPlatos() {
        try {
            DAOPlatoImpl daoPlato = new DAOPlatoImpl();  // Crear instancia del DAO
            listaPlatos = daoPlato.listar();  // Obtener todos los platos desde la base de datos

            DefaultComboBoxModel<String> modeloCombo = new DefaultComboBoxModel<>();
            for (Plato plato : listaPlatos) {
                modeloCombo.addElement(plato.getNombre());  // Agregar el nombre del plato al modelo del ComboBox
            }
            SP1.setModel(modeloCombo);  // Establecer el modelo en el ComboBox SP1
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al cargar los platos: " + e.getMessage());
        }
    }

    public DefaultTableModel getModeloTabla() {
        DefaultTableModel modelo2 = (DefaultTableModel) tblproductos.getModel();
        return modelo2;
    }

    public void setC1(AgreCliente C1) {
        this.C1 = C1;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setNivelAcc(String nivelAcc) {
        this.nivelAcc = nivelAcc;
    }

    public int getIdPlato() {
        return idPlato;
    }

    public void setIdPlato(int idPlato) {
        this.idPlato = idPlato;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public static boolean ValidarLetras(String Nombre) {
        Pattern patron = Pattern.compile("^[a-zA-z\\s]+$");
        Matcher matcher = patron.matcher(Nombre);
        return matcher.matches();
    }

    public static boolean ValidarPago(String pago) {
        return pago.matches("[0-9]*");
    }

    public void Limpiar() {
        lblsubtotal.setText("S/.0.0PEN");
        lbliva.setText("S/.0.0PEN");
        lbltotal.setText("S/.0.0PEN");
        Pago.setText("");
        Vuelto.setText("");
    }

    //Modificar
    public void calcularprecio() {
        String nombre = (String) SP1.getSelectedItem();  // Obtener el nombre del plato seleccionado
        try {
            DAOPlatoImpl daoPlato = new DAOPlatoImpl();  // Instanciar el DAO
            precio = daoPlato.getPrecioPlatoPorNombre(nombre);  // Obtener el precio desde la BD
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al obtener el precio del plato: " + e.getMessage());
            precio = 0.0;  // Establecer el precio a 0 si hay un error
        }

        cantidad = Integer.parseInt(Cantidad.getValue().toString());  // Obtener la cantidad seleccionada
        lblprecio.setText(aMoneda(precio));  // Mostrar el precio en el JLabel correspondiente
        lblimporte.setText(aMoneda(precio * cantidad));  // Calcular y mostrar el importe total
    }

    public String aMoneda(double precio) {
        return "S/." + Math.round(precio * 100.0) / 100.0 + "PEN";
    }

    public double deMoneda(String precioFormato) {
        String precioSinFormato = precioFormato.replace("S/.", "").replace("PEN", "").trim();
        return Double.parseDouble(precioSinFormato);
    }

    public void actualizarTabla() {
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        double Total = 0;
        for (Pedido v : ListaVenta) {
            Object x[] = new Object[4];
            x[0] = v.getNombreProducto();
            x[1] = aMoneda(v.getPrecio());
            x[2] = v.getCant();
            x[3] = aMoneda(v.getImporte());
            Total += v.getImporte();
            modelo.addRow(x);
        }
        double iva = Total * 0.18;
        double subTotal = Total - iva;

        // Redondear y establecer los valores en los JLabels
        lblsubtotal.setText(aMoneda(subTotal));
        lbliva.setText(aMoneda(iva));
        lbltotal.setText(String.valueOf(Total));
        tblproductos.setModel(modelo);
    }

    private void recalcular() {
        double Total = 0;

        for (Pedido v : ListaVenta) {
            Total += v.getImporte();
        }
        double iva = Total * 0.18;
        double subTotal = Total - iva;

        // Redondear y establecer los valores en los JLabels
        lblsubtotal.setText(aMoneda(subTotal));
        lbliva.setText(aMoneda(iva));
        lbltotal.setText(aMoneda(Total));
    }

    public void borrar() {
        precio = 0.0;
        cantidad = 1;
        SP1.setSelectedIndex(0);
        Cantidad.setValue(1);
        calcularprecio();
    }

    private void CalcularVuelto() {
        double d, p, v;

        p = Double.parseDouble(lbltotal.getText());
        d = Double.parseDouble(Pago.getText());
        v = d - p;

        if (v < 0) {
            JOptionPane.showMessageDialog(null, "Sr. o Sra. " + NombreCliente1.getText() + " "
                    + " Falta abonar: " + (aMoneda(-1 * v)));
            Pago.setText("");
            Vuelto.setText("");
        } else {
            Vuelto.setText(aMoneda(v));
        }
    }

    public boolean buscarVenta(Pedido nueva) {
        for (Pedido v : ListaVenta) {
            if (v.getId() == nueva.getId()) {
                int nuevCantidad = v.getCant() + nueva.getCant();
                v.setCant(nuevCantidad);
                v.setImporte(v.getPrecio() * nuevCantidad);
                return true;
            }
        }
        return false;
    }

    private void registrarListaEnBD() {
        try {
            DAOPedidoImpl daoPedido = new DAOPedidoImpl();

            for (Pedido venta : ListaVenta) {
                Pedido pedidoSimplificado = new Pedido();
                pedidoSimplificado.setIdCliente(venta.getIdCliente());
                pedidoSimplificado.setIdPlato(venta.getId());
                pedidoSimplificado.setIdEmpleado(venta.getIdEmpleado());
                pedidoSimplificado.setCant(venta.getCant());
                pedidoSimplificado.setPrecio(venta.getPrecio());

                daoPedido.registrar(pedidoSimplificado);
            }

            JOptionPane.showMessageDialog(this, "Pedidos registrados en la base de datos correctamente.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al registrar pedidos: " + e.getMessage());
            e.printStackTrace();
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JugosC = new javax.swing.JPanel();
        TIPjug = new javax.swing.JLabel();
        SP1 = new javax.swing.JComboBox<>();
        Agregar = new javax.swing.JButton();
        Cantidad = new javax.swing.JSpinner();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblimporte = new javax.swing.JLabel();
        lblprecio = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        DNI = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        Cod = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        NombreCliente1 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblproductos = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblsubtotal = new javax.swing.JLabel();
        lbliva = new javax.swing.JLabel();
        lbltotal = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        Pago = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        Vuelto = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        Fondo = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(750, 500));
        setResizable(false);

        JugosC.setBackground(new java.awt.Color(255, 255, 204));
        JugosC.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TIPjug.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        TIPjug.setText("Productos:");
        JugosC.add(TIPjug, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 130, 30));

        SP1.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 18)); // NOI18N
        SP1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Platos" }));
        SP1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SP1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SP1ActionPerformed(evt);
            }
        });
        JugosC.add(SP1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 270, 30));

        Agregar.setFont(new java.awt.Font("Segoe UI Black", 0, 20)); // NOI18N
        Agregar.setText("+");
        Agregar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AgregarActionPerformed(evt);
            }
        });
        JugosC.add(Agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 160, 50, 30));

        Cantidad.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Cantidad.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        Cantidad.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Cantidad.setRequestFocusEnabled(false);
        Cantidad.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                CantidadStateChanged(evt);
            }
        });
        JugosC.add(Cantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 160, 110, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("Precio:");
        JugosC.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 100, 70, 30));

        jLabel1.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel1.setText("Importe:");
        JugosC.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 130, 90, 30));

        lblimporte.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        lblimporte.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblimporte.setText("S/. 0.0PEN");
        JugosC.add(lblimporte, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 130, 130, 30));

        lblprecio.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        lblprecio.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblprecio.setText("S/. 0.0PEN");
        JugosC.add(lblprecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 100, 130, 30));

        jLabel6.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel6.setText("DNI:");
        JugosC.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 60, 30));

        DNI.setEditable(false);
        DNI.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        DNI.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        DNI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DNIActionPerformed(evt);
            }
        });
        JugosC.add(DNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 90, 350, 30));

        jLabel7.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel7.setText("Código:");
        JugosC.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 50, 100, 30));

        Cod.setEditable(false);
        Cod.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        Cod.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Cod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CodActionPerformed(evt);
            }
        });
        JugosC.add(Cod, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 50, 140, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel10.setText("Cliente:");
        JugosC.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 90, 30));

        NombreCliente1.setEditable(false);
        NombreCliente1.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        NombreCliente1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NombreCliente1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NombreCliente1ActionPerformed(evt);
            }
        });
        JugosC.add(NombreCliente1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, 350, 30));

        tblproductos.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblproductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblproductos);

        JugosC.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 450, 250));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("TOTAL:");
        JugosC.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 240, 90, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("IGV:");
        JugosC.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 200, 60, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("Sub. total:");
        JugosC.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 160, 110, -1));

        lblsubtotal.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblsubtotal.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblsubtotal.setText("S/. 0.0PEN");
        JugosC.add(lblsubtotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 160, 130, -1));

        lbliva.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lbliva.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbliva.setText("S/. 0.0PEN");
        JugosC.add(lbliva, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 200, 130, -1));

        lbltotal.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lbltotal.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbltotal.setText("S/. 0.0PEN");
        JugosC.add(lbltotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 240, 130, -1));

        jButton1.setFont(new java.awt.Font("Segoe UI Emoji", 1, 34)); // NOI18N
        jButton1.setText("Crear Factura");
        jButton1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        JugosC.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 400, 250, 50));

        Pago.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Pago.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Pago.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PagoMouseExited(evt);
            }
        });
        Pago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PagoActionPerformed(evt);
            }
        });
        JugosC.add(Pago, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 280, 130, 30));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("Abono:");
        JugosC.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 280, 90, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("Vuelto:");
        JugosC.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 310, 80, -1));

        Vuelto.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Vuelto.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        Vuelto.setText("S/. 0.0PEN");
        JugosC.add(Vuelto, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 310, 130, -1));

        jButton2.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N
        jButton2.setText("Eliminar Fila");
        jButton2.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        JugosC.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 350, 110, 40));

        jButton3.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N
        jButton3.setText("Eliminar Pedido");
        jButton3.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        JugosC.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 350, 130, 40));

        jButton4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jButton4.setText("Editar Cliente");
        jButton4.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        JugosC.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 180, 30));

        Fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondo - copia.png"))); // NOI18N
        JugosC.add(Fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        JugosC.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 450, 460));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(JugosC, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(JugosC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SP1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SP1ActionPerformed
        calcularprecio();
    }//GEN-LAST:event_SP1ActionPerformed

    private void AgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AgregarActionPerformed
        String nombrePlatoSeleccionado = SP1.getSelectedItem().toString();
        Plato platoSeleccionado = null;

        for (Plato plato : listaPlatos) {
            if (plato.getNombre().equals(nombrePlatoSeleccionado)) {
                platoSeleccionado = plato;
                break;
            }
        }

        Pedido venta = new Pedido();
        venta.setIdEmpleado(idEmpleado);
        venta.setIdCliente(idCliente);
        venta.setId(platoSeleccionado.getId());
        venta.setNombreProducto(SP1.getSelectedItem().toString());
        venta.setPrecio(precio);
        venta.setCant(cantidad);
        venta.setImporte(platoSeleccionado.getPrecio() * cantidad);

        if (!buscarVenta(venta)) {
            ListaVenta.add(venta);
        }
        actualizarTabla();
        borrar();
    }//GEN-LAST:event_AgregarActionPerformed

    private void CantidadStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_CantidadStateChanged
        calcularprecio();
    }//GEN-LAST:event_CantidadStateChanged

    private void DNIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DNIActionPerformed

    }//GEN-LAST:event_DNIActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (Pago.getText().length() == 0 || Vuelto.getText().length() == 0) {
            JOptionPane.showMessageDialog(null, "Complete todos lo datos");
            if (Pago.getText().length() == 0) {
                Vuelto.setText("");
            }
            if (Vuelto.getText().length() == 0) {
                Pago.setText("");
            }
        } else {
            // Imprimir los valores de las variables antes de registrar en la base de datos
            for (Pedido venta : ListaVenta) {
                System.out.println("idEmpleado: " + venta.getIdEmpleado());
                System.out.println("idCliente: " + venta.getIdCliente());
                System.out.println("idPlato: " + venta.getId());
                System.out.println("Cantidad: " + venta.getCant());
                System.out.println("Precio: " + venta.getPrecio());
            }
            registrarListaEnBD();
            CalcularVuelto();
            ImpFactura PB = new ImpFactura();
            PB.setUsuario(usuario);
            PB.setNivelAcc(nivelAcc);
            PB.setvuelto(String.valueOf(Vuelto.getText()));
            PB.setCodigoPedido(Cod.getText());
            PB.setNombreCliente(NombreCliente1.getText());
            PB.setCobran(String.valueOf(lbltotal.getText()));
            PB.setSTOTAL(lblsubtotal.getText());
            PB.setIva(lbliva.getText());
            PB.setDNI(DNI.getText());
            PB.setAbono(Pago.getText());
            PB.setB1(this);
            PB.setVisible(true);
            DefaultTableModel modeloTabla1 = getModeloTabla();
            PB.transferirDatos(modeloTabla1);
            this.setVisible(false);

        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void PagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PagoActionPerformed
        if (!ValidarPago(Pago.getText())) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor valido");
        } else {
            CalcularVuelto();
        }

    }//GEN-LAST:event_PagoActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int fila = tblproductos.getSelectedRow();
        if (fila >= 0) {
            int result = JOptionPane.showConfirmDialog(null, "¿Estas seguro (a) de eliminar el producto?",
                    "Confirmación", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                int row = tblproductos.getSelectedRow();
                modelo.removeRow(row);
                ListaVenta.remove(fila);
                recalcular();
            }
        } else {
            JOptionPane.showMessageDialog(null, "Es necesario seleccionar una Fila");
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        modelo.getDataVector().removeAllElements();
        modelo.fireTableDataChanged();
        ListaVenta.clear();
        lblsubtotal.setText("S/0.0PEN");
        lbliva.setText("S/0.0PEN");
        lbltotal.setText("S/0.0PEN");
        Pago.setText("");
        Vuelto.setText("");
    }//GEN-LAST:event_jButton3ActionPerformed

    private void NombreCliente1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombreCliente1ActionPerformed

    }//GEN-LAST:event_NombreCliente1ActionPerformed

    private void CodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CodActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CodActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        if (clienteRegistrado != null) {
            try {
                DAOClienteImpl daoCliente = new DAOClienteImpl();
                daoCliente.eliminar(clienteRegistrado);
                JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente.");
                clienteRegistrado = null; // Limpiar la referencia al cliente eliminado
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar el cliente: " + e.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "No hay cliente para eliminar.");
        }

        // Regresar a la ventana anterior
        AgreCliente C1 = new AgreCliente(usuario, nivelAcc);
        C1.setVisible(true);
        C1.setUsuario(usuario);
        C1.setNivelAcc(nivelAcc);
        this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void PagoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PagoMouseExited

    }//GEN-LAST:event_PagoMouseExited

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Agregar;
    private javax.swing.JSpinner Cantidad;
    private javax.swing.JTextField Cod;
    private javax.swing.JTextField DNI;
    private javax.swing.JLabel Fondo;
    private javax.swing.JPanel JugosC;
    private javax.swing.JTextField NombreCliente1;
    private javax.swing.JTextField Pago;
    private javax.swing.JComboBox<String> SP1;
    private javax.swing.JLabel TIPjug;
    private javax.swing.JLabel Vuelto;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblimporte;
    private javax.swing.JLabel lbliva;
    private javax.swing.JLabel lblprecio;
    private javax.swing.JLabel lblsubtotal;
    private javax.swing.JLabel lbltotal;
    private javax.swing.JTable tblproductos;
    // End of variables declaration//GEN-END:variables

}
