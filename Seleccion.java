package Entidades;

import java.util.ArrayList;
import Data.Paises;

/** Representa a la selección del respectivo país, cumple la función de almacenar
 * los datos (País, Capital y la plantilla)
 * 
 * 
 */

public class Seleccion {
    private Paises pais;
    private int capital;
    private ArrayList<Futbolista> equipo;
    
    public Seleccion(Paises pais, int capital) {
        if (capital > 0) {
            this.pais = pais;
            this.capital = capital;
            this.equipo = new ArrayList<>();
        } else {
            System.out.println("Error, el capital debe ser mayor a 0.");
        }
    }
    
    public void addFutbolista(Futbolista f) {
        this.equipo.add(f);
    }
    
    public void restar(int cantidad) {
        this.capital -= cantidad;
    }
    

    public Paises getPais() {
        return pais;
    }

    public int getCapital() {
        return capital;
    }

    public ArrayList<Futbolista> getEquipo() {
        return equipo;
    }

    public void setPais(Paises pais) {
        this.pais = pais;
    }

    public void setCapital(int capital) {
        this.capital = capital;
    }

    public void setEquipo(ArrayList<Futbolista> equipo) {
        this.equipo = equipo;
    }
    
    public String equipoString() {
        StringBuilder texto = new StringBuilder();
        
        for (int i=0; i<this.equipo.size(); i++) {
            texto.append(this.equipo.get(i).getNombre());
            
            if (i < this.equipo.size()) {
                texto.append(",");
            }
        }
        return texto.toString();
    }
    
    
}