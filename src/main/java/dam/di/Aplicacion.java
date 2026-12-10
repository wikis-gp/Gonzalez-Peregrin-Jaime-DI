package dam.di;

public class Aplicacion {

    public static void main(String[] args) {
        try {
            javax.swing.UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            // si Nimbus no está, se queda el aspecto por defecto
        }
        java.awt.EventQueue.invokeLater(() -> new VentanaInicioSesion().setVisible(true));
    }
}
