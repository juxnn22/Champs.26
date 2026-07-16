package LOGICA.MOTOR;

public enum Distancia {
    CERCA(0.25),
    MEDIA(0.5),
    LEJOS(1);
    
    private double factor;

    private Distancia(double factor) {
        this.factor = factor;
    }

    public double getFactor() {
        return factor;
    }
}