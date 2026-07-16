package Data;

import java.awt.Color;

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