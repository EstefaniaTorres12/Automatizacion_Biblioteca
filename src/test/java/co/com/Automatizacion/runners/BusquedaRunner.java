package co.com.Automatizacion.runners;

import cucumber.api.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/Administrador",
        glue = "co.com.Automatizacion",
        plugin = {"pretty"},
        tags = {"@busqueda", "~@ignore"},
        monochrome = true
)
public class BusquedaRunner {
}
