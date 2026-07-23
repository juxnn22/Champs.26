package audio;

import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class SelectorMusica {
    private static String[] lista = {"/audio/dai_dai.wav", "/audio/we_are_one.wav"};
    private static SelectorMusica instancia;
    
    private SelectorMusica() {}
    
    public void elegirCancion() {
        int seleccion = (int) (Math.random() * lista.length);
        String cancion = lista[seleccion];
        
        java.net.URL rutaCancion = getClass().getResource(cancion);
        
        if (rutaCancion != null) {
            try {
                javax.sound.sampled.AudioInputStream audioInput = javax.sound.sampled.AudioSystem.getAudioInputStream(rutaCancion);
                javax.sound.sampled.Clip clip = javax.sound.sampled.AudioSystem.getClip();
                clip.open(audioInput);
                
                clip.loop(javax.sound.sampled.Clip.LOOP_CONTINUOUSLY);
            } catch (LineUnavailableException ex) {
                System.err.println("Ha ocurrido un error inesperado durante la reproducciión");
            } catch (IOException ex) {
                System.err.println("Error de lectura.");
            } catch (UnsupportedAudioFileException ex) {
                System.err.println("Error, archivo de audio incompatible");
            }
        }
    }
    
    public static SelectorMusica getInstance() {
        if (SelectorMusica.instancia == null) {
            SelectorMusica.instancia = new SelectorMusica();
            return SelectorMusica.instancia;
        } else {
            return SelectorMusica.instancia;
        }
    }
    
}