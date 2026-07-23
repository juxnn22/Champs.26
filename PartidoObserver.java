package LOGICA;

/**
 * 
 * Otra interfaz gráfica que aplica el patrón Observer, en este caso, para actualizar la interfaz gráfica durante el partido
 */

public interface PartidoObserver {
    
    void notificarCambioEstado(EstadoPartido estado);
    void notificarMomentoClave(boolean tengoBalon);
    void notificarTiempoRestante(int tiempo);
}