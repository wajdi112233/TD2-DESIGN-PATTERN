import java.awt.*;
import java.util.List;
import javax.swing.*;

/**
 * Panel de jeu qui affiche et anime les ennemis
 */
public class GamePanel extends JPanel {
    private final List<Enemy> enemies;
    
    public GamePanel(List<Enemy> enemies) {
        this.enemies = enemies;
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(800, 600));
    }
    
    /**
     * Met à jour les positions de tous les ennemis
     */
    public void updatePositions() {
        for (Enemy enemy : enemies) {
            enemy.update(getWidth());
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Dessiner tous les ennemis
        for (Enemy enemy : enemies) {
            enemy.draw(g);
        }
        
        // Afficher le nombre d'ennemis et de sprites
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Ennemis: " + enemies.size(), 10, 20);
        g.drawString("Sprites uniques: " + EnemySpriteFactory.getSpriteCount(), 10, 40);
    }
}
