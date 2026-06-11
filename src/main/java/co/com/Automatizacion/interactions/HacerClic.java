package co.com.Automatizacion.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

public class HacerClic implements Interaction {

    private final Target elemento;

    private HacerClic(Target elemento) {
        this.elemento = elemento;
    }

    public static HacerClic en(Target elemento) {
        return new HacerClic(elemento);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(elemento));
    }
}
