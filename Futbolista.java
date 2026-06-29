package Entidades;

import Data.Posiciones;
import Red.ComandoRed;

public class Futbolista implements ComandoRed {
    private String nombre;
    private Posiciones posicion;
    private int precio;
    private int velocidad;
    private int disparo;
    private int pase;
    private int defensa;
    private int atajada;
    
    public Futbolista(String n, Posiciones p, int pr, int v, int d, int ps, int ds, int a) {
        this.nombre = n;
        this.posicion = p;
        this.precio = pr;
        this.velocidad = v;
        this.disparo = d;
        this.pase = ps;
        this.defensa = ds;
        this.atajada = a;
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
    
    @Override
    public String generarComando(String accion) {
        return (accion + ":" + this.getNombre());
    }
    
    
}