package co.com.Automatizacion.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;

public class LlenarCampo implements Interaction {

    private final Target campo;
    private final String valor;

    private LlenarCampo(Target campo, String valor) {
        this.campo = campo;
        this.valor = valor;
    }

    public static LlenarCampo con(String valor) {
        return new LlenarCampo(null, valor);
    }

    public LlenarCampo en(Target campo) {
        return new LlenarCampo(campo, this.valor);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(valor).into(campo));
    }
}
