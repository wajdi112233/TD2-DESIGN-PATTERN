import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

/**
 * Flyweight: État intrinsèque partagé (type, image, dimensions)
 * Cette classe représente les données partagées entre tous les ennemis du même type
 */
public class EnemySprite {
    private final String type;
    private final BufferedImage image;
    private final int width;
    private final int height;

    public EnemySprite(String type) throws IOException {
        this.type = type;
        
        // Chargement de l'image depuis les ressources
        String imagePath = "/" + type + ".png";
        InputStream imageStream = getClass().getResourceAsStream(imagePath);
        
        if (imageStream == null) {
            throw new IOException("Image non trouvée: " + imagePath);
        }
        
        this.image = ImageIO.read(imageStream);
        this.width = image.getWidth();
        this.height = image.getHeight();
        
        System.out.println("Sprite créé pour le type: " + type + 
                         " (dimensions: " + width + "x" + height + ")");
    }

    public String getType() {
        return type;
    }

    public BufferedImage getImage() {
        return image;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
