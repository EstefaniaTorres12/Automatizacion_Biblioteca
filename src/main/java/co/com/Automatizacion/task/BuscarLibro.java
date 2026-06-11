package co.com.Automatizacion.task;

import co.com.Automatizacion.interactions.HacerClic;
import co.com.Automatizacion.interactions.LlenarCampo;
import co.com.Automatizacion.models.BusquedaModel;
import co.com.Automatizacion.userinterfaces.BusquedaPage;
import net.serenitybdd.core.di.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.thucydides.core.annotations.Step;

public class BuscarLibro implements Task {

    private BusquedaModel modelo;

    public static BuscarLibro con(BusquedaModel modelo) {
        return Instrumented.instanceOf(BuscarLibro.class)
                .withProperties(modelo);
    }

    @Step("{0} busca el libro con termino '#modelo.termino'")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                LlenarCampo.con(modelo.getTermino()).en(BusquedaPage.CAMPO_BUSQUEDA),
                HacerClic.en(BusquedaPage.BOTON_BUSCAR)
        );
    }
}
