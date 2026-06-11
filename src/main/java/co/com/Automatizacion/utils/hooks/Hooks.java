package co.com.Automatizacion.utils.hooks;

import cucumber.api.java.After;
import cucumber.api.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class Hooks {

    @Before
    public void configurarEscenario() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Administrador");
    }

    @After
    public void limpiarEscenario() {
        OnStage.drawTheCurtain();
    }
}
