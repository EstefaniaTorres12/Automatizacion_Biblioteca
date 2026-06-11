package co.com.Automatizacion.models;

import java.util.Map;

public class RegistroModel {

    private String nombre;
    private String apellido;
    private String email;
    private String contrasena;
    private String telefono;

    private RegistroModel() {
    }

    public static RegistroModel desde(Map<String, String> fila) {
        RegistroModel model = new RegistroModel();
        model.nombre = fila.getOrDefault("nombre", "");
        model.apellido = fila.getOrDefault("apellido", "");
        model.email = fila.getOrDefault("email", "");
        model.contrasena = fila.getOrDefault("contrasena", "");
        model.telefono = fila.getOrDefault("telefono", "");
        return model;
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getEmail() { return email; }
    public String getContrasena() { return contrasena; }
    public String getTelefono() { return telefono; }
}
