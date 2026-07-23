package Data;

import java.io.*;
import java.util.ArrayList;

public class GestorHistorial {
    private static final String RUTA_ARCHIVO = System.getProperty("user.home") + File.separator + "historial_campeones.dat";
    
    public static ArrayList<RegistroCampeon> cargarHistorial() {
        ArrayList<RegistroCampeon> historial = new ArrayList<>();
        File archivo = new File(RUTA_ARCHIVO);
        
        if (archivo.exists()) {
            try {
                FileInputStream fis = new FileInputStream(archivo);
                ObjectInputStream ois = new ObjectInputStream(fis);
                historial = (ArrayList<RegistroCampeon>) ois.readObject();
                ois.close();
            } catch (Exception e) {
                System.err.println("Error de lectura: " + e.getMessage());
            }
        }
        return historial;
    }
    
    private static void guardarArchivo(ArrayList<RegistroCampeon> registro) {
        try {
            FileOutputStream fos = new FileOutputStream(RUTA_ARCHIVO);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            
            oos.writeObject(registro);
            oos.close();
            
        } catch (Exception e) {
            System.err.println("Ha ocurrido un error durante la escritura: " + e.getMessage());
        }
    }
    
    public static void registrarCampeon(RegistroCampeon nuevo) {
        ArrayList<RegistroCampeon> historial = cargarHistorial();
        
        historial.add(0, nuevo);
        if (historial.size() > 5) {
            historial.remove(5);
        }
        
        guardarArchivo(historial);
    }
    
}