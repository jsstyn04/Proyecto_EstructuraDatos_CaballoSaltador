import javax.swing.*;
import java.awt.*;

public class TableroGrafico extends JPanel {
    private int[][] datos;
    private Color maderaClara = new Color(233, 201, 153);
    private Color maderaOscura = new Color(145, 97, 60);
    
    public TableroGrafico(int[][] datos) {
        this.datos = datos;
        setPreferredSize(new Dimension(600, 600)); // Un poco más grande para mejor visión
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        
        // Suavizado de bordes para que el caballo y números se vean nítidos
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int size = getWidth() / 8;
        
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                int x = j * size;
                int y = i * size;
                
                // 1. Dibujar el fondo de la casilla
                g2.setColor((i + j) % 2 == 0 ? maderaClara : maderaOscura);
                g2.fillRect(x, y, size, size);
                
                // 2. Dibujar el número del salto en la parte superior de la casilla
                int valor = datos[i + 1][j + 1];
                if (valor > 0) {
                    g2.setFont(new Font("Arial", Font.BOLD, size / 4)); // Tamaño más pequeño
                    g2.setColor(new Color(40, 40, 40)); // Gris casi negro para mejor contraste
                    
                    // Colocar el número en la parte superior izquierda de la casilla
                    String texto = String.valueOf(valor);
                    g2.drawString(texto, x + 5, y + size / 4);
                }
                
                // 3. Dibujar el caballo en el centro de la casilla (excepto en la posición 1 que es negra)
                if (valor == 1) {
                    // En la posición inicial, dibujar el caballo en negro
                    g2.setFont(new Font("Serif", Font.PLAIN, (int)(size * 0.6)));
                    g2.setColor(Color.BLACK);
                    FontMetrics fmHorse = g2.getFontMetrics();
                    int horseX = x + (size - fmHorse.stringWidth("♞")) / 2;
                    int horseY = y + ((size - fmHorse.getHeight()) / 2) + fmHorse.getAscent() + size / 8;
                    g2.drawString("♞", horseX, horseY);
                } else if (valor > 0) {
                    // En las demás posiciones, dibujar el caballo en tono marrón/beige
                    g2.setFont(new Font("Serif", Font.PLAIN, (int)(size * 0.6)));
                    g2.setColor(new Color(160, 130, 100, 180)); // Color beige semi-transparente
                    FontMetrics fmHorse = g2.getFontMetrics();
                    int horseX = x + (size - fmHorse.stringWidth("♞")) / 2;
                    int horseY = y + ((size - fmHorse.getHeight()) / 2) + fmHorse.getAscent() + size / 8;
                    g2.drawString("♞", horseX, horseY);
                }
            }
        }
    }
}