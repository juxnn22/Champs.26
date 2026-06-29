package LOGICA.MOTOR;

import Entidades.Futbolista;

public class Disparo implements Jugada {
    private Distancia distancia;

    public Disparo(Distancia distancia) {
        this.distancia = distancia;
    }
    
    @Override
    public boolean ejecutar(Futbolista atacante, Futbolista defensor) {
        double factor = this.distancia.getFactor();
        double potencia = atacante.getDisparo() / factor;
        double ataque = potencia * (Math.random()*0.5);
        double defensa = defensor.getAtajada() * (Math.random()*0.5);
        return (ataque>defensa);
    }
}