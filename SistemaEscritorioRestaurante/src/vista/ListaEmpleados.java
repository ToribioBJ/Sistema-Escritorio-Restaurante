package vista;

import dao.DAOEmpleadoImpl;
import modelo.Empleado;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Image;
import java.awt.Toolkit;
import modelo.Sesion;

public class ListaEmpleados extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;
    private String usuario, nivelAcc;
    private int idEmpleado;

    public ListaEmpleados(String usuario, String nivcc) {
        this.setTitle("Lista de Empleados");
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
        modeloTabla.addColumn("Usuario");
        modeloTabla.addColumn("Nombre y Apellido");
        modeloTabla.addColumn("Telefono");
        modeloTabla.addColumn("Horario");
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
        jLabel2.setText("Lista de Empleados:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 720, -1));

        AgregarPlato.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        AgregarPlato.setText("Agregar Empleado");
        AgregarPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AgregarPlatoActionPerformed(evt);
            }
        });
        getContentPane().add(AgregarPlato, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 440, 280, 46));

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

        EliminarPlato.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        EliminarPlato.setText("Eliminar Empleado");
        EliminarPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EliminarPlatoActionPerformed(evt);
            }
        });
        getContentPane().add(EliminarPlato, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 280, 46));

        regresar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        regresar.setText("Regresar al Menu Principal");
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

    private void AgregarPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AgregarPlatoActionPerformed
        CreacionEmpleado CE = new CreacionEmpleado(this); // Usar la instancia de Platos
        CE.pack(); // Ajustar el tamaño al contenido
        CE.setLocationRelativeTo(null);
        CE.setVisible(true);
        this.setVisible(false); // Oculta el formulario de menú
    }

    public void actualizarTabla() {
        try {
            DAOEmpleadoImpl dao = new DAOEmpleadoImpl();
            List<Empleado> empleados = dao.listar();
            modeloTabla.setRowCount(0); // Limpiar tabla antes de agregar los empleados
            for (Empleado empleado : empleados) {
                modeloTabla.addRow(new Object[]{empleado.getUsuario(), empleado.getNombreCompleto(),
                    empleado.getTelefono(), empleado.getHorario()});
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
            String usuario = (String) tablaMenu.getValueAt(filaSeleccionada, 0);
            try {
                DAOEmpleadoImpl dao = new DAOEmpleadoImpl();
                Empleado emp = dao.obtenerEmpleadoPorUsuario(usuario);
                if (emp != null) {
                    dao.eliminar(emp);
                    modelo.removeRow(filaSeleccionada);
                    JOptionPane.showMessageDialog(this, "Empleado eliminado correctamente.");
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
