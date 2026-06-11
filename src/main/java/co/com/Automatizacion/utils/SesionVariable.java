package co.com.Automatizacion.utils;

import net.serenitybdd.core.Serenity;

public enum SesionVariable {

    EMAIL_USUARIO,
    CONTRASENA_USUARIO,
    NOMBRE_USUARIO,
    ROL_USUARIO,
    TOKEN_SESION,
    TERMINO_BUSQUEDA;

    public void guardar(Object valor) {
        Serenity.setSessionVariable(this.name()).to(valor);
    }

    @SuppressWarnings("unchecked")
    public <T> T obtener() {
        return (T) Serenity.sessionVariableCalled(this.name());
    }
}
