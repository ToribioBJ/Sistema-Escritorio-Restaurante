package vista;

import dao.DAOPlatoImpl;
import interfaces.DAOPlato;
import modelo.Plato;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.JOptionPane;

public class CreacionPlato extends javax.swing.JFrame {

    private ListaPlatos formularioMenu;

    //constructor//
    public CreacionPlato(ListaPlatos formularioMenu) {
        this.setTitle("Nuevo Plato");
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource(""));
        this.setIconImage(icono);
        setLocationRelativeTo(null);
        this.formularioMenu = formularioMenu;
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        comboBoxCategoria = new javax.swing.JComboBox<>();
        campoPrecio = new javax.swing.JTextField();
        campoID = new javax.swing.JTextField();
        GuardarPlato = new javax.swing.JButton();
        campoNombre = new javax.swing.JTextField();
        Cancelar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(new java.awt.Dimension(600, 600));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel1.setText("Categoría:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 120, 90, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("Nombre:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 160, 100, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("Precio:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 200, 80, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("ID:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 240, 80, -1));

        comboBoxCategoria.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        comboBoxCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Platos", "Extras", "Bebidas" }));
        getContentPane().add(comboBoxCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 120, 150, -1));
        getContentPane().add(campoPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 200, 150, 20));

        campoID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoIDActionPerformed(evt);
            }
        });
        getContentPane().add(campoID, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 240, 150, 20));

        GuardarPlato.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        GuardarPlato.setText("Guardar");
        GuardarPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GuardarPlatoActionPerformed(evt);
            }
        });
        getContentPane().add(GuardarPlato, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 290, -1, -1));

        campoNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoNombreActionPerformed(evt);
            }
        });
        getContentPane().add(campoNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 160, 150, 20));

        Cancelar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Cancelar.setText("Cancelar");
        Cancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelarActionPerformed(evt);
            }
        });
        getContentPane().add(Cancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 290, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Fon.jpg"))); // NOI18N
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void GuardarPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarPlatoActionPerformed
        try {
            String id = campoID.getText().trim();
            String nombre = campoNombre.getText().trim();
            String categoria = (String) comboBoxCategoria.getSelectedItem();
            double precio = Double.parseDouble(campoPrecio.getText().trim());

            // Validar campos no vacíos 
            if (nombre.isEmpty() || categoria.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, rellene todos los campos obligatorios.");
                return;
            }

            // Crear un nuevo objeto Plato
            Plato nuevoPlato = new Plato(nombre, precio, categoria);

            // Guardar en la base de datos
            DAOPlato dao = new DAOPlatoImpl();
            dao.registrar(nuevoPlato);

            // Mostrar mensaje de éxito
            JOptionPane.showMessageDialog(this, "Plato registrado exitosamente.");

            // Actualizar la tabla en la vista de empleados
            formularioMenu.actualizarTabla();
            // Cerrar el formulario actual
            MenúPrincipal menu = new MenúPrincipal();           
            menu.setVisible(true);
            menu.setLocationRelativeTo(null);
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

    private void campoIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoIDActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Cancelar;
    private javax.swing.JButton GuardarPlato;
    private javax.swing.JTextField campoID;
    private javax.swing.JTextField campoNombre;
    private javax.swing.JTextField campoPrecio;
    private javax.swing.JComboBox<String> comboBoxCategoria;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    // End of variables declaration//GEN-END:variables
}
