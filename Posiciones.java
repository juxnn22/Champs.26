package Data;

/** 
 * Enumerador de Posiciones para proteger los datos de posibles bugs de escritura al momento de 
 * cargar a los jugadores
 * 
 */

public enum Posiciones {
    PORTERO("Portero"),
    DEFENSA("Defensa"),
    DELANTERO("Delantero");
    
    private final String posicion;
    
    private Posiciones(String pos) {
        this.posicion = pos;
    }

    public String getPosicion() {
        return posicion;
    }
    
    
}