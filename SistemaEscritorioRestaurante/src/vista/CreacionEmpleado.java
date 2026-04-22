package vista;

import dao.DAOEmpleadoImpl;
import interfaces.DAOEmpleado;
import modelo.Empleado;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.JOptionPane;

public class CreacionEmpleado extends javax.swing.JFrame {

    private ListaEmpleados formularioMenu; // Referencia al JFrame principal

    //constructor//
    public CreacionEmpleado(ListaEmpleados formularioMenu) {
        this.setTitle("Nuevo Plato");
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource(""));
        this.setIconImage(icono);
        this.setSize(750, 500);
        setLocationRelativeTo(null);
        this.formularioMenu = formularioMenu;
        initComponents();
    }

    public CreacionEmpleado() {
        initComponents();
        this.setSize(750, 500);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Horario = new javax.swing.JComboBox<>();
        GuardarPlato = new javax.swing.JButton();
        campoNombre = new javax.swing.JTextField();
        Cancelar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        campoTelefono = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        Contraseña = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        Puesto = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(new java.awt.Dimension(600, 600));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel1.setText("Puesto:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 260, 90, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("Contraseña:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 310, 190, 30));

        Horario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Horario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "9:00 - 17:00", "10:00 - 18:00", "12:00 - 20:00" }));
        Horario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HorarioActionPerformed(evt);
            }
        });
        getContentPane().add(Horario, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 210, 210, 30));

        GuardarPlato.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        GuardarPlato.setText("Guardar");
        GuardarPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GuardarPlatoActionPerformed(evt);
            }
        });
        getContentPane().add(GuardarPlato, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 360, 110, -1));

        campoNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoNombreActionPerformed(evt);
            }
        });
        getContentPane().add(campoNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 130, 210, 30));

        Cancelar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Cancelar.setText("Cancelar");
        Cancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelarActionPerformed(evt);
            }
        });
        getContentPane().add(Cancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 360, 110, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("Nombre Completo:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 130, 190, 30));

        campoTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoTelefonoActionPerformed(evt);
            }
        });
        getContentPane().add(campoTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 170, 210, 30));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel6.setText("Telefono:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 170, 190, 30));

        Contraseña.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ContraseñaActionPerformed(evt);
            }
        });
        getContentPane().add(Contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 310, 210, 30));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("Horario:");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 210, 90, 30));

        Puesto.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Puesto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mesero", "Cocinero", "Todo" }));
        Puesto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PuestoActionPerformed(evt);
            }
        });
        getContentPane().add(Puesto, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 260, 210, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel4.setText("Rellena los Datos:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 60, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel8.setText("El Usuario se asignara automaticamente al Empleado");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 430, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondo.png"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void GuardarPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarPlatoActionPerformed
        try {
            String nombreCompleto = campoNombre.getText().trim();
            String telefono = campoTelefono.getText().trim();
            String contraseña = Contraseña.getText().trim();
            String horario = (String) Horario.getSelectedItem();
            String nivelAcceso = (String) Puesto.getSelectedItem();

            // Validar campos no vacíos
            if (nombreCompleto.isEmpty() || telefono.isEmpty() || contraseña.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, rellene todos los campos obligatorios.");
                return;
            }

            // Crear un nuevo objeto Empleado
            Empleado nuevoEmpleado = new Empleado(nombreCompleto, contraseña, telefono, horario, nivelAcceso);

            // Guardar en la base de datos
            DAOEmpleado dao = new DAOEmpleadoImpl();
            dao.registrar(nuevoEmpleado);

            // Mostrar mensaje de éxito
            JOptionPane.showMessageDialog(this, "Empleado registrado exitosamente. Usuario generado: " + nuevoEmpleado.getUsuario());

            // Actualizar la tabla en la vista de empleados
            formularioMenu.actualizarTabla();
            // Cerrar el formulario actual
            MenúPrincipal menu = new MenúPrincipal();
            menu.setVisible(true);
            menu.setLocationRelativeTo(null);
            // Cerrar el formulario actual
            this.dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al registrar empleado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_GuardarPlatoActionPerformed

    private void CancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarActionPerformed
        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Deseas cancelar? ", "Mensaje", JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            // Cerrar el formulario actual (FormularioPlato)
            formularioMenu.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_CancelarActionPerformed

    private void campoNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoNombreActionPerformed

    private void campoTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoTelefonoActionPerformed

    private void ContraseñaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ContraseñaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ContraseñaActionPerformed

    private void HorarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HorarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_HorarioActionPerformed

    private void PuestoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PuestoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PuestoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Cancelar;
    private javax.swing.JTextField Contraseña;
    private javax.swing.JButton GuardarPlato;
    private javax.swing.JComboBox<String> Horario;
    private javax.swing.JComboBox<String> Puesto;
    private javax.swing.JTextField campoNombre;
    private javax.swing.JTextField campoTelefono;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    // End of variables declaration//GEN-END:variables
}
