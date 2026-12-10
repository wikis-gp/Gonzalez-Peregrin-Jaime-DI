package dam.di;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.JOptionPane;

/**
 * Pantalla 3 del boceto: formulario para dar de alta o editar una cita.
 */
public class FormularioCita extends javax.swing.JDialog {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private Cita cita = null;   // null = todavía no se ha guardado

    public FormularioCita(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(parent);               // centrado sobre la principal
        getRootPane().setDefaultButton(btnGuardar);  // Intro = Guardar
        getRootPane().registerKeyboardAction(e -> dispose(),   // Escape = Cancelar
                javax.swing.KeyStroke.getKeyStroke("ESCAPE"),
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW);
    }

    public Cita getCita() {
        return cita;
    }

    /** Rellena el formulario con una cita que ya existe, para editarla. */
    public void cargar(Cita c) {
        setTitle("Editar cita");
        txtPaciente.setText(c.getPaciente());
        txtMotivo.setText(c.getMotivo());
        txtFecha.setText(c.getFecha());
        txtHora.setText(c.getHora());
        spnDuracion.setValue(c.getDuracion());
        txtPrecio.setText(String.format("%.2f", c.getPrecio()).replace('.', ','));  // 45.5 → 45,50
        cmbTratamiento.setSelectedItem(c.getTratamiento());
        if (c.getModalidad().equals("Presencial")) {
            rdbPresencial.setSelected(true);
        } else {
            rdbOnline.setSelected(true);
        }
        chkConfirmada.setSelected(c.isConfirmada());
    }

    private void avisar(String mensaje, javax.swing.JComponent campo) {
        JOptionPane.showMessageDialog(this, mensaje, "Revisa el formulario",
                JOptionPane.WARNING_MESSAGE);
        campo.requestFocusInWindow();  // el cursor, al campo que hay que corregir
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpModalidad = new javax.swing.ButtonGroup();
        pnlCentro = new javax.swing.JPanel();
        pnlCita = new javax.swing.JPanel();
        lblPaciente = new javax.swing.JLabel();
        txtPaciente = new javax.swing.JTextField();
        lblMotivo = new javax.swing.JLabel();
        txtMotivo = new javax.swing.JTextField();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblHora = new javax.swing.JLabel();
        txtHora = new javax.swing.JTextField();
        pnlTratamiento = new javax.swing.JPanel();
        lblTratamiento = new javax.swing.JLabel();
        cmbTratamiento = new javax.swing.JComboBox<>();
        lblDuracion = new javax.swing.JLabel();
        spnDuracion = new javax.swing.JSpinner();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblModalidad = new javax.swing.JLabel();
        pnlModalidad = new javax.swing.JPanel();
        rdbPresencial = new javax.swing.JRadioButton();
        rdbOnline = new javax.swing.JRadioButton();
        lblConfirmada = new javax.swing.JLabel();
        chkConfirmada = new javax.swing.JCheckBox();
        lblObligatorio = new javax.swing.JLabel();
        pnlBotones = new javax.swing.JPanel();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nueva cita");
        setModal(true);
        setResizable(false);

        pnlCentro.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 5, 10));
        pnlCentro.setLayout(new java.awt.BorderLayout());

        pnlCita.setBorder(javax.swing.BorderFactory.createTitledBorder("Paciente y cita"));
        pnlCita.setLayout(new java.awt.GridLayout(4, 2, 10, 8));

        lblPaciente.setDisplayedMnemonic('P');
        lblPaciente.setLabelFor(txtPaciente);
        lblPaciente.setText("Paciente *");
        pnlCita.add(lblPaciente);

        txtPaciente.setColumns(18);
        txtPaciente.setToolTipText("Ejemplo: Carmen Díaz");
        pnlCita.add(txtPaciente);

        lblMotivo.setDisplayedMnemonic('M');
        lblMotivo.setLabelFor(txtMotivo);
        lblMotivo.setText("Motivo *");
        pnlCita.add(lblMotivo);

        txtMotivo.setColumns(18);
        txtMotivo.setToolTipText("Ejemplo: Dolor lumbar");
        pnlCita.add(txtMotivo);

        lblFecha.setDisplayedMnemonic('F');
        lblFecha.setLabelFor(txtFecha);
        lblFecha.setText("Fecha (dd/mm/aaaa) *");
        pnlCita.add(lblFecha);

        txtFecha.setColumns(18);
        txtFecha.setToolTipText("Ejemplo: 19/11/2026");
        pnlCita.add(txtFecha);

        lblHora.setDisplayedMnemonic('H');
        lblHora.setLabelFor(txtHora);
        lblHora.setText("Hora (hh:mm) *");
        pnlCita.add(lblHora);

        txtHora.setColumns(18);
        txtHora.setToolTipText("Ejemplo: 13:30");
        pnlCita.add(txtHora);

        pnlCentro.add(pnlCita, java.awt.BorderLayout.PAGE_START);

        pnlTratamiento.setBorder(javax.swing.BorderFactory.createTitledBorder("Tratamiento y precio"));
        pnlTratamiento.setLayout(new java.awt.GridLayout(5, 2, 10, 8));

        lblTratamiento.setDisplayedMnemonic('T');
        lblTratamiento.setLabelFor(cmbTratamiento);
        lblTratamiento.setText("Tratamiento");
        pnlTratamiento.add(lblTratamiento);

        cmbTratamiento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Revisión", "Limpieza", "Primera visita", "Presupuesto" }));
        pnlTratamiento.add(cmbTratamiento);

        lblDuracion.setDisplayedMnemonic('D');
        lblDuracion.setLabelFor(spnDuracion);
        lblDuracion.setText("Duración (min)");
        pnlTratamiento.add(lblDuracion);

        spnDuracion.setModel(new javax.swing.SpinnerNumberModel(30, 5, 240, 5));
        pnlTratamiento.add(spnDuracion);

        lblPrecio.setDisplayedMnemonic('R');
        lblPrecio.setLabelFor(txtPrecio);
        lblPrecio.setText("Precio (€) *");
        pnlTratamiento.add(lblPrecio);

        txtPrecio.setColumns(18);
        txtPrecio.setToolTipText("Ejemplo: 45,50");
        pnlTratamiento.add(txtPrecio);

        lblModalidad.setText("Modalidad");
        pnlTratamiento.add(lblModalidad);

        pnlModalidad.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        grpModalidad.add(rdbPresencial);
        rdbPresencial.setSelected(true);
        rdbPresencial.setText("Presencial");
        pnlModalidad.add(rdbPresencial);

        grpModalidad.add(rdbOnline);
        rdbOnline.setText("Online");
        pnlModalidad.add(rdbOnline);

        pnlTratamiento.add(pnlModalidad);

        lblConfirmada.setText("Confirmada");
        pnlTratamiento.add(lblConfirmada);

        chkConfirmada.setText("Cita confirmada");
        pnlTratamiento.add(chkConfirmada);

        pnlCentro.add(pnlTratamiento, java.awt.BorderLayout.CENTER);

        lblObligatorio.setText("* obligatorio");
        lblObligatorio.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 0, 0));
        pnlCentro.add(lblObligatorio, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(pnlCentro, java.awt.BorderLayout.CENTER);

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnCancelar);

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnGuardar);

        getContentPane().add(pnlBotones, java.awt.BorderLayout.PAGE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // 1. Leer los campos
        String paciente = txtPaciente.getText().trim();
        String motivo = txtMotivo.getText().trim();
        String fecha = txtFecha.getText().trim();
        String hora = txtHora.getText().trim();
        int duracion = (Integer) spnDuracion.getValue();
        String textoPrecio = txtPrecio.getText().trim().replace(',', '.');   // 45,50 → 45.50
        String tratamiento = (String) cmbTratamiento.getSelectedItem();
        String modalidad = rdbPresencial.isSelected() ? "Presencial" : "Online";
        boolean confirmada = chkConfirmada.isSelected();

        // 2. Obligatorios, en el orden del formulario
        if (paciente.isEmpty()) {
            avisar("Rellena todos los campos obligatorios: falta el nombre del paciente.", txtPaciente);
            return;
        }
        if (motivo.isEmpty()) {
            avisar("Rellena todos los campos obligatorios: falta el motivo de la cita.", txtMotivo);
            return;
        }
        if (fecha.isEmpty()) {
            avisar("Rellena todos los campos obligatorios: falta la fecha.", txtFecha);
            return;
        }
        if (hora.isEmpty()) {
            avisar("Rellena todos los campos obligatorios: falta la hora.", txtHora);
            return;
        }
        if (textoPrecio.isEmpty()) {
            avisar("Rellena todos los campos obligatorios: falta el precio.", txtPrecio);
            return;
        }

        // 3. Formatos y números escritos a mano
        try {
            LocalDate.parse(fecha, FORMATO_FECHA);
        } catch (DateTimeParseException e) {
            avisar("La fecha tiene que ser un día que exista, con el formato dd/mm/aaaa, por ejemplo 19/11/2026.", txtFecha);
            return;
        }
        if (!hora.matches("([01]\\d|2[0-3]):[0-5]\\d")) {
            avisar("La hora tiene que tener el formato hh:mm, por ejemplo 13:30.", txtHora);
            return;
        }
        double precio;
        try {
            precio = Double.parseDouble(textoPrecio);
        } catch (NumberFormatException e) {
            avisar("El precio tiene que ser un número, por ejemplo 45,50.", txtPrecio);
            return;
        }
        if (precio < 0) {
            avisar("El precio no puede ser negativo. Escribe 0 si la cita es gratuita.", txtPrecio);
            return;
        }

        // 4. Todo bien: crear el objeto y cerrar
        cita = new Cita(paciente, motivo, fecha, hora, duracion, precio,
                tratamiento, modalidad, confirmada);
        dispose();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        dispose();   // cita sigue en null: no se guarda nada
    }//GEN-LAST:event_btnCancelarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JCheckBox chkConfirmada;
    private javax.swing.JComboBox<String> cmbTratamiento;
    private javax.swing.ButtonGroup grpModalidad;
    private javax.swing.JLabel lblConfirmada;
    private javax.swing.JLabel lblDuracion;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblHora;
    private javax.swing.JLabel lblModalidad;
    private javax.swing.JLabel lblMotivo;
    private javax.swing.JLabel lblObligatorio;
    private javax.swing.JLabel lblPaciente;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblTratamiento;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlCentro;
    private javax.swing.JPanel pnlCita;
    private javax.swing.JPanel pnlModalidad;
    private javax.swing.JPanel pnlTratamiento;
    private javax.swing.JRadioButton rdbOnline;
    private javax.swing.JRadioButton rdbPresencial;
    private javax.swing.JSpinner spnDuracion;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtHora;
    private javax.swing.JTextField txtMotivo;
    private javax.swing.JTextField txtPaciente;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
