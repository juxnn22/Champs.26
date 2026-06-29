package Data;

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