package Data;

import java.awt.Color;

/**Enumerador para los posibles tonos de piel de los jugadores 
*Usado en el generador de sprites para cambiar el tono de piel
* 
* Se "carga" el color de piel de cada jugador mediante un atributo en el archivo .csv
* 
* */
public enum TonoPiel {
    CLARO(new Color(255, 224, 189)),
    MORENO(new Color(198, 134, 66)),
    OSCURO(new Color(61, 38, 22));

    private final Color colorPiel;

    TonoPiel(Color color) {
        this.colorPiel = color;
    }

    public Color getColorPiel() {
        return colorPiel;
    }
}