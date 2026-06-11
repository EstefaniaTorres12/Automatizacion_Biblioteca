package co.com.Automatizacion.models;

public class UsuarioBuilder {

    private String email = "admin@biblioteca.com";
    private String contrasena = "Admin123";

    private UsuarioBuilder() {
    }

    public static UsuarioBuilder unUsuario() {
        return new UsuarioBuilder();
    }

    public static UsuarioBuilder unUsuarioInvalido() {
        return new UsuarioBuilder()
                .conEmail("noexiste@test.com")
                .conContrasena("wrongpass");
    }

    public UsuarioBuilder conEmail(String email) {
        this.email = email;
        return this;
    }

    public UsuarioBuilder conContrasena(String contrasena) {
        this.contrasena = contrasena;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public String getContrasena() {
        return contrasena;
    }
}
