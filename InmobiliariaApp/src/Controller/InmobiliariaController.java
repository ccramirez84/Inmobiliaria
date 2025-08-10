package Controller;

import model.*; // Importa todas las clases del paquete model
import java.util.*;
import java.util.stream.Collectors;

public class InmobiliariaController {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Propiedad> propiedades = new ArrayList<>();
    private List<Alquiler> alquileres = new ArrayList<>();

    // Registrar un cliente
    public void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    // Registrar una propiedad
    public void registrarPropiedad(Propiedad propiedad) {
        propiedades.add(propiedad);
    }

    // Registrar un alquiler
    public void registrarAlquiler(Alquiler alquiler) {
        alquileres.add(alquiler);
        // Marcar la propiedad como no disponible al ser alquilada
        for (Propiedad p : propiedades) {
            if (p.getSnr().equals(alquiler.getSnrPropiedad())) {
                p.setDisponible(false);
                break; // Una vez encontrada, salir del bucle
            }
        }
    }

    // Buscar propiedades disponibles
    public List<Propiedad> propiedadesDisponibles() {
        return propiedades.stream().filter(Propiedad::isDisponible).collect(Collectors.toList());
    }

    // Buscar propiedades por precio (valor exacto) [Requisito e]
    public List<Propiedad> buscarPorPrecio(int precio) {
        return propiedades.stream()
                .filter(p -> p.getPrecioAlquiler() == precio && p.isDisponible()) // Solo disponibles
                .collect(Collectors.toList());
    }

    // Buscar propiedades por zona y precio máximo
    public List<Propiedad> buscarPorZonaYPrecio(String zona, int precioMax) {
        return propiedades.stream()
                .filter(p -> p.getZona().equalsIgnoreCase(zona) && p.getPrecioAlquiler() <= precioMax && p.isDisponible()) // Solo disponibles
                .collect(Collectors.toList());
    }

    // Modificar cliente [Requisito d]
    public void actualizarCliente(String cedula, Cliente nuevo) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getCedula().equals(cedula)) {
                clientes.set(i, nuevo);
                return; // Cliente encontrado y actualizado, salir del método
            }
        }
        throw new IllegalArgumentException("Cliente con cédula " + cedula + " no encontrado.");
    }

    // Modificar propiedad [Requisito d]
    public void actualizarPropiedad(String snr, Propiedad nueva) {
        for (int i = 0; i < propiedades.size(); i++) {
            if (propiedades.get(i).getSnr().equals(snr)) {
                propiedades.set(i, nueva);
                return; // Propiedad encontrada y actualizada
            }
        }
        throw new IllegalArgumentException("Propiedad con SNR " + snr + " no encontrada.");
    }

    // Métodos para buscar un cliente o propiedad específico por su ID (útil para la UI de actualización)
    public Cliente buscarClientePorCedula(String cedula) {
        return clientes.stream()
                       .filter(c -> c.getCedula().equals(cedula))
                       .findFirst()
                       .orElse(null); // Retorna null si no lo encuentra
    }

    public Propiedad buscarPropiedadPorSnr(String snr) {
        return propiedades.stream()
                          .filter(p -> p.getSnr().equals(snr))
                          .findFirst()
                          .orElse(null); // Retorna null si no lo encuentra
    }

    // Getters de listas (puede ser útil para depuración o futuras extensiones)
    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<Propiedad> getPropiedades() {
        return propiedades;
    }

    public List<Alquiler> getAlquileres() {
        return alquileres;
    }
}