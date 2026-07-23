package LOGICA.MOTOR;

import Entidades.Futbolista;

/**
 * Interfaz encargada de establecer el contrato y la abstracción con todas las otras jugadas
 * 
 * 
 */

public interface Jugada {
    /**
     * 
     * @param atacante recibe el atacante que realiza la jugada
     * @param defensor y al jugador que la defiende
     * @return retorna un valor booleano con el fin de verificar el resultado de la jugada
     */
    boolean ejecutar(Futbolista atacante, Futbolista defensor);
}
