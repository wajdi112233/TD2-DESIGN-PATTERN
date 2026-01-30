import java.awt.*;
import java.util.List;
import javax.swing.*;

/**
 * Panel pour la version naïve
 */
public class GamePanelNaive extends JPanel {
    private final List<EnemyNaive> enemies;
    
    public GamePanelNaive(List<EnemyNaive> enemies) {
        this.enemies = enemies;
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(800, 600));
    }
    
    public void updatePositions() {
        for (EnemyNaive enemy : enemies) {
            enemy.update(getWidth());
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        for (EnemyNaive enemy : enemies) {
            enemy.draw(g);
        }
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Ennemis (version naïve): " + enemies.size(), 10, 20);
    }
}
