package LOGICA.MOTOR;

import Entidades.Futbolista;

/**
 * Clase encargada de calcular el éxito de un regate
 *
 */

public class Pase implements Jugada {
    
    
    
    @Override 
    public boolean ejecutar(Futbolista atacante, Futbolista defensor) {
        double pase = atacante.getPase() * (Math.random()*0.7);
        double defensa = defensor.getDefensa() * (Math.random()*0.7);
        return (pase>defensa);
    }
}