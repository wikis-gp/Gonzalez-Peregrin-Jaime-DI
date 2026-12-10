package dam.di;

import javax.swing.JOptionPane;

/**
 * Pantalla 1 del boceto: inicio de sesión de ClinPlates.
 */
public class VentanaInicioSesion extends javax.swing.JFrame {

    private static final String USUARIO = "admin";
    private static final String CONTRASENA = "1234";

    public VentanaInicioSesion() {
        initComponents();
        setLocationRelativeTo(null);                // ventana centrada
        getRootPane().setDefaultButton(btnEntrar);  // pulsar Intro = pulsar Entrar
        setMinimumSize(getSize());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        pnlDatos = new javax.swing.JPanel();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblContrasena = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JPasswordField();
        lblVacia = new javax.swing.JLabel();
        chkMostrar = new javax.swing.JCheckBox();
        pnlBotones = new javax.swing.JPanel();
        btnEntrar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("ClinPlates · Iniciar sesión");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("ClinPlates");
        lblTitulo.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 10, 5, 10));
        getContentPane().add(lblTitulo, java.awt.BorderLayout.PAGE_START);

        pnlDatos.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 30, 10, 30));
        pnlDatos.setLayout(new java.awt.GridLayout(3, 2, 10, 10));

        lblUsuario.setDisplayedMnemonic('U');
        lblUsuario.setLabelFor(txtUsuario);
        lblUsuario.setText("Usuario:");
        pnlDatos.add(lblUsuario);

        txtUsuario.setColumns(12);
        txtUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUsuarioActionPerformed(evt);
            }
        });
        pnlDatos.add(txtUsuario);

        lblContrasena.setDisplayedMnemonic('C');
        lblContrasena.setLabelFor(txtContrasena);
        lblContrasena.setText("Contraseña:");
        pnlDatos.add(lblContrasena);

        txtContrasena.setColumns(12);
        pnlDatos.add(txtContrasena);
        pnlDatos.add(lblVacia);

        chkMostrar.setText("Mostrar contraseña");
        chkMostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkMostrarActionPerformed(evt);
            }
        });
        pnlDatos.add(chkMostrar);

        getContentPane().add(pnlDatos, java.awt.BorderLayout.CENTER);

        btnEntrar.setMnemonic('E');
        btnEntrar.setText("Entrar");
        btnEntrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEntrarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnEntrar);

        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });
        pnlBotones.add(btnSalir);

        getContentPane().add(pnlBotones, java.awt.BorderLayout.PAGE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEntrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEntrarActionPerformed
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe el usuario y la contraseña.",
                    "Faltan datos", JOptionPane.WARNING_MESSAGE);
        } else if (usuario.equals(USUARIO) && contrasena.equals(CONTRASENA)) {
            new VentanaPrincipal(usuario).setVisible(true); // abre la principal
            dispose();                                      // y cierra esta
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.",
                    "No se puede entrar", JOptionPane.ERROR_MESSAGE);
            txtContrasena.setText("");                      // borra la contraseña
            txtContrasena.requestFocusInWindow();           // y deja el cursor en ella
        }
    }//GEN-LAST:event_btnEntrarActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsuarioActionPerformed
        txtContrasena.requestFocusInWindow();   // Intro en el usuario lleva a la contraseña
    }//GEN-LAST:event_txtUsuarioActionPerformed

    private void chkMostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkMostrarActionPerformed
        txtContrasena.setEchoChar(chkMostrar.isSelected() ? (char) 0 : '•');
    }//GEN-LAST:event_chkMostrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEntrar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JCheckBox chkMostrar;
    private javax.swing.JLabel lblContrasena;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JLabel lblVacia;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlDatos;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
