package LOGICA.MOTOR;

import Entidades.Futbolista;

public interface Jugada {
    
    boolean ejecutar(Futbolista atacante, Futbolista defensor);
}
