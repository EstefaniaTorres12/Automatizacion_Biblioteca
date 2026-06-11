package co.com.Automatizacion.task;

import co.com.Automatizacion.utils.Constantes;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Open;

public class NavegarA implements Interaction {

    private final String url;

    private NavegarA(String url) {
        this.url = url;
    }

    public static NavegarA laLoginPage() {
        return new NavegarA(Constantes.URL_LOGIN);
    }

    public static NavegarA laRegistroPage() {
        return new NavegarA(Constantes.URL_REGISTRO);
    }

    public static NavegarA laBusquedaPage() {
        return new NavegarA(Constantes.URL_BUSQUEDA);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(url));
    }
}
