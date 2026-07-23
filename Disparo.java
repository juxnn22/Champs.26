package LOGICA.MOTOR;

import Entidades.Futbolista;

/**
 * Esta clase se encarga de calcular la probabilidad de hacer gol con un disparo
 * es la más interesante ya que implementa el enumerador Distancia con el fin de añadir 
 * un factor de probabilidad para aumentar el realismo de los momentos clave
 */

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