package bamo.aplicacion;

import bamo.dominio.Configuracion;

public class ConfiguracionFactory {

    public static Configuracion get() {
        return new Configuracion();
    }
}
