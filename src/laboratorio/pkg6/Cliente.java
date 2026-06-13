/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio.pkg6;

/**
 *
 * @author rojas
 */
public class Cliente {
    private final String nombre;
    private final String apellido;
    private final String mail;
    private final String telefono;
    private final String direccion;

    public Cliente(String nombre, String apellido, String mail, String telefono, String direccion) {
        validarNombreApellido(nombre, apellido);
        this.nombre = nombre;
        this.apellido = apellido;
        this.mail = mail;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    private void validarNombreApellido(String nombre, String apellido) {
        if (nombre == null || nombre.trim().isEmpty() || apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre y apellido no pueden estar vacíos.");
        }
        // Validar que no contengan números
        if (nombre.matches(".*\\d.*") || apellido.matches(".*\\d.*")) {
            throw new IllegalArgumentException("El nombre y apellido no pueden contener números.");
        }
    }

    // Getters
    public String getNombreCompleto() { 
        return nombre + " " + apellido; 
    }
    public String getMail() { 
        return mail; 
    }
    public String getTelefono() {
        return telefono; 
    }
    public String getDireccion() {
        return direccion; 
    }
}