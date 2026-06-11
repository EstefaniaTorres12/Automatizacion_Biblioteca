package co.com.Automatizacion.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class RegistroPage {

    public static final Target CAMPO_NOMBRE =
            Target.the("campo nombre").locatedBy("#nombre");

    public static final Target CAMPO_APELLIDO =
            Target.the("campo apellido").locatedBy("#apellido");

    public static final Target CAMPO_EMAIL =
            Target.the("campo email").locatedBy("#email");

    public static final Target CAMPO_CONTRASENA =
            Target.the("campo contraseña").locatedBy("#password");

    public static final Target CAMPO_TELEFONO =
            Target.the("campo teléfono").locatedBy("#telefono");

    public static final Target BOTON_REGISTRAR =
            Target.the("botón registrar").locatedBy("button[type='submit']");

    public static final Target MENSAJE_EXITO =
            Target.the("mensaje de éxito").locatedBy(".success-message");

    public static final Target MENSAJE_ERROR =
            Target.the("mensaje de error").locatedBy(".error-message");
}
