package LOGICA.MOTOR;

/** 
 * Clase creada con el fin de hacer una única instancia de cada respectiva acción
 * así ahorrando recursos de hardware y manteniendo una única instancia global para 
 * cada una de las acciones
 * 
 */

public class Acciones {
    public static final Pase PASE = new Pase();
    public static final Regate REGATE = new Regate();
    
    public static final Disparo DISPARO_LEJOS = new Disparo(Distancia.LEJOS);
    public static final Disparo DISPARO_MEDIO = new Disparo(Distancia.MEDIA);
    public static final Disparo DISPARO_CERCA = new Disparo(Distancia.CERCA);
}