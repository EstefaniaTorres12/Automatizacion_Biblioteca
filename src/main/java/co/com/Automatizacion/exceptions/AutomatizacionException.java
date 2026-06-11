package co.com.Automatizacion.exceptions;

public class AutomatizacionException extends RuntimeException {

    public AutomatizacionException(String mensaje) {
        super(mensaje);
    }

    public AutomatizacionException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
