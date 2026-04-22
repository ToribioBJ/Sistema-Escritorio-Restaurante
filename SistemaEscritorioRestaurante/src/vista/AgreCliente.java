package vista;

import dao.DAOClienteImpl;
import modelo.Cliente;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import modelo.Sesion;

public class AgreCliente extends javax.swing.JFrame {

    private int idPlato;
    private int idEmpleado;
    private int idCliente;
    private String usuario;
    private String nivelAcc;
    private Cliente clienteRegistrado;

    public AgreCliente(String usuario, String nivelAcc) {
        this.setTitle("Cliente");
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource(""));
        this.setIconImage(icono);
        this.setSize(750, 500);
        this.usuario = usuario;
        this.nivelAcc = nivelAcc;
        this.idCliente = idCliente;
        this.idEmpleado = idEmpleado;
        this.idPlato = idPlato;
        this.clienteRegistrado = null;
        this.setLocationRelativeTo(null);
        initComponents();
    }

    public void setNivelAcc(String NivelAcc) {
        this.nivelAcc = NivelAcc;
    }

    public void setUsuario(String Usuario) {
        this.usuario = Usuario;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public int getIdEmpleado() {
        return idEmpleado;  // Método para obtener el idEmpleado
    }

    public int getIdPlato() {
        return idPlato;
    }

    public void setIdPlato(int idPlato) {
        this.idPlato = idPlato;
    }

    public Cliente getClienteRegistrado() {
        return clienteRegistrado;
    }

    public void setClienteRegistrado(Cliente clienteRegistrado) {
        this.clienteRegistrado = clienteRegistrado;
    }

    // Método para validar el DNI (8 dígitos numéricos)
    public static boolean ValidarDni(String dni) {
        return dni.matches("\\d{8}");  // Verifica que el DNI tenga exactamente 8 dígitos
    }

    // Validar Nombre: solo letras, mínimo 3 caracteres
    public static boolean validarNombre(String nombre) {
        return Pattern.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]{3,}$", nombre);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        NombreCliente1 = new javax.swing.JTextField();
        DNI = new javax.swing.JTextField();
        Norden = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(750, 500));
        setResizable(false);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Segoe UI Emoji", 1, 22)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(102, 102, 102));
        jLabel10.setText("Nombre:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, 100, 30));

        jLabel6.setFont(new java.awt.Font("Segoe UI Emoji", 1, 22)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("DNI:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 230, 60, 30));

        NombreCliente1.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        NombreCliente1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NombreCliente1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                NombreCliente1MouseExited(evt);
            }
        });
        NombreCliente1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NombreCliente1ActionPerformed(evt);
            }
        });
        jPanel1.add(NombreCliente1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 180, 310, 30));

        DNI.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        DNI.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        DNI.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DNIMouseClicked(evt);
            }
        });
        DNI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DNIActionPerformed(evt);
            }
        });
        jPanel1.add(DNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 270, 310, 30));

        Norden.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Norden.setText("Agregar Orden");
        Norden.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NordenActionPerformed(evt);
            }
        });
        jPanel1.add(Norden, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 320, 270, 50));

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setText("Regresar al Menu Principal");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 230, 40));

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setText("Lista de Clientes");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 170, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Cliente.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void NombreCliente1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombreCliente1ActionPerformed

    }//GEN-LAST:event_NombreCliente1ActionPerformed

    private void DNIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DNIActionPerformed
        Norden.doClick();
    }//GEN-LAST:event_DNIActionPerformed

    private void NordenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NordenActionPerformed
        String dni = DNI.getText().trim();
        String nombreCliente = NombreCliente1.getText().trim();

        // Validar entradas
        if (dni.isEmpty() || !ValidarDni(dni)) {
            JOptionPane.showMessageDialog(this, "DNI inválido. Debe tener exactamente 8 dígitos.");
            DNI.requestFocus();
            return;
        }
        if (nombreCliente.isEmpty() || !validarNombre(nombreCliente)) {
            JOptionPane.showMessageDialog(this, "Nombre inválido. Debe contener al menos 3 caracteres alfabéticos.");
            NombreCliente1.requestFocus();
            return;
        }

        DAOClienteImpl daoCliente = new DAOClienteImpl();
        try {
            // Buscar si el cliente ya existe por DNI
            Cliente clienteExistente = daoCliente.obtenerClientePorDni(dni);
            if (clienteExistente != null) {
                // Cliente encontrado, ya está registrado
                JOptionPane.showMessageDialog(this, "Este cliente ya está registrado.");
                // Usar el ID y nombre del cliente encontrado para registrar el pedido
                return;
            }

            // Si no está registrado, crear un nuevo cliente
            Cliente cliente = new Cliente(dni, nombreCliente);
            daoCliente.registrar(cliente);  // Registrar el nuevo cliente

            clienteRegistrado = cliente; // Guardar el cliente registrado

            // Registrar el pedido con el cliente recién creado
            JOptionPane.showMessageDialog(this, "Cliente registrado exitosamente.");
            int idCliente = cliente.getId();

            // Obtener el idEmpleado del Singleton
            int idEmpleado = Sesion.getInstancia().getIdEmpleado();

            // Crear y mostrar la ventana CreacionOrden, pasando usuario y nivelAcc
            CreacionOrden orden = new CreacionOrden(cliente, idCliente, idEmpleado, idPlato);
            orden.setUsuario(usuario);  // Asignar el usuario
            orden.setNivelAcc(nivelAcc); // Asignar el nivel de acceso
            orden.setVisible(true);
            this.dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al registrar el cliente: " + e.getMessage());
        }
    }//GEN-LAST:event_NordenActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       int idEmpleado = Sesion.getInstancia().getIdEmpleado();
        MenúPrincipal menu = new MenúPrincipal();
        menu.setUsuario(usuario);
        menu.setNivelAcc(nivelAcc);
        menu.setVisible(true);
        menu.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void DNIMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DNIMouseClicked

    }//GEN-LAST:event_DNIMouseClicked

    private void NombreCliente1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NombreCliente1MouseExited

    }//GEN-LAST:event_NombreCliente1MouseExited

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // Lista de clientes
        if (nivelAcc.equals("Mesero") || nivelAcc.equals("Todo")) {
            ListaClientes LC = new ListaClientes(usuario, nivelAcc);
            LC.setLocationRelativeTo(null);
            LC.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(null, "El nivel de Acceso no es el suficiente");

        }

    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField DNI;
    private javax.swing.JTextField NombreCliente1;
    private javax.swing.JButton Norden;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
