package dam.di;

/**
 * Una cita de la clínica de fisioterapia ClinPlates.
 * Cada atributo es un campo de FICHA.md.
 */
public class Cita {

    private String paciente;      // texto
    private String motivo;        // texto
    private String fecha;         // texto (dd/mm/aaaa)
    private String hora;          // texto (hh:mm)
    private int duracion;         // entero (minutos)
    private double precio;        // decimal (€)
    private String tratamiento;   // lista: Revisión / Limpieza / Primera visita / Presupuesto
    private String modalidad;     // opción: Presencial / Online
    private boolean confirmada;   // sí/no

    public Cita(String paciente, String motivo, String fecha, String hora, int duracion,
            double precio, String tratamiento, String modalidad, boolean confirmada) {
        this.paciente = paciente;
        this.motivo = motivo;
        this.fecha = fecha;
        this.hora = hora;
        this.duracion = duracion;
        this.precio = precio;
        this.tratamiento = tratamiento;
        this.modalidad = modalidad;
        this.confirmada = confirmada;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        if (duracion <= 0) {
            throw new IllegalArgumentException("La duración tiene que ser mayor que 0");
        }
        this.duracion = duracion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precio = precio;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public boolean isConfirmada() {
        return confirmada;
    }

    public void setConfirmada(boolean confirmada) {
        this.confirmada = confirmada;
    }

    @Override
    public String toString() {
        return "Cita{" + "paciente=" + paciente + ", motivo=" + motivo + ", fecha=" + fecha
                + ", hora=" + hora + ", duracion=" + duracion + ", precio=" + precio
                + ", tratamiento=" + tratamiento + ", modalidad=" + modalidad
                + ", confirmada=" + confirmada + '}';
    }
}
