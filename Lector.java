package Data;

import Entidades.Futbolista;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**Clase Super importante: Utilizada para leer, procesar y cargar toda la base de datos de jugadores 
 * 
 * Formato del archivo:
 * Nombre Posición Precio Velocidad Disparo Pase Defensa Atajada Tono_Piel
 * 
 * Es una clase global sin atributos ni métodos de instancia, lo que permite poder
 * utilizarla sin necesidad de instanciarla (new Lector()), Ej: Las clases envoltorio de los primitivos
 * o Math
 */
public class Lector {
    
    public static ArrayList<Futbolista> leerArchivo(String ruta) {
        ArrayList<Futbolista> lista = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            
            String primera = br.readLine();
            
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                
                if (partes.length == 8 || partes.length == 9) {
                    String nombre = partes[0].trim();
                    String pos = ((partes[1]).toUpperCase()).trim();
                    Posiciones posicion = Posiciones.valueOf(pos);
                    int precio = Integer.parseInt(partes[2].trim());
                    int velocidad = Integer.parseInt(partes[3].trim());
                    int disparo = Integer.parseInt(partes[4].trim());
                    int pase = Integer.parseInt(partes[5].trim());
                    int defensa = Integer.parseInt(partes[6].trim());
                    int atajada = Integer.parseInt(partes[7].trim());

                    Data.TonoPiel piel;
                    if (partes.length == 9) {
                        piel = Data.TonoPiel.valueOf(partes[8].trim().toUpperCase());
                    } else {
                        Data.TonoPiel[] tonos = Data.TonoPiel.values();
                        piel = tonos[new java.util.Random().nextInt(tonos.length)];
                    }

                    Futbolista f = new Futbolista(nombre, posicion, precio, velocidad, disparo, pase, defensa, atajada, piel);
                    lista.add(f);
                }
            }
        } catch (IOException e) {
            System.err.println("Ha ocurrido un error en la lectura del archivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error de formato: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Ha ocurrido un error.");
        }
        
        return lista;
    }
}