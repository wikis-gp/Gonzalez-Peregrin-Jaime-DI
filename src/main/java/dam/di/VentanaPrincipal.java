package dam.di;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 * Pantalla 2 del boceto: la agenda de citas de ClinPlates.
 */
public class VentanaPrincipal extends javax.swing.JFrame {

    private final List<Cita> citas = new ArrayList<>();   // los datos de verdad
    private DefaultTableModel modelo;                      // lo que enseña la tabla

    public VentanaPrincipal() {
        initComponents();
        modelo = (DefaultTableModel) tblCitas.getModel();
        setLocationRelativeTo(null);
        setMinimumSize(getSize());

        // Editar y Borrar, activos solo con una fila elegida
        tblCitas.getSelectionModel().addListSelectionListener(e -> {
            boolean hay = tblCitas.getSelectedRow() != -1;
            btnEditar.setEnabled(hay);
            btnBorrar.setEnabled(hay);
        });
    }

    public VentanaPrincipal(String usuario) {
        this();
        lblEstado.setText("Sesión iniciada: " + usuario);
        pack();                        // recoloca con el texto nuevo
        setLocationRelativeTo(null);
    }

    /** Pregunta antes de salir: la usan el botón Salir, Archivo › Salir y la X. */
    private void confirmarSalida() {
        Object[] opciones = {"Salir", "Cancelar"};
        int respuesta = JOptionPane.showOptionDialog(this,
                "¿Seguro que quieres salir de ClinPlates?", "Salir",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, opciones, opciones[1]);
        if (respuesta == 0) {
            System.exit(0);
        }
    }

    /** Vuelve a llenar la tabla con la lista: después de cada alta, edición o borrado. */
    private void refrescarTabla() {
        modelo.setRowCount(0);   // vacía la tabla
        for (Cita c : citas) {   // una fila por cita
            modelo.addRow(new Object[]{c.getHora(), c.getPaciente(), c.getTratamiento(),
                c.getDuracion(), c.getPrecio(), c.getModalidad(), c.isConfirmada()});
        }
        actualizarContador();
    }

    private void actualizarContador() {
        if (tblCitas.getRowCount() == citas.size()) {
            lblContador.setText("Citas: " + citas.size());
        } else {
            lblContador.setText("Mostrando " + tblCitas.getRowCount() + " de " + citas.size() + " citas");
        }
    }

    /** La posición en la lista de la cita seleccionada, o -1 si no hay ninguna. */
    private int citaSeleccionada() {
        int fila = tblCitas.getSelectedRow();   // -1 si no hay ninguna elegida
        if (fila == -1) {
            return -1;
        }
        return tblCitas.convertRowIndexToModel(fila);
    }

    /** Deja ver solo las filas cuyo paciente (columna 1) contiene el texto. */
    private void filtrar(String texto) {
        TableRowSorter<?> ordenador = (TableRowSorter<?>) tblCitas.getRowSorter();
        if (texto.isEmpty()) {
            ordenador.setRowFilter(null);   // sin filtro: todas
        } else {
            ordenador.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(texto), 1));
        }
        actualizarContador();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNombre = new javax.swing.JLabel();
        pnlLateral = new javax.swing.JPanel();
        pnlModulos = new javax.swing.JPanel();
        btnPacientes = new javax.swing.JButton();
        btnAgenda = new javax.swing.JButton();
        btnPlantillas = new javax.swing.JButton();
        btnFacturacion = new javax.swing.JButton();
        btnStock = new javax.swing.JButton();
        btnInformes = new javax.swing.JButton();
        pnlContenido = new javax.swing.JPanel();
        pnlHerramientas = new javax.swing.JPanel();
        lblSeccion = new javax.swing.JLabel();
        btnNuevo = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnBorrar = new javax.swing.JButton();
        lblBuscar = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        scpCitas = new javax.swing.JScrollPane();
        tblCitas = new javax.swing.JTable();
        lblContador = new javax.swing.JLabel();
        pnlBotones = new javax.swing.JPanel();
        lblEstado = new javax.swing.JLabel();
        btnCerrarSesion = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        mnbPrincipal = new javax.swing.JMenuBar();
        mnuArchivo = new javax.swing.JMenu();
        mniCerrarSesion = new javax.swing.JMenuItem();
        sepArchivo = new javax.swing.JPopupMenu.Separator();
        mniSalir = new javax.swing.JMenuItem();
        mnuCitas = new javax.swing.JMenu();
        mniNuevo = new javax.swing.JMenuItem();
        mniEditar = new javax.swing.JMenuItem();
        mniBorrar = new javax.swing.JMenuItem();
        sepCitas = new javax.swing.JPopupMenu.Separator();
        mniListado = new javax.swing.JMenuItem();
        mnuAyuda = new javax.swing.JMenu();
        mniAtajos = new javax.swing.JMenuItem();
        mniAcercaDe = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("ClinPlates");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblNombre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombre.setText("ClinPlates");
        lblNombre.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 10, 10, 10));
        getContentPane().add(lblNombre, java.awt.BorderLayout.PAGE_START);

        pnlLateral.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        pnlLateral.setLayout(new java.awt.BorderLayout());

        pnlModulos.setLayout(new java.awt.GridLayout(0, 1, 0, 5));

        btnPacientes.setText("Pacientes");
        btnPacientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModuloActionPerformed(evt);
            }
        });
        pnlModulos.add(btnPacientes);

        btnAgenda.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAgenda.setText("Agenda");
        btnAgenda.setToolTipText("Estás en la agenda");
        pnlModulos.add(btnAgenda);

        btnPlantillas.setText("Plantillas");
        btnPlantillas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModuloActionPerformed(evt);
            }
        });
        pnlModulos.add(btnPlantillas);

        btnFacturacion.setText("Facturación");
        btnFacturacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModuloActionPerformed(evt);
            }
        });
        pnlModulos.add(btnFacturacion);

        btnStock.setText("Stock");
        btnStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModuloActionPerformed(evt);
            }
        });
        pnlModulos.add(btnStock);

        btnInformes.setText("Informes");
        btnInformes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModuloActionPerformed(evt);
            }
        });
        pnlModulos.add(btnInformes);

        pnlLateral.add(pnlModulos, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(pnlLateral, java.awt.BorderLayout.LINE_START);

        pnlContenido.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));
        pnlContenido.setLayout(new java.awt.BorderLayout());

        pnlHerramientas.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblSeccion.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSeccion.setText("Citas");
        pnlHerramientas.add(lblSeccion);

        btnNuevo.setText("+ Nueva cita");
        btnNuevo.setToolTipText("Abre el formulario para dar de alta una cita (Ctrl+N)");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });
        pnlHerramientas.add(btnNuevo);

        btnEditar.setText("Editar…");
        btnEditar.setToolTipText("Edita la cita elegida en la tabla (Ctrl+E)");
        btnEditar.setEnabled(false);
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });
        pnlHerramientas.add(btnEditar);

        btnBorrar.setText("Borrar");
        btnBorrar.setToolTipText("Borra la cita elegida en la tabla (Supr)");
        btnBorrar.setEnabled(false);
        btnBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBorrarActionPerformed(evt);
            }
        });
        pnlHerramientas.add(btnBorrar);

        lblBuscar.setDisplayedMnemonic('B');
        lblBuscar.setLabelFor(txtBuscar);
        lblBuscar.setText("Buscar paciente:");
        pnlHerramientas.add(lblBuscar);

        txtBuscar.setColumns(14);
        txtBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarKeyReleased(evt);
            }
        });
        pnlHerramientas.add(txtBuscar);

        pnlContenido.add(pnlHerramientas, java.awt.BorderLayout.PAGE_START);

        scpCitas.setPreferredSize(new java.awt.Dimension(760, 320));

        tblCitas.setAutoCreateRowSorter(true);
        tblCitas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Hora", "Paciente", "Tratamiento", "Duración (min)", "Precio (€)", "Modalidad", "Confirmada"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Double.class, java.lang.String.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblCitas.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblCitas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCitasMouseClicked(evt);
            }
        });
        scpCitas.setViewportView(tblCitas);

        pnlContenido.add(scpCitas, java.awt.BorderLayout.CENTER);

        lblContador.setText("Citas: 0");
        lblContador.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 0, 5, 0));
        pnlContenido.add(lblContador, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(pnlContenido, java.awt.BorderLayout.CENTER);

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        pnlBotones.add(lblEstado);

        btnCerrarSesion.setText("Cerrar sesión");
        btnCerrarSesion.setToolTipText("Vuelve al inicio de sesión");
        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarSesionActionPerformed(evt);
            }
        });
        pnlBotones.add(btnCerrarSesion);

        btnSalir.setText("Salir");
        btnSalir.setToolTipText("Cierra la aplicación (Ctrl+Q)");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });
        pnlBotones.add(btnSalir);

        getContentPane().add(pnlBotones, java.awt.BorderLayout.PAGE_END);

        mnuArchivo.setMnemonic('A');
        mnuArchivo.setText("Archivo");

        mniCerrarSesion.setText("Cerrar sesión");
        mniCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCerrarSesionActionPerformed(evt);
            }
        });
        mnuArchivo.add(mniCerrarSesion);
        mnuArchivo.add(sepArchivo);

        mniSalir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mniSalir.setText("Salir");
        mniSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniSalirActionPerformed(evt);
            }
        });
        mnuArchivo.add(mniSalir);

        mnbPrincipal.add(mnuArchivo);

        mnuCitas.setMnemonic('C');
        mnuCitas.setText("Citas");

        mniNuevo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mniNuevo.setText("Nueva cita…");
        mniNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniNuevoActionPerformed(evt);
            }
        });
        mnuCitas.add(mniNuevo);

        mniEditar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mniEditar.setText("Editar cita…");
        mniEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniEditarActionPerformed(evt);
            }
        });
        mnuCitas.add(mniEditar);

        mniBorrar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0));
        mniBorrar.setText("Borrar cita");
        mniBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniBorrarActionPerformed(evt);
            }
        });
        mnuCitas.add(mniBorrar);
        mnuCitas.add(sepCitas);

        mniListado.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_L, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mniListado.setText("Listado");
        mniListado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniListadoActionPerformed(evt);
            }
        });
        mnuCitas.add(mniListado);

        mnbPrincipal.add(mnuCitas);

        mnuAyuda.setMnemonic('Y');
        mnuAyuda.setText("Ayuda");

        mniAtajos.setText("Atajos de teclado");
        mniAtajos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniAtajosActionPerformed(evt);
            }
        });
        mnuAyuda.add(mniAtajos);

        mniAcercaDe.setText("Acerca de");
        mniAcercaDe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniAcercaDeActionPerformed(evt);
            }
        });
        mnuAyuda.add(mniAcercaDe);

        mnbPrincipal.add(mnuAyuda);

        setJMenuBar(mnbPrincipal);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        new VentanaInicioSesion().setVisible(true);   // vuelve al inicio de sesión
        dispose();                                    // y cierra la principal
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        confirmarSalida();
    }//GEN-LAST:event_btnSalirActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        confirmarSalida();
    }//GEN-LAST:event_formWindowClosing

    private void mniCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniCerrarSesionActionPerformed
        btnCerrarSesionActionPerformed(evt);   // hace lo mismo que el botón
    }//GEN-LAST:event_mniCerrarSesionActionPerformed

    private void mniSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniSalirActionPerformed
        confirmarSalida();
    }//GEN-LAST:event_mniSalirActionPerformed

    private void mniNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniNuevoActionPerformed
        FormularioCita formulario = new FormularioCita(this, true);   // true = modal
        formulario.setVisible(true);   // el código espera aquí hasta que se cierre
        Cita cita = formulario.getCita();
        if (cita != null) {            // null: se ha cancelado o cerrado con la X
            citas.add(cita);
            refrescarTabla();
            lblContador.setText(lblContador.getText() + " · ✓ Cita guardada");
        }
    }//GEN-LAST:event_mniNuevoActionPerformed

    private void mniEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniEditarActionPerformed
        int posicion = citaSeleccionada();
        if (posicion == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona en la tabla la cita que quieres editar.",
                    "Editar cita", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        FormularioCita formulario = new FormularioCita(this, true);
        formulario.cargar(citas.get(posicion));   // el mismo formulario, ya relleno
        formulario.setVisible(true);
        Cita cita = formulario.getCita();
        if (cita != null) {                       // null: ha cancelado
            citas.set(posicion, cita);            // sustituye a la de antes
            refrescarTabla();
        }
    }//GEN-LAST:event_mniEditarActionPerformed

    private void mniBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniBorrarActionPerformed
        int posicion = citaSeleccionada();
        if (posicion == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona en la tabla la cita que quieres borrar.",
                    "Borrar cita", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Cita cita = citas.get(posicion);
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Seguro que quieres borrar la cita de " + cita.getPaciente()
                + " (" + cita.getFecha() + " a las " + cita.getHora() + ")?\nNo se puede deshacer.",
                "Borrar cita", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (respuesta == JOptionPane.YES_OPTION) {
            citas.remove(posicion);
            refrescarTabla();
        }
    }//GEN-LAST:event_mniBorrarActionPerformed

    private void mniListadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniListadoActionPerformed
        txtBuscar.setText("");   // quita la búsqueda: se ven todas
        filtrar("");
    }//GEN-LAST:event_mniListadoActionPerformed

    private void mniAtajosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniAtajosActionPerformed
        JOptionPane.showMessageDialog(this,
                "Ctrl + N   Nueva cita\n"
                + "Ctrl + E   Editar la cita elegida\n"
                + "Supr        Borrar la cita elegida\n"
                + "Ctrl + L   Ver todas las citas (quita la búsqueda)\n"
                + "Ctrl + Q   Salir\n\n"
                + "Alt + A / C / Y   Abrir los menús Archivo, Citas y Ayuda\n"
                + "Doble clic en una fila   Editar esa cita",
                "Atajos de teclado", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_mniAtajosActionPerformed

    private void mniAcercaDeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniAcercaDeActionPerformed
        JOptionPane.showMessageDialog(this,
                "ClinPlates\nVersión 0.2 (Hito 2)\n\n"
                + "Hecho por Jaime González Peregrín\n2.º DAM · Desarrollo de Interfaces",
                "Acerca de ClinPlates",
                JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_mniAcercaDeActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        mniNuevoActionPerformed(evt);
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        mniEditarActionPerformed(evt);
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarActionPerformed
        mniBorrarActionPerformed(evt);
    }//GEN-LAST:event_btnBorrarActionPerformed

    private void txtBuscarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarKeyReleased
        filtrar(txtBuscar.getText().trim());
    }//GEN-LAST:event_txtBuscarKeyReleased

    private void tblCitasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCitasMouseClicked
        if (evt.getClickCount() == 2) {   // doble clic en una fila = editar
            mniEditarActionPerformed(null);
        }
    }//GEN-LAST:event_tblCitasMouseClicked

    private void btnModuloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModuloActionPerformed
        JOptionPane.showMessageDialog(this, "Disponible próximamente.");
    }//GEN-LAST:event_btnModuloActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgenda;
    private javax.swing.JButton btnBorrar;
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnFacturacion;
    private javax.swing.JButton btnInformes;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnPacientes;
    private javax.swing.JButton btnPlantillas;
    private javax.swing.JButton btnSalir;
    private javax.swing.JButton btnStock;
    private javax.swing.JLabel lblBuscar;
    private javax.swing.JLabel lblContador;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblSeccion;
    private javax.swing.JMenuBar mnbPrincipal;
    private javax.swing.JMenuItem mniAcercaDe;
    private javax.swing.JMenuItem mniAtajos;
    private javax.swing.JMenuItem mniBorrar;
    private javax.swing.JMenuItem mniCerrarSesion;
    private javax.swing.JMenuItem mniEditar;
    private javax.swing.JMenuItem mniListado;
    private javax.swing.JMenuItem mniNuevo;
    private javax.swing.JMenuItem mniSalir;
    private javax.swing.JMenu mnuArchivo;
    private javax.swing.JMenu mnuAyuda;
    private javax.swing.JMenu mnuCitas;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JPanel pnlHerramientas;
    private javax.swing.JPanel pnlLateral;
    private javax.swing.JPanel pnlModulos;
    private javax.swing.JScrollPane scpCitas;
    private javax.swing.JPopupMenu.Separator sepArchivo;
    private javax.swing.JPopupMenu.Separator sepCitas;
    private javax.swing.JTable tblCitas;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
