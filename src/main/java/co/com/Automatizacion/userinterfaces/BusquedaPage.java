package co.com.Automatizacion.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class BusquedaPage {

    public static final Target CAMPO_BUSQUEDA =
            Target.the("campo de búsqueda").locatedBy("#search-input");

    public static final Target SELECTOR_CATEGORIA =
            Target.the("selector de categoría").locatedBy("#categoria");

    public static final Target CAMPO_ANIO =
            Target.the("campo año").locatedBy("#anio");

    public static final Target BOTON_BUSCAR =
            Target.the("botón buscar").locatedBy("button[type='submit']");

    public static final Target LISTA_RESULTADOS =
            Target.the("elemento de resultado").locatedBy(".resultado-item");

    public static final Target MENSAJE_SIN_RESULTADOS =
            Target.the("mensaje sin resultados").locatedBy(".no-results-message");

    public static final Target CONTADOR_RESULTADOS =
            Target.the("contador de resultados").locatedBy(".results-count");
}
