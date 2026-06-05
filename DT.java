package Entidades;

import Data.Paises;

public class DT {
    private String nombre;
    private Seleccion seleccion;
    
    public DT(String nombre, Paises pais, int capital) {
        this.nombre = nombre;
        this.seleccion = new Seleccion(pais, capital);
    }
}