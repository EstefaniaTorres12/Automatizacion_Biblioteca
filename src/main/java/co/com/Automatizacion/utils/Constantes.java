package co.com.Automatizacion.utils;

import net.thucydides.core.environment.SystemEnvironmentVariables;
import net.thucydides.core.util.EnvironmentVariables;

public final class Constantes {

    private static final EnvironmentVariables ENV =
            SystemEnvironmentVariables.createEnvironmentVariables();

    public static final String URL_BASE =
            ENV.getProperty("webdriver.base.url", "http://localhost:5173");

    public static final String URL_LOGIN = URL_BASE + "/login";
    public static final String URL_REGISTRO = URL_BASE + "/registro";
    public static final String URL_BUSQUEDA = URL_BASE + "/busqueda";

    private Constantes() {
    }
}
