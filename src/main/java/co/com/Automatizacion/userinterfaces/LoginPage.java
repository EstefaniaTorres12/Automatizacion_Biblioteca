package co.com.Automatizacion.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target CAMPO_EMAIL =
            Target.the("campo de email").locatedBy("#email");

    public static final Target CAMPO_CONTRASENA =
            Target.the("campo de contraseña").locatedBy("#password");

    public static final Target BOTON_INGRESAR =
            Target.the("botón ingresar").locatedBy("button[type='submit']");

    public static final Target MENSAJE_BIENVENIDA =
            Target.the("mensaje de bienvenida").locatedBy(".welcome-message");

    public static final Target MENSAJE_ERROR =
            Target.the("mensaje de error").locatedBy(".error-message");
}
