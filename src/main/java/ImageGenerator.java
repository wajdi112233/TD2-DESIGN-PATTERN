import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Utilitaire pour créer des images de placeholder pour les tests
 * Exécutez cette classe pour générer alien.png, robot.png et zombie.png
 */
public class ImageGenerator {
    
    public static void main(String[] args) {
        String resourcesPath = "src/main/resources/";
        
        try {
            // Créer le dossier resources s'il n'existe pas
            File resourcesDir = new File(resourcesPath);
            if (!resourcesDir.exists()) {
                resourcesDir.mkdirs();
            }
            
            // Générer les images
            generateAlienImage(resourcesPath + "alien.png");
            generateRobotImage(resourcesPath + "robot.png");
            generateZombieImage(resourcesPath + "zombie.png");
            
            System.out.println("Images générées avec succès dans " + resourcesPath);
            System.out.println("Vous pouvez maintenant exécuter TD_FlyWeight ou TD_Naive");
            
        } catch (IOException e) {
            System.err.println("Erreur lors de la génération des images: " + e.getMessage());
            System.err.println("Veuillez vérifier les permissions d'écriture dans le dossier resources/");
        }
    }
    
    private static void generateAlienImage(String path) throws IOException {
        BufferedImage image = new BufferedImage(48, 48, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        
        // Anti-aliasing
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Corps alien (vert)
        g.setColor(new Color(0, 255, 0));
        g.fillOval(8, 12, 32, 28);
        
        // Tête
        g.fillOval(14, 4, 20, 20);
        
        // Yeux (noirs)
        g.setColor(Color.BLACK);
        g.fillOval(18, 10, 6, 8);
        g.fillOval(30, 10, 6, 8);
        
        // Antennes
        g.setColor(new Color(0, 200, 0));
        g.setStroke(new BasicStroke(2));
        g.drawLine(18, 6, 14, 0);
        g.drawLine(30, 6, 34, 0);
        g.fillOval(12, 0, 4, 4);
        g.fillOval(32, 0, 4, 4);
        
        g.dispose();
        ImageIO.write(image, "PNG", new File(path));
        System.out.println("✓ alien.png créé");
    }
    
    private static void generateRobotImage(String path) throws IOException {
        BufferedImage image = new BufferedImage(48, 48, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Corps robot (gris métallique)
        g.setColor(new Color(150, 150, 150));
        g.fillRoundRect(12, 16, 24, 24, 4, 4);
        
        // Tête
        g.fillRoundRect(16, 8, 16, 12, 4, 4);
        
        // Yeux (rouges)
        g.setColor(Color.RED);
        g.fillRect(20, 12, 3, 4);
        g.fillRect(28, 12, 3, 4);
        
        // Antenne
        g.setColor(new Color(100, 100, 100));
        g.fillRect(23, 4, 2, 4);
        g.fillOval(22, 2, 4, 4);
        
        // Détails métalliques
        g.setColor(new Color(180, 180, 180));
        g.fillRect(18, 22, 12, 2);
        g.fillRect(18, 28, 12, 2);
        
        g.dispose();
        ImageIO.write(image, "PNG", new File(path));
        System.out.println("✓ robot.png créé");
    }
    
    private static void generateZombieImage(String path) throws IOException {
        BufferedImage image = new BufferedImage(48, 48, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Corps zombie (vert pâle)
        g.setColor(new Color(150, 200, 100));
        g.fillOval(10, 18, 28, 24);
        
        // Tête
        g.fillOval(14, 6, 20, 20);
        
        // Yeux (blancs avec pupilles)
        g.setColor(Color.WHITE);
        g.fillOval(18, 12, 6, 6);
        g.fillOval(28, 12, 6, 6);
        
        g.setColor(Color.BLACK);
        g.fillOval(20, 14, 2, 2);
        g.fillOval(30, 14, 2, 2);
        
        // Bouche (grimace)
        g.setColor(new Color(100, 150, 50));
        g.setStroke(new BasicStroke(2));
        g.drawArc(20, 18, 8, 4, 0, -180);
        
        // Cheveux en désordre
        g.setColor(new Color(80, 60, 40));
        g.fillRect(16, 8, 3, 4);
        g.fillRect(21, 6, 3, 4);
        g.fillRect(29, 8, 3, 4);
        
        g.dispose();
        ImageIO.write(image, "PNG", new File(path));
        System.out.println("✓ zombie.png créé");
    }
}
