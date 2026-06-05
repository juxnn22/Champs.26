package Entidades;

public class Futbolista {
    private String nombre;
    private String posicion;
    private int precio;
    private int velocidad;
    private int disparo;
    private int pase;
    private int defensa;
    private int atajada;
    
    public Futbolista(String n, String p, int pr, int v, int d, int ps, int ds, int a) {
        this.nombre = n;
        this.posicion = p;
        this.precio = pr;
        this.velocidad = v;
        this.disparo = d;
        this.pase = ps;
        this.defensa = ds;
        this.atajada = a;
    }
}