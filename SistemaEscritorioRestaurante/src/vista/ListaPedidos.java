package vista;

import dao.DAOClienteImpl;
import dao.DAOPedidoImpl;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Image;
import java.awt.Toolkit;
import modelo.Cliente;
import modelo.Pedido;
import modelo.Sesion;

public class ListaPedidos extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;
    private String usuario, nivelAcc;
    private int idEmpleado;

    public ListaPedidos(String usuario, String nivcc) {
        this.setTitle("Lista de Clientes");
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource(""));
        this.setIconImage(icono);
        setLocationRelativeTo(null);
        this.usuario = usuario;
        this.nivelAcc = nivelAcc;
        initComponents();
        inicializarModeloTabla();
        cargarPedidos();
    }

    private void cargarPedidos() {
        try {
            DAOPedidoImpl dao = new DAOPedidoImpl();
            List<Pedido> listar = dao.listar();
            modeloTabla.setRowCount(0); // Limpiar la tabla antes de agregar nuevos datos
            for (Pedido pedido : listar) {
                modeloTabla.addRow(new Object[]{
                    pedido.getId(),
                    pedido.getIdCliente(),
                    pedido.getIdPlato(),
                    pedido.getIdEmpleado(),
                    pedido.getCant(),
                    pedido.getPrecio(),
                    pedido.getImporte(),
                    pedido.getFecha_pedido(),});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar los pedidos: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void inicializarModeloTabla() {
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("id_cliente");
        modeloTabla.addColumn("id_plato");
        modeloTabla.addColumn("id_empleado");
        modeloTabla.addColumn("cantidad");
        modeloTabla.addColumn("precio");
        modeloTabla.addColumn("importe");
        modeloTabla.addColumn("fecha_pedido");
        tablaMenu.setModel(modeloTabla); // Asignar el modelo a la tabla
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaMenu = new javax.swing.JTable();
        EliminarPedido = new javax.swing.JButton();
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

        EliminarPedido.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        EliminarPedido.setText("Eliminar Pedido");
        EliminarPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EliminarPedidoActionPerformed(evt);
            }
        });
        getContentPane().add(EliminarPedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 280, 46));

        regresar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        regresar.setText("Regresar al menú principal");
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

    private void EliminarPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarPedidoActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) tablaMenu.getModel();
        int filaSeleccionada = tablaMenu.getSelectedRow();
        if (filaSeleccionada != -1) {
            int id = (int) tablaMenu.getValueAt(filaSeleccionada, 0);
            try {
                DAOPedidoImpl dao = new DAOPedidoImpl();
                Pedido PE = dao.obtenerPedidoPorId(id);
                if (PE != null) {
                    dao.eliminar(PE);
                    modelo.removeRow(filaSeleccionada);
                    JOptionPane.showMessageDialog(this, "Pedido eliminado correctamente.");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar el Pedido: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un Pedido para eliminar.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_EliminarPedidoActionPerformed

    private void regresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regresarActionPerformed
        int idEmpleado = Sesion.getInstancia().getIdEmpleado();
        MenúPrincipal menu = new MenúPrincipal();
        menu.setUsuario(usuario);
        menu.setNivelAcc(nivelAcc);
        menu.setVisible(true);
        menu.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_regresarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton EliminarPedido;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton regresar;
    private javax.swing.JTable tablaMenu;
    // End of variables declaration//GEN-END:variables
}
