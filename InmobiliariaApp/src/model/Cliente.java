package model;

public class Cliente {
    private String nombre;
    private String cedula;
    private String telefono;
    private String direccion;
    private String profesion;
    private String lugarTrabajo;
    private int salario;
    private String barrio;
    private String zona;
    private String tipo; // "Arrendador" o "Arrendatario"

    public Cliente(String nombre, String cedula, String telefono, String direccion, String profesion,
                   String lugarTrabajo, int salario, String barrio, String zona, String tipo) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
        this.direccion = direccion;
        this.profesion = profesion;
        this.lugarTrabajo = lugarTrabajo;
        this.salario = salario;
        this.barrio = barrio;
        this.zona = zona;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getProfesion() {
        return profesion;
    }

    public String getLugarTrabajo() {
        return lugarTrabajo;
    }

    public int getSalario() {
        return salario;
    }

    public String getBarrio() {
        return barrio;
    }

    public String getZona() {
        return zona;
    }

    public String getTipo() {
        return tipo;
    }

    // Métodos set para permitir la modificación de atributos del cliente
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Nota: la cédula no se suele modificar, pero si es necesario, se podría añadir un setter.
    // public void setCedula(String cedula) { this.cedula = cedula; }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public void setLugarTrabajo(String lugarTrabajo) {
        this.lugarTrabajo = lugarTrabajo;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Cédula: " + cedula + ", Tipo: " + tipo;
    }
}