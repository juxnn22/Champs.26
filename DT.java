package Entidades;

import Data.Paises;
import Red.ComandoRed;

/**
 * Entidad encargada de representar al usuario, con distintos atributos tales que:
 * El nombre del jugador
 * La selección con la que desea jugar
 * 
 */

public class DT implements ComandoRed{
    private String nombre;
    private Seleccion seleccion;
    
    public DT(String nombre) {
        this.nombre = nombre;
        this.seleccion = null;
    }
    
    public void asignarSeleccion(Seleccion s) {
        this.seleccion = s;
    }

    public String getNombre() {
        return nombre;
    }

    public Seleccion getSeleccion() {
        return seleccion;
    }
    
    @Override
    public String generarComando(String accion) {
        return (accion + ":" + this.nombre);
    }
}