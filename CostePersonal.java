  GNU nano 8.7                                          public class CostePersonal {

    // Constante simbólica que reemplaza el número mágico 20
    private static final float HORAS_EXTRAS_VALOR = 20;

    static float costeDelPersonal(Trabajador[] trabajadores) {
        float costeFinal = 0;
        Trabajador trabajador;
        for (int i = 0; i < trabajadores.length; i++) {
            trabajador = trabajadores[i];
            if (trabajador.getTipoTrabajador() == Trabajador.DIRECTOR || 
                trabajador.getTipoTrabajador() == Trabajador.SUBDIRECTOR) {
                costeFinal += trabajador.getNomina();
            } else {
                costeFinal += trabajador.getNomina() + (trabajador.getHorasExtras() * HORAS_EXTRAS_VALOR);
            }
        }
        return costeFinal;
    }
}
