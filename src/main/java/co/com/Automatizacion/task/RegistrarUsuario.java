package co.com.Automatizacion.task;

import co.com.Automatizacion.interactions.HacerClic;
import co.com.Automatizacion.interactions.LlenarCampo;
import co.com.Automatizacion.models.RegistroModel;
import co.com.Automatizacion.userinterfaces.RegistroPage;
import net.serenitybdd.core.di.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.thucydides.core.annotations.Step;

public class RegistrarUsuario implements Task {

    private RegistroModel modelo;

    public static RegistrarUsuario con(RegistroModel modelo) {
        return Instrumented.instanceOf(RegistrarUsuario.class)
                .withProperties(modelo);
    }

    @Step("{0} completa el formulario de registro")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                LlenarCampo.con(modelo.getNombre()).en(RegistroPage.CAMPO_NOMBRE),
                LlenarCampo.con(modelo.getApellido()).en(RegistroPage.CAMPO_APELLIDO),
                LlenarCampo.con(modelo.getEmail()).en(RegistroPage.CAMPO_EMAIL),
                LlenarCampo.con(modelo.getContrasena()).en(RegistroPage.CAMPO_CONTRASENA),
                LlenarCampo.con(modelo.getTelefono()).en(RegistroPage.CAMPO_TELEFONO),
                HacerClic.en(RegistroPage.BOTON_REGISTRAR)
        );
    }
}
