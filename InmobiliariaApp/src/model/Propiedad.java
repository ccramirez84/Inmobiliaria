package model;

public class Propiedad {
    private String snr;
    private String direccion;
    private String telefono;
    private String descripcion;
    private String barrio;
    private String zona;
    private int precioAlquiler;
    private boolean disponible;
    private String cedulaPropietario;

    public Propiedad(String snr, String direccion, String telefono, String descripcion,
                     String barrio, String zona, int precioAlquiler, boolean disponible, String cedulaPropietario) {
        this.snr = snr;
        this.direccion = direccion;
        this.telefono = telefono;
        this.descripcion = descripcion;
        this.barrio = barrio;
        this.zona = zona;
        this.precioAlquiler = precioAlquiler;
        this.disponible = disponible;
        this.cedulaPropietario = cedulaPropietario;
    }

    public String getSnr() {
        return snr;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getBarrio() {
        return barrio;
    }

    public String getZona() {
        return zona;
    }

    public int getPrecioAlquiler() {
        return precioAlquiler;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public String getCedulaPropietario() {
        return cedulaPropietario;
    }

    // Métodos set añadidos para permitir la modificación
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public void setPrecioAlquiler(int precioAlquiler) {
        this.precioAlquiler = precioAlquiler;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void setCedulaPropietario(String cedulaPropietario) {
        this.cedulaPropietario = cedulaPropietario;
    }

    @Override
    public String toString() {
        return direccion + " - $" + precioAlquiler + (disponible ? " (Disponible)" : " (Alquilada)");
    }
}