package vista;

import dao.DAOClienteImpl;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Image;
import java.awt.Toolkit;
import modelo.Cliente;

public class ListaClientes extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;
    private String Usuario, NivelAcc;

    public ListaClientes(String usuario, String nivcc) {
        this.setTitle("Lista de Clientes");
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource(""));
        this.setIconImage(icono);
        setLocationRelativeTo(null);
        this.Usuario = usuario;
        this.NivelAcc = nivcc;
        initComponents();
        inicializarModeloTabla();
        cargarClientes();
    }

    private void cargarClientes() {
        try {
            DAOClienteImpl dao = new DAOClienteImpl();
            List<Cliente> listaClientes = dao.listar();
            modeloTabla.setRowCount(0); // Limpiar la tabla antes de agregar nuevos datos
            for (Cliente cliente : listaClientes) {
                modeloTabla.addRow(new Object[]{
                    cliente.getId(),
                    cliente.getNombreCompleto(),
                    cliente.getDni()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar los clientes: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void inicializarModeloTabla() {
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("DNI");
        tablaMenu.setModel(modeloTabla); // Asignar el modelo a la tabla
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaMenu = new javax.swing.JTable();
        EliminarCliente = new javax.swing.JButton();
        regresar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Lista de Clientes:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 720, -1));

        tablaMenu.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tablaMenu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tablaMenu.setFocusable(false);
        jScrollPane1.setViewportView(tablaMenu);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 120, 730, 280));

        EliminarCliente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        EliminarCliente.setText("Eliminar Cliente");
        EliminarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EliminarClienteActionPerformed(evt);
            }
        });
        getContentPane().add(EliminarCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 280, 46));

        regresar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        regresar.setText("Regresar a agregar clientes");
        regresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                regresarActionPerformed(evt);
            }
        });
        getContentPane().add(regresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 220, 33));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fon6.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void EliminarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarClienteActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) tablaMenu.getModel();
        int filaSeleccionada = tablaMenu.getSelectedRow();
        if (filaSeleccionada != -1) {
            String dni = (String) tablaMenu.getValueAt(filaSeleccionada, 0);
            try {
                DAOClienteImpl dao = new DAOClienteImpl();
                Cliente Cl = dao.obtenerClientePorDni(dni);
                if (Cl != null) {
                    dao.eliminar(Cl);
                    modelo.removeRow(filaSeleccionada);
                    JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente.");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar el Cliente: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un Cliente para eliminar.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_EliminarClienteActionPerformed

    private void regresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regresarActionPerformed
        AgreCliente C1 = new AgreCliente(Usuario, NivelAcc);
        C1.setUsuario(Usuario);
        C1.setNivelAcc(NivelAcc);
        C1.setVisible(true);
        C1.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_regresarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton EliminarCliente;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton regresar;
    private javax.swing.JTable tablaMenu;
    // End of variables declaration//GEN-END:variables
}
