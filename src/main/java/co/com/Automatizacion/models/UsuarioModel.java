package co.com.Automatizacion.models;

import java.util.Map;

public class UsuarioModel {

    private String nombre;
    private String email;
    private String contrasena;
    private String rol;

    private UsuarioModel() {
    }

    public static UsuarioModel desde(Map<String, String> fila) {
        UsuarioModel model = new UsuarioModel();
        model.nombre = fila.getOrDefault("nombre", "");
        model.email = fila.getOrDefault("email", "");
        model.contrasena = fila.getOrDefault("contrasena", "");
        model.rol = fila.getOrDefault("rol", "Cliente");
        return model;
    }

    public static UsuarioModel unCliente(String email, String contrasena) {
        UsuarioModel model = new UsuarioModel();
        model.email = email;
        model.contrasena = contrasena;
        model.rol = "Cliente";
        return model;
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getContrasena() { return contrasena; }
    public String getRol() { return rol; }
}
