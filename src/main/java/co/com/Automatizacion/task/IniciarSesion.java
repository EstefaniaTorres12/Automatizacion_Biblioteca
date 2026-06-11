package co.com.Automatizacion.task;

import co.com.Automatizacion.interactions.HacerClic;
import co.com.Automatizacion.interactions.LlenarCampo;
import co.com.Automatizacion.userinterfaces.LoginPage;
import net.serenitybdd.core.di.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.thucydides.core.annotations.Step;

public class IniciarSesion implements Task {

    private String email;
    private String contrasena;

    public static IniciarSesion conCredenciales(String email, String contrasena) {
        return Instrumented.instanceOf(IniciarSesion.class)
                .withProperties(email, contrasena);
    }

    @Step("{0} inicia sesion con email '#email'")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                LlenarCampo.con(email).en(LoginPage.CAMPO_EMAIL),
                LlenarCampo.con(contrasena).en(LoginPage.CAMPO_CONTRASENA),
                HacerClic.en(LoginPage.BOTON_INGRESAR)
        );
    }
}
