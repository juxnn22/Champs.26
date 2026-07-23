package LOGICA;

import Data.Lector;
import Entidades.Futbolista;
import Entidades.DT;
import java.util.ArrayList;
import Data.Posiciones;
import Entidades.Seleccion;

/**
 * Clase encargada de pasarle la ruta del archivo al lector, cargar los jugadores, y establecer la base de datos del mercado de fichajes
 * maneja métodos de lógica para comprar, así cómo para buscar y eliminar jugadores por nombre para mantener la compatibilidad con la red
 * 
 * esta clase aplica el patrón de diseño Singleton
 * 
 */

public class Mercado {
    private static Mercado instancia;
    private ArrayList<Futbolista> disponibles;
    private ArrayList<Futbolista> todosLosJugadores; 
    
    private Mercado() {
        this.todosLosJugadores = Lector.leerArchivo("jugadores.csv");
        this.disponibles = new ArrayList<>(this.todosLosJugadores);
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
            for (Futbolista f: this.todosLosJugadores) {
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
    
    public static synchronized Mercado getInstancia() {
        if (instancia == null) {
            instancia = new Mercado();
        }
        return instancia;
    }
}