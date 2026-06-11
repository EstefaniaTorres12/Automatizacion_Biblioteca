package co.com.Automatizacion.questions;

import co.com.Automatizacion.userinterfaces.BusquedaPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.List;

public class ElResultadoBusqueda implements Question<List<String>> {

    private ElResultadoBusqueda() {
    }

    public static ElResultadoBusqueda enPantalla() {
        return new ElResultadoBusqueda();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        return Text.ofEach(BusquedaPage.LISTA_RESULTADOS).answeredBy(actor);
    }
}
