package Data;

import Red.ComandoRed;

public enum Paises implements ComandoRed {
    ALEMANIA("/Imagenes/Banderas/alemania.png", "221,0,0"),
    AUSTRIA("/Imagenes/Banderas/austria.png", "239,65,53"),
    BELGICA("/Imagenes/Banderas/belgica.png", "255,233,54"),
    BOSNIA("/Imagenes/Banderas/bosnia.png", "0,47,108"),
    ESTADOS_UNIDOS("/Imagenes/Banderas/usa.png", "60,59,110"),
    MEXICO("/Imagenes/Banderas/mexico.png", "0,104,71"),
    CANADA("/Imagenes/Banderas/canada.png", "255,0,0"),
    ARGENTINA("/Imagenes/Banderas/argentina.png", "116,172,223"),
    BRASIL("/Imagenes/Banderas/brasil.png", "0,156,59"),
    URUGUAY("/Imagenes/Banderas/uruguay.png", "0,168,228"),
    COLOMBIA("/Imagenes/Banderas/colombia.png", "252,209,22"),
    ECUADOR("/Imagenes/Banderas/ecuador.png", "255,221,0"),
    VENEZUELA("/Imagenes/Banderas/venezuela.png", "106,19,41"),
    FRANCIA("/Imagenes/Banderas/francia.png", "0,35,149"),
    ESPANA("/Imagenes/Banderas/espana.png", "170,21,27"),
    INGLATERRA("/Imagenes/Banderas/inglaterra.png", "204,0,0"),
    PORTUGAL("/Imagenes/Banderas/portugal.png", "255,0,0"),
    ITALIA("/Imagenes/Banderas/italia.png", "0,146,70"),
    PAISES_BAJOS("/Imagenes/Banderas/paises_bajos.png", "218,84,0"),
    CROACIA("/Imagenes/Banderas/croacia.png", "255,0,0"),
    JAPON("/Imagenes/Banderas/japon.png", "188,0,45"),
    COREA_DEL_SUR("/Imagenes/Banderas/corea_sur.png", "213,16,48"),
    MARRUECOS("/Imagenes/Banderas/marruecos.png", "193,16,33"),
    SENEGAL("/Imagenes/Banderas/senegal.png", "0,133,63"),
    AUSTRALIA("/Imagenes/Banderas/australia.png", "0,0,139");

    private final String rutaBandera;
    private final String colorRGB;
    
    
    Paises(String rutaBandera, String colorRGB) {
        this.rutaBandera = rutaBandera;
        this.colorRGB = colorRGB;
    }


    public String getRutaBandera() {
        return rutaBandera;
    }

    public String getColorRGB() {
        return colorRGB;
    }
    
    @Override
    public String generarComando(String accion) {
        return (accion + ":" + this.name());
    }
}