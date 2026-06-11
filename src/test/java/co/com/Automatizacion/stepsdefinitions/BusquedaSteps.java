package co.com.Automatizacion.stepsdefinitions;

import co.com.Automatizacion.models.BusquedaModel;
import co.com.Automatizacion.questions.ElResultadoBusqueda;
import co.com.Automatizacion.task.BuscarLibro;
import co.com.Automatizacion.task.NavegarA;
import co.com.Automatizacion.userinterfaces.BusquedaPage;
import cucumber.api.DataTable;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Entonces;
import net.serenitybdd.screenplay.questions.Text;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.isEmptyString;

public class BusquedaSteps {

    @Dado("que el administrador esta en la pagina de busqueda")
    public void elAdministradorEstaEnLaPaginaDeBusqueda() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laBusquedaPage()
        );
    }

    @Cuando("busca el libro {string}")
    public void buscaElLibro(String termino) {
        theActorInTheSpotlight().attemptsTo(
                BuscarLibro.con(BusquedaModel.conTermino(termino))
        );
    }

    @Cuando("realiza una busqueda con los siguientes criterios:")
    public void realizaBusquedaConCriterios(DataTable tabla) {
        List<Map<String, String>> filas = tabla.asMaps(String.class, String.class);
        BusquedaModel modelo = BusquedaModel.desde(filas.get(0));
        theActorInTheSpotlight().attemptsTo(
                BuscarLibro.con(modelo)
        );
    }

    @Entonces("deberia ver resultados de busqueda")
    public void deberiaVerResultadosDeBusqueda() {
        theActorInTheSpotlight().should(
                seeThat(ElResultadoBusqueda.enPantalla(), hasSize(greaterThan(0)))
        );
    }

    @Entonces("el resultado deberia incluir {string}")
    public void elResultadoDeberiaIncluir(String titulo) {
        theActorInTheSpotlight().should(
                seeThat(ElResultadoBusqueda.enPantalla(), hasItem(org.hamcrest.Matchers.containsString(titulo)))
        );
    }

    @Entonces("deberia ver el mensaje de sin resultados")
    public void deberiaVerMensajeSinResultados() {
        theActorInTheSpotlight().should(
                seeThat(Text.of(BusquedaPage.MENSAJE_SIN_RESULTADOS), not(isEmptyString()))
        );
    }
}
