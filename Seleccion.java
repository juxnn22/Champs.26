package Entidades;

import java.util.ArrayList;
import Data.Paises;

public class Seleccion {
    private Paises pais;
    private int capital;
    private ArrayList<Futbolista> equipo;
    
    public Seleccion(Paises pais, int capital) {
        if (capital > 0) {
            try {
                this.pais = pais;
                this.capital = capital;
                this.equipo = new ArrayList<>();
            } catch (NullPointerException e) {
                System.err.println("Error, pais incorrecto");
            }  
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
    
    
}