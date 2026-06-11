package co.com.Automatizacion.abilities;

import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;

public class NavegacionWeb {

    private NavegacionWeb() {
    }

    public static BrowseTheWeb conElNavegadorAsignado(WebDriver driver) {
        return BrowseTheWeb.with(driver);
    }
}
