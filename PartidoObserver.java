package LOGICA;

public interface PartidoObserver {
    
    void notificarMinuto(int minuto);
    void notificarMarcador(int golesMis, int golesRival);
    void notificarMomentoClave(boolean tengoBalon);
    void notificarTiempoRestante(int tiempo);
}