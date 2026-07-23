package Red;

/**
 * Es una interfaz utilizada con el fin de servir cómo abstracción para todas aquellas clases que necesiten comunicarse por red
 * el método quedó descartado durante el desarrollo lo que me llevó a dejarlo principalmente
 * debido a una futura escalada del proyecto dónde se deseen añadir más comandos para la red
 * 
 */

public interface ComandoRed {
    
    String generarComando(String accion);
}
