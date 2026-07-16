package LOGICA.MOTOR;

import Entidades.Futbolista;

public class Regate implements Jugada {
    
    @Override
    public boolean ejecutar(Futbolista atacante,Futbolista defensor) {
        double regate = atacante.getVelocidad()*(Math.random()*0.5);
        double defensa = defensor.getDefensa() *(Math.random()*0.5);
        return (regate>defensa);
    }
}