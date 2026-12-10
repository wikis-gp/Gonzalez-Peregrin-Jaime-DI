package dam.di;

/**
 * Prueba de la clase Cita (Reto 3, parte D). Se ejecuta con Shift + F6.
 */
public class PruebaCita {

    public static void main(String[] args) {
        Cita cita = new Cita("Carmen Díaz", "Dolor lumbar", "19/11/2026", "13:30",
                30, 45.50, "Revisión", "Presencial", true);
        System.out.println(cita);

        cita.setPrecio(50.00);
        cita.setConfirmada(false);
        System.out.println("Nuevo precio: " + cita.getPrecio()
                + " · ¿Confirmada? " + cita.isConfirmada());
    }
}
