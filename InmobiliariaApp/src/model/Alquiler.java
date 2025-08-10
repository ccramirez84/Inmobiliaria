package model;

import java.time.LocalDate;

public class Alquiler {
    private String snrPropiedad;
    private String cedulaArrendatario;
    private LocalDate fechaInicio;
    private LocalDate fechaFin; // Puede ser null si aún está en curso

    public Alquiler(String snrPropiedad, String cedulaArrendatario, LocalDate fechaInicio, LocalDate fechaFin) {
        this.snrPropiedad = snrPropiedad;
        this.cedulaArrendatario = cedulaArrendatario;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public String getSnrPropiedad() {
        return snrPropiedad;
    }

    public String getCedulaArrendatario() {
        return cedulaArrendatario;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    @Override
    public String toString() {
        return "Propiedad SNR: " + snrPropiedad + ", Arrendatario Cédula: " + cedulaArrendatario +
               ", Inicio: " + fechaInicio + (fechaFin != null ? ", Fin: " + fechaFin : "");
    }
}