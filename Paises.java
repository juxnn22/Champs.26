package Data;

import Red.ComandoRed;
import java.awt.Color;

/**
 * Enumerador utilizado para la selección de Paises (Mediante un JComboBox) para asegurar la integridad de los datos
 * 
 * se guarda el nombre, la ruta a una carpeta con fotos de los países (para ser mostradas al momento de la 
 * victoria de alguna selección)
 * 
 * Guarda el código RGB en un awt Color para pintar el uniforme de los jugadores de su selección y la selección del rival
 */


public enum Paises implements ComandoRed {
    ALEMANIA("/Imagenes/Banderas/alemania.png", new Color(221, 0, 0)),
    AUSTRIA("/Imagenes/Banderas/austria.png", new Color(239, 65, 53)),
    BELGICA("/Imagenes/Banderas/belgica.png", new Color(255, 233, 54)),
    BOSNIA("/Imagenes/Banderas/bosnia.png", new Color(0, 47, 108)),
    ESTADOS_UNIDOS("/Imagenes/Banderas/usa.png", new Color(60, 59, 110)),
    MEXICO("/Imagenes/Banderas/mexico.png", new Color(0, 104, 71)),
    CANADA("/Imagenes/Banderas/canada.png", new Color(255, 0, 0)),
    ARGENTINA("/Imagenes/Banderas/argentina.png", new Color(116, 172, 223)),
    BRASIL("/Imagenes/Banderas/brasil.png", new Color(0, 156, 59)),
    URUGUAY("/Imagenes/Banderas/uruguay.png", new Color(0, 168, 228)),
    COLOMBIA("/Imagenes/Banderas/colombia.png", new Color(252, 209, 22)),
    ECUADOR("/Imagenes/Banderas/ecuador.png", new Color(255, 221, 0)),
    VENEZUELA("/Imagenes/Banderas/venezuela.png", new Color(106, 19, 41)),
    FRANCIA("/Imagenes/Banderas/francia.png", new Color(0, 35, 149)),
    ESPANA("/Imagenes/Banderas/espana.png", new Color(170, 21, 27)),
    INGLATERRA("/Imagenes/Banderas/inglaterra.png", new Color(204, 0, 0)),
    PORTUGAL("/Imagenes/Banderas/portugal.png", new Color(255, 0, 0)),
    ITALIA("/Imagenes/Banderas/italia.png", new Color(0, 146, 70)),
    PAISES_BAJOS("/Imagenes/Banderas/paises_bajos.png", new Color(218, 84, 0)),
    CROACIA("/Imagenes/Banderas/croacia.png", new Color(255, 0, 0)),
    JAPON("/Imagenes/Banderas/japon.png", new Color(188, 0, 45)),
    COREA_DEL_SUR("/Imagenes/Banderas/corea_sur.png", new Color(213, 16, 48)),
    MARRUECOS("/Imagenes/Banderas/marruecos.png", new Color(193, 16, 33)),
    SENEGAL("/Imagenes/Banderas/senegal.png", new Color(0, 133, 63)),
    AUSTRALIA("/Imagenes/Banderas/australia.png", new Color(0, 0, 139));

    private final String rutaBandera;
    private final Color colorUniforme;

    Paises(String rutaBandera, Color colorUniforme) {
        this.rutaBandera = rutaBandera;
        this.colorUniforme = colorUniforme;
    }

    public String getRutaBandera() {
        return rutaBandera;
    }

    public Color getColorUniforme() {
        return colorUniforme;
    }
    
    @Override
    public String generarComando(String accion) {
        return (accion + ":" + this.name());
    }
}