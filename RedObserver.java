package Red;

public interface RedObserver {
    void notificarDtRegistrado();
    void notificarPaisReservado();
    void notificarRivalListo();
    void notificarAlineacion();
    void notificarCompra(String nombreFut);
    void notificarSaque(boolean saque);
}