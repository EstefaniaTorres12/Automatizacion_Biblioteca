package co.com.Automatizacion.models;

import java.util.Map;

public class BusquedaModel {

    private String termino;
    private String categoria;
    private String anio;

    private BusquedaModel() {
    }

    public static BusquedaModel desde(Map<String, String> fila) {
        BusquedaModel model = new BusquedaModel();
        model.termino = fila.getOrDefault("termino", "");
        model.categoria = fila.getOrDefault("categoria", "");
        model.anio = fila.getOrDefault("anio", "");
        return model;
    }

    public static BusquedaModel conTermino(String termino) {
        BusquedaModel model = new BusquedaModel();
        model.termino = termino;
        return model;
    }

    public String getTermino() { return termino; }
    public String getCategoria() { return categoria; }
    public String getAnio() { return anio; }
}
