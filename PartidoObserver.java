package LOGICA;

public interface PartidoObserver {
    
    void notificarCambioEstado(EstadoPartido estado);
    void notificarMomentoClave(boolean tengoBalon);
    void notificarTiempoRestante(int tiempo);
}