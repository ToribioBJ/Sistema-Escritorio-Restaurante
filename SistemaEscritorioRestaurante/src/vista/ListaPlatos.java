package vista;

import dao.DAOPlatoImpl;
import modelo.Plato;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Image;
import java.awt.Toolkit;
import modelo.Sesion;

public class ListaPlatos extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;
    private String usuario, nivelAcc;
    private int idEmpleado;

    public ListaPlatos(String usuario, String nivelAcc) {
        this.setTitle("Lista de Platos");
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource(""));
        this.setIconImage(icono);
        setLocationRelativeTo(null);
        this.usuario = usuario;
        this.nivelAcc = nivelAcc;
        this.idEmpleado = idEmpleado;
        initComponents();
        inicializarModeloTabla();
        actualizarTabla();
    }

    private void inicializarModeloTabla() {
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Precio");
        modeloTabla.addColumn("Categoría");
        tablaMenu.setModel(modeloTabla); // Asignar el modelo a la tabla
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        AgregarPlato = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaMenu = new javax.swing.JTable();
        EliminarPlato = new javax.swing.JButton();
        regresar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Lista de Platos:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 70, 530, -1));

        AgregarPlato.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        AgregarPlato.setText("Agregar Plato ");
        AgregarPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AgregarPlatoActionPerformed(evt);
            }
        });
        getContentPane().add(AgregarPlato, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 400, 133, 46));

        tablaMenu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        tablaMenu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nombre", "Precio", "ID", "Categoria"
            }
        ));
        tablaMenu.setFocusable(false);
        jScrollPane1.setViewportView(tablaMenu);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 130, 535, 250));

        EliminarPlato.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        EliminarPlato.setText("Eliminar Plato");
        EliminarPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EliminarPlatoActionPerformed(evt);
            }
        });
        getContentPane().add(EliminarPlato, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 400, 127, 46));

        regresar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        regresar.setText("Regresar al Menu Principal");
        regresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                regresarActionPerformed(evt);
            }
        });
        getContentPane().add(regresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 220, 33));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fond.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 750, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void AgregarPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AgregarPlatoActionPerformed
        CreacionPlato CE = new CreacionPlato(this); // Usar la instancia de Platos
        CE.pack(); // Ajustar el tamaño al contenido
        CE.setLocationRelativeTo(null);
        CE.setVisible(true);
        this.setVisible(false); // Oculta el formulario de menú        
    }

    public void actualizarTabla() {
        try {
            DAOPlatoImpl dao = new DAOPlatoImpl();
            List<Plato> platos = dao.listar();
            modeloTabla.setRowCount(0);
            for (Plato plato : platos) {
                modeloTabla.addRow(new Object[]{plato.getNombre(), plato.getPrecio(), plato.getCategoria()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar empleados: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_AgregarPlatoActionPerformed

    private void EliminarPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarPlatoActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) tablaMenu.getModel();
        int filaSeleccionada = tablaMenu.getSelectedRow();
        if (filaSeleccionada != -1) {
            String nombre = (String) tablaMenu.getValueAt(filaSeleccionada, 0);
            try {
                DAOPlatoImpl dao = new DAOPlatoImpl();
                Plato pla = dao.obtenerPlatoPorNombre(nombre);
                if (pla != null) {
                    dao.eliminar(pla);
                    modelo.removeRow(filaSeleccionada);
                    JOptionPane.showMessageDialog(this, "Plato eliminado correctamente.");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar el empleado: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un empleado para eliminar.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_EliminarPlatoActionPerformed

    private void regresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regresarActionPerformed
        int idEmpleado = Sesion.getInstancia().getIdEmpleado();
        MenúPrincipal menu = new MenúPrincipal();
        menu.setUsuario(usuario);
        menu.setNivelAcc(nivelAcc);
        menu.setIdEmpleado(idEmpleado); // Pasamos el ID del empleado
        menu.setVisible(true);
        menu.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_regresarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AgregarPlato;
    private javax.swing.JButton EliminarPlato;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton regresar;
    private javax.swing.JTable tablaMenu;
    // End of variables declaration//GEN-END:variables
}
