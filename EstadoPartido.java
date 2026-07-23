package LOGICA; 

/**
 * Clase encargada de actualizar constantemente los datos de la intefaz gráfica
 *
 */

public class EstadoPartido {
    private int minuto;
    private int GolesMis;
    private int GolesRival;
    
    private Coord miPortero;
    private Coord miDefensaIzq;
    private Coord miDefensaDer;
    private Coord miDelanteroDer;
    private Coord miDelanteroIzq;
    
    private Coord rivalPortero;
    private Coord rivalDefensaIzq;
    private Coord rivalDefensaDer;
    private Coord rivalDelanteroIzq;
    private Coord rivalDelanteroDer;
    
    private Coord balon;    

    public EstadoPartido() {
    }
    
    
    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public int getGolesMis() {
        return GolesMis;
    }

    public void setGolesMis(int GolesMis) {
        this.GolesMis = GolesMis;
    }

    public int getGolesRival() {
        return GolesRival;
    }

    public void setGolesRival(int GolesRival) {
        this.GolesRival = GolesRival;
    }

    public Coord getMiPortero() {
        return miPortero;
    }

    public void setMiPortero(Coord miPortero) {
        this.miPortero = miPortero;
    }

    public Coord getMiDefensaIzq() {
        return miDefensaIzq;
    }

    public void setMiDefensaIzq(Coord miDefensaIzq) {
        this.miDefensaIzq = miDefensaIzq;
    }

    public Coord getMiDefensaDer() {
        return miDefensaDer;
    }

    public void setMiDefensaDer(Coord miDefensaDer) {
        this.miDefensaDer = miDefensaDer;
    }

    public Coord getMiDelanteroDer() {
        return miDelanteroDer;
    }

    public void setMiDelanteroDer(Coord miDelanteroDer) {
        this.miDelanteroDer = miDelanteroDer;
    }

    public Coord getMiDelanteroIzq() {
        return miDelanteroIzq;
    }

    public void setMiDelanteroIzq(Coord miDelanteroIzq) {
        this.miDelanteroIzq = miDelanteroIzq;
    }

    public Coord getRivalPortero() {
        return rivalPortero;
    }

    public void setRivalPortero(Coord rivalPortero) {
        this.rivalPortero = rivalPortero;
    }

    public Coord getRivalDefensaIzq() {
        return rivalDefensaIzq;
    }

    public void setRivalDefensaIzq(Coord rivalDefensaIzq) {
        this.rivalDefensaIzq = rivalDefensaIzq;
    }

    public Coord getRivalDefensaDer() {
        return rivalDefensaDer;
    }

    public void setRivalDefensaDer(Coord rivalDefensaDer) {
        this.rivalDefensaDer = rivalDefensaDer;
    }

    public Coord getRivalDelanteroIzq() {
        return rivalDelanteroIzq;
    }

    public void setRivalDelanteroIzq(Coord rivalDelanteroIzq) {
        this.rivalDelanteroIzq = rivalDelanteroIzq;
    }

    public Coord getRivalDelanteroDer() {
        return rivalDelanteroDer;
    }

    public void setRivalDelanteroDer(Coord rivalDelanteroDer) {
        this.rivalDelanteroDer = rivalDelanteroDer;
    }

    public Coord getBalon() {
        return balon;
    }

    public void setBalon(Coord balon) {
        this.balon = balon;
    }
    
    
}