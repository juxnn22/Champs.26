package LOGICA.MOTOR;

public class Acciones {
    public static final Pase PASE = new Pase();
    public static final Regate REGATE = new Regate();
    
    public static final Disparo DISPARO_LEJOS = new Disparo(Distancia.LEJOS);
    public static final Disparo DISPARO_MEDIO = new Disparo(Distancia.MEDIA);
    public static final Disparo DISPARO_CERCA = new Disparo(Distancia.CERCA);
}