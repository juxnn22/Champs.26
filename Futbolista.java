package Entidades;

import Data.Posiciones;
import Red.ComandoRed;
import java.awt.image.BufferedImage;
import Data.TonoPiel;

/** 
 * Entidad encargada de representar a cada futbolista, con distintos atributos que representan sus estadísticas
 * útiles al momento de calcular el resultado de las distintas jugadas 
 * Guardan sus respectivos sprites para evitar estarlos volviendo a cargar a cada rato
 */

public class Futbolista implements ComandoRed {
    private String nombre;
    private Posiciones posicion;
    private int precio;
    private int velocidad;
    private int disparo;
    private int pase;
    private int defensa;
    private int atajada;
    
    private TonoPiel tono;
    private BufferedImage spriteParado;
    private BufferedImage spriteCorriendo;
    
    public Futbolista(String n, Posiciones p, int pr, int v, int d, int ps, int ds, int a, TonoPiel tono) {
        this.nombre = n;
        this.posicion = p;
        this.precio = pr;
        this.velocidad = v;
        this.disparo = d;
        this.pase = ps;
        this.defensa = ds;
        this.atajada = a;
        this.tono = tono;
    }
    
    public TonoPiel getTonoPiel() {
        return tono;
    }
    
    public void setSprites(BufferedImage parado,BufferedImage corriendo) {
        this.spriteParado = parado;
        this.spriteCorriendo = corriendo;
    }

    public BufferedImage getSpriteParado() {
        return spriteParado;
    }

    public BufferedImage getSpriteCorriendo() {
        return spriteCorriendo;
    }
    
    
    
    
    public String getNombre() {
        return nombre;
    }

    public Posiciones getPosicion() {
        return posicion;
    }

    public int getPrecio() {
        return precio;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public int getDisparo() {
        return disparo;
    }

    public int getPase() {
        return pase;
    }

    public int getDefensa() {
        return defensa;
    }

    public int getAtajada() {
        return atajada;
    }
    
    public int calcularMedia() {
        int media = this.velocidad + this.pase + this.disparo + this.defensa + this.atajada;
        media = media / 5;
        return media;
    }
    
    @Override
    public String generarComando(String accion) {
        return (accion + ":" + this.getNombre());
    }
    
    
}