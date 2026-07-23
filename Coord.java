package LOGICA;

/**
 * Clase Auxiliar creada con el fin de almacenar de forma modular las coordenadas de los distintos 
 * elementos que componen la pantalla del partido
 * 
 */

public class Coord {
    private int X;
    private int Y;

    public Coord(int X, int Y) {
        this.X = X;
        this.Y = Y;
    }

    public void setX(int X) {
        this.X = X;
    }

    public void setY(int Y) {
        this.Y = Y;
    }

    public int getX() {
        return X;
    }

    public int getY() {
        return Y;
    }
    
    
}