package Red;

/**
 * Interfaz creada para implementar el patron Observer con el fin de escuchar constantemente
 * si llega algún mensaje por red, y en caso de, notificar inmediatamente a la interfaz gráfica 
 * 
 */

public interface RedObserver {
    void notificarDtRegistrado();
    void notificarPaisReservado();
    void notificarRivalListo();
    void notificarAlineacion();
    void notificarCompra(String nombreFut);
    void notificarSaque(boolean saque);
}