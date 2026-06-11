package co.com.Automatizacion.questions;

import co.com.Automatizacion.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ElMensajeDeError implements Question<String> {

    private ElMensajeDeError() {
    }

    public static ElMensajeDeError enPantalla() {
        return new ElMensajeDeError();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(LoginPage.MENSAJE_ERROR).answeredBy(actor);
    }
}
