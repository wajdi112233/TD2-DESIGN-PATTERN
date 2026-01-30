import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

/**
 * Version naïve: chaque ennemi possède sa propre copie de l'image
 * Pas de partage de ressources (sans Flyweight)
 */
public class EnemyNaive {
    private double x;
    private double y;
    private double velocityX;
    private BufferedImage image; // Chaque ennemi a sa propre image!
    
    public EnemyNaive(double x, double y, double velocityX, String type) {
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        
        // Chargement de l'image pour CHAQUE ennemi
        try {
            String imagePath = "/" + type + ".png";
            InputStream imageStream = getClass().getResourceAsStream(imagePath);
            if (imageStream != null) {
                this.image = ImageIO.read(imageStream);
            }
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement de l'image: " + type);
        }
    }
    
    public void update(int panelWidth) {
        x += velocityX;
        if (x > panelWidth) {
            x = -image.getWidth();
        }
    }
    
    public void draw(Graphics g) {
        if (image != null) {
            g.drawImage(image, (int) x, (int) y, null);
        }
    }
}
