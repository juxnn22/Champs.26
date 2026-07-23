package LOGICA.MOTOR;

/**
 * Enumerador creado con el fin de definir factores de probabilidad numéricos 
 * para complicar el disparo según sea la distancia
 * 
 */

public enum Distancia {
    CERCA(0.25),
    MEDIA(0.5),
    LEJOS(1);
    
    private double factor;

    private Distancia(double factor) {
        this.factor = factor;
    }

    public double getFactor() {
        return factor;
    }
}