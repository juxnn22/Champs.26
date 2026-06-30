package LOGICA;

import Entidades.Futbolista;
import Entidades.DT;
import java.util.ArrayList;
import Data.Posiciones;
import Entidades.Seleccion;

public class Mercado {
    private static Mercado instancia;
    private ArrayList<Futbolista> disponibles;
    
    private Mercado(ArrayList<Futbolista> lista) {
        this.disponibles = lista;
    }
    
    public ArrayList<Futbolista> filtrar(Posiciones posicion) {
        ArrayList<Futbolista> filtrados = new ArrayList<>();
        
        if (posicion != null) {
            for (Futbolista f: this.disponibles) {
                if (f.getPosicion() == posicion) {
                    filtrados.add(f);
                }
            }
        }
        return filtrados;
    }
    
    public boolean comprarJugador(DT director, Futbolista fb) {
        if ((director != null) && (fb != null)) {
            if (director.getSeleccion() == null) {
                return false;
            }
            
            Seleccion sl = director.getSeleccion(); 
            if (sl.getCapital() >= fb.getPrecio()) {
                sl.restar(fb.getPrecio());
                sl.addFutbolista(fb);
                this.disponibles.remove(fb);
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public ArrayList<Futbolista> getDisponibles() {
        return disponibles;
    }
    
    public Futbolista buscarNombre(String nombre) {
        if (nombre != null) {
            for (Futbolista f:this.disponibles) {
                if (nombre.equalsIgnoreCase(f.getNombre())) {
                    return f;
                }
            }
        }
        return null;
    }
    
    public boolean eliminarNombre(String nombre) {
        Futbolista fb = this.buscarNombre(nombre);
        if (fb != null) {
            this.disponibles.remove(fb);
            return true;
        }
        return false;
    }
    
    public static synchronized Mercado getInstancia(ArrayList<Futbolista> lista) {
        if (instancia == null) {
            instancia = new Mercado(lista);
        }
        return instancia;
    }
    
    public static synchronized Mercado getInstancia() {
        return instancia;
    }
}