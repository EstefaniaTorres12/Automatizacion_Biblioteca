package co.com.Automatizacion.questions;

import co.com.Automatizacion.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ElMensajeDeBienvenida implements Question<String> {

    private ElMensajeDeBienvenida() {
    }

    public static ElMensajeDeBienvenida enPantalla() {
        return new ElMensajeDeBienvenida();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(LoginPage.MENSAJE_BIENVENIDA).answeredBy(actor);
    }
}
