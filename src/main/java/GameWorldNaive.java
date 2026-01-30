import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Version naïve du GameWorld (sans Flyweight)
 */
public class GameWorldNaive {
    private final List<EnemyNaive> enemies;
    private static final String[] ENEMY_TYPES = {"alien", "robot", "zombie"};
    private static final int PANEL_WIDTH = 800;
    private static final int PANEL_HEIGHT = 600;
    
    public GameWorldNaive() {
        this.enemies = new ArrayList<>();
    }
    
    public void generateEnemies(int count) {
        Random random = new Random();
        
        System.out.println("Génération de " + count + " ennemis (version naïve)...");
        
        for (int i = 0; i < count; i++) {
            String type = ENEMY_TYPES[random.nextInt(ENEMY_TYPES.length)];
            
            double x = random.nextInt(Math.max(1, PANEL_WIDTH - 50));
            double y = random.nextInt(Math.max(1, PANEL_HEIGHT - 50));
            double velocityX = 1 + random.nextDouble() * 2;
            
            // Chaque ennemi charge sa propre image
            EnemyNaive enemy = new EnemyNaive(x, y, velocityX, type);
            enemies.add(enemy);
        }
        
        System.out.println("Ennemis générés (naïve): " + enemies.size());
    }
    
    public List<EnemyNaive> getEnemies() {
        return enemies;
    }
}
