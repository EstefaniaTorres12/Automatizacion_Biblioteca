package co.com.Automatizacion.stepsdefinitions;

import co.com.Automatizacion.models.RegistroModel;
import co.com.Automatizacion.questions.ElMensajeDeError;
import co.com.Automatizacion.task.NavegarA;
import co.com.Automatizacion.task.RegistrarUsuario;
import co.com.Automatizacion.userinterfaces.RegistroPage;
import cucumber.api.DataTable;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Entonces;
import net.serenitybdd.screenplay.questions.Text;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.isEmptyString;

public class RegistroSteps {

    @Dado("que el administrador esta en la pagina de registro")
    public void elAdministradorEstaEnLaPaginaDeRegistro() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laRegistroPage()
        );
    }

    @Cuando("completa el formulario de registro con los siguientes datos:")
    public void completaFormulario(DataTable tabla) {
        List<Map<String, String>> filas = tabla.asMaps(String.class, String.class);
        RegistroModel modelo = RegistroModel.desde(filas.get(0));
        theActorInTheSpotlight().attemptsTo(
                RegistrarUsuario.con(modelo)
        );
    }

    @Entonces("deberia ver el mensaje de registro exitoso")
    public void deberiaVerMensajeDeRegistroExitoso() {
        theActorInTheSpotlight().should(
                seeThat(Text.of(RegistroPage.MENSAJE_EXITO), not(isEmptyString()))
        );
    }

    @Entonces("deberia ver el error de registro {string}")
    public void deberiaVerErrorDeRegistro(String mensajeEsperado) {
        theActorInTheSpotlight().should(
                seeThat(ElMensajeDeError.enPantalla(), containsString(mensajeEsperado))
        );
    }
}
