package vista;

import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.JOptionPane;
import dao.DAOEmpleadoImpl;
import modelo.Empleado;
import modelo.Sesion;

public class IncioSecion extends javax.swing.JFrame {

    public IncioSecion() {
        initComponents();
        this.setTitle("Inicio de Sesión");
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource(""));
        this.setIconImage(icono);
        this.setSize(750, 500);
        this.setLocationRelativeTo(null);
    }
    // Método auxiliar para cifrar con MD5

    private String MD5(String input) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            byte[] array = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : array) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al generar hash MD5", e);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        TituloUsuario = new javax.swing.JLabel();
        TituloContraseña = new javax.swing.JLabel();
        BotonIS = new javax.swing.JButton();
        BotonLD = new javax.swing.JButton();
        ContraseñaRellenar = new javax.swing.JPasswordField();
        UsuarioRellenar = new javax.swing.JTextField();
        MostarC = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(750, 500));
        setResizable(false);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TituloUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        TituloUsuario.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        TituloUsuario.setText("Usuario:");
        jPanel1.add(TituloUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 100, 90, 30));

        TituloContraseña.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        TituloContraseña.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        TituloContraseña.setText("Contraseña:");
        jPanel1.add(TituloContraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 190, 120, 30));

        BotonIS.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        BotonIS.setText("Iniciar Sesión");
        BotonIS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonISActionPerformed(evt);
            }
        });
        jPanel1.add(BotonIS, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 330, 160, 40));

        BotonLD.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        BotonLD.setText("Limpiar Datos");
        BotonLD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonLDActionPerformed(evt);
            }
        });
        jPanel1.add(BotonLD, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 330, 140, 40));

        ContraseñaRellenar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        ContraseñaRellenar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ContraseñaRellenarActionPerformed(evt);
            }
        });
        jPanel1.add(ContraseñaRellenar, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 230, 310, -1));

        UsuarioRellenar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        UsuarioRellenar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UsuarioRellenarActionPerformed(evt);
            }
        });
        jPanel1.add(UsuarioRellenar, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 140, 310, -1));

        MostarC.setText("Mostrar Contraseña");
        MostarC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MostarCActionPerformed(evt);
            }
        });
        jPanel1.add(MostarC, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 270, 150, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Inicio.jpg"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 750, 500));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 750, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void UsuarioRellenarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UsuarioRellenarActionPerformed
        BotonIS.doClick();
    }//GEN-LAST:event_UsuarioRellenarActionPerformed

    private void BotonISActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonISActionPerformed
        String usuario = UsuarioRellenar.getText().trim();
        String contraseña = new String(ContraseñaRellenar.getPassword()).trim();

        if (usuario.isEmpty() || contraseña.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            DAOEmpleadoImpl dao = new DAOEmpleadoImpl();
            Empleado emp = dao.obtenerEmpleadoPorUsuario(usuario);

            if (emp != null) {
                // Comparar la contraseña ingresada con la almacenada usando MD5
                String contraseñaCifrada = MD5(contraseña);
                if (emp.getContraseña().equals(contraseñaCifrada)) {
                    int idEmpleado = emp.getIdEmpleado(); // Método getIdEmpleado() en la clase Empleado
                    String nivelAcc = emp.getNivelAcceso();

                    // Guardar el idEmpleado en el Singleton
                    Sesion.getInstancia().setIdEmpleado(idEmpleado);

                    // Configurar y mostrar el menú principal
                    MenúPrincipal menu = new MenúPrincipal();
                    menu.setUsuario(usuario);
                    menu.setNivelAcc(nivelAcc);
                    menu.setVisible(true);
                    menu.setLocationRelativeTo(null);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Contraseña incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Usuario no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al iniciar sesión: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_BotonISActionPerformed

    private void BotonLDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonLDActionPerformed
        UsuarioRellenar.setText("");
        ContraseñaRellenar.setText("");
    }//GEN-LAST:event_BotonLDActionPerformed

    private void ContraseñaRellenarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ContraseñaRellenarActionPerformed
        BotonIS.doClick();
    }//GEN-LAST:event_ContraseñaRellenarActionPerformed

    private void MostarCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MostarCActionPerformed
        if (MostarC.isSelected()) {
            ContraseñaRellenar.setEchoChar((char) 0);
        } else {
            ContraseñaRellenar.setEchoChar('*');
        }
    }//GEN-LAST:event_MostarCActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonIS;
    private javax.swing.JButton BotonLD;
    private javax.swing.JPasswordField ContraseñaRellenar;
    private javax.swing.JCheckBox MostarC;
    private javax.swing.JLabel TituloContraseña;
    private javax.swing.JLabel TituloUsuario;
    private javax.swing.JTextField UsuarioRellenar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
