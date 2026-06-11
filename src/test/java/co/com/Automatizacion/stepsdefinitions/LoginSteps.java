package co.com.Automatizacion.stepsdefinitions;

import co.com.Automatizacion.models.UsuarioModel;
import co.com.Automatizacion.questions.ElMensajeDeBienvenida;
import co.com.Automatizacion.questions.ElMensajeDeError;
import co.com.Automatizacion.task.IniciarSesion;
import co.com.Automatizacion.task.NavegarA;
import cucumber.api.DataTable;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Entonces;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.isEmptyString;
import static org.hamcrest.Matchers.not;

public class LoginSteps {

    @Dado("que el administrador esta en la pagina de login")
    public void elAdministradorEstaEnLaPaginaDeLogin() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laLoginPage()
        );
    }

    @Cuando("inicia sesion con email {string} y contrasena {string}")
    public void iniciaSesionConCredenciales(String email, String contrasena) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(email, contrasena)
        );
    }

    @Cuando("inicia sesion con las siguientes credenciales:")
    public void iniciaSesionConDataTable(DataTable tabla) {
        List<Map<String, String>> filas = tabla.asMaps(String.class, String.class);
        UsuarioModel usuario = UsuarioModel.desde(filas.get(0));
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(usuario.getEmail(), usuario.getContrasena())
        );
    }

    @Entonces("deberia ver el mensaje de bienvenida")
    public void deberiaVerElMensajeDeBienvenida() {
        theActorInTheSpotlight().should(
                seeThat(ElMensajeDeBienvenida.enPantalla(), not(isEmptyString()))
        );
    }

    @Entonces("deberia ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensajeEsperado) {
        theActorInTheSpotlight().should(
                seeThat(ElMensajeDeError.enPantalla(), containsString(mensajeEsperado))
        );
    }
}
