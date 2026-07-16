package LOGICA;

import java.awt.Color;
import java.awt.image.BufferedImage;

public class ProcesadorSprites {
    
    // Cambiamos a los colores puros como base de referencia
    private static final int MAGENTA_BASE = new Color(255, 0, 255).getRGB();
    private static final int VERDE_BASE = new Color(0, 255, 0).getRGB();
    private static final int MAGENTA_SOMBRA = new Color(150, 0, 150).getRGB();
    private static final int VERDE_SOMBRA = new Color(0, 150, 0).getRGB();
    
    public static BufferedImage generarSpritePersonalizado(BufferedImage spriteBase, Color colorUniforme, Color colorPiel) {
        int width = spriteBase.getWidth();
        int height = spriteBase.getHeight();
        
        BufferedImage spriteModificado = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        
        int rgbUniforme = colorUniforme.getRGB();
        int rgbUniformeSombra = oscurecerColor(colorUniforme, 0.7f).getRGB();
        
        int rgbPiel = colorPiel.getRGB();
        int rgbPielSombra = oscurecerColor(colorPiel, 0.85f).getRGB();
        
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int pixelActual = spriteBase.getRGB(x, y);
                
                int alpha = (pixelActual >> 24) & 0xff;
                if (alpha == 0) { // Conservar transparencia
                    spriteModificado.setRGB(x, y, pixelActual);
                    continue;
                }
                
                // En lugar de coincidencia exacta (==), usamos nuestra función de similitud con una tolerancia de 40
                if (sonColoresSimilares(pixelActual, MAGENTA_BASE, 40)) {
                    spriteModificado.setRGB(x, y, rgbUniforme);
                } else if (sonColoresSimilares(pixelActual, MAGENTA_SOMBRA, 40)) {
                    spriteModificado.setRGB(x, y, rgbUniformeSombra);
                } else if (sonColoresSimilares(pixelActual, VERDE_BASE, 40)) {
                    spriteModificado.setRGB(x, y, rgbPiel);
                } else if (sonColoresSimilares(pixelActual, VERDE_SOMBRA, 40)) {
                    spriteModificado.setRGB(x, y, rgbPielSombra);
                } else {
                    spriteModificado.setRGB(x, y, pixelActual); 
                }
            }
        }
       return spriteModificado; 
    }
    
    private static Color oscurecerColor(Color base, float factor) {
        int r = Math.max((int)(base.getRed() * factor), 0);
        int g = Math.max((int)(base.getGreen() * factor), 0);
        int b = Math.max((int)(base.getBlue() * factor), 0);
        return new Color(r, g, b);
    }
    
    // NUEVA FUNCIÓN: Compara si dos colores son similares basándose en una tolerancia
    private static boolean sonColoresSimilares(int rgb1, int rgb2, int tolerancia) {
        Color c1 = new Color(rgb1);
        Color c2 = new Color(rgb2);
        
        return Math.abs(c1.getRed() - c2.getRed()) <= tolerancia &&
               Math.abs(c1.getGreen() - c2.getGreen()) <= tolerancia &&
               Math.abs(c1.getBlue() - c2.getBlue()) <= tolerancia;
    }
}