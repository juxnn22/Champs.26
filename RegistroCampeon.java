package Data;

import java.io.Serializable;

public class RegistroCampeon implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String nombreDT;
    private String pais;
    private String plantilla;

    public RegistroCampeon(String nombreDT, String pais, String plantilla) {
        this.nombreDT = nombreDT;
        this.pais = pais;
        this.plantilla = plantilla;
    }

    public String getNombreDT() {
        return nombreDT;
    }

    public String getPais() {
        return pais;
    }

    public String getPlantilla() {
        return plantilla;
    }
    
    
    
}