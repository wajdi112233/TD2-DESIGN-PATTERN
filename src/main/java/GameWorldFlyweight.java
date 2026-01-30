import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Gère le monde du jeu et génère les ennemis avec des positions aléatoires
 * Utilise le pattern Flyweight pour partager les sprites
 */
public class GameWorldFlyweight {
    private final List<Enemy> enemies;
    private static final String[] ENEMY_TYPES = {"alien", "robot", "zombie"};
    private static final int PANEL_WIDTH = 800;
    private static final int PANEL_HEIGHT = 600;
    
    public GameWorldFlyweight() {
        this.enemies = new ArrayList<>();
    }
    
    /**
     * Génère un nombre spécifié d'ennemis avec des positions aléatoires
     * 
     * @param count Nombre d'ennemis à générer
     */
    public void generateEnemies(int count) {
        Random random = new Random();
        
        System.out.println("Génération de " + count + " ennemis...");
        
        for (int i = 0; i < count; i++) {
            // Sélection aléatoire du type d'ennemi
            String type = ENEMY_TYPES[random.nextInt(ENEMY_TYPES.length)];
            
            // Récupération du sprite partagé via la Factory Flyweight
            EnemySprite sprite = EnemySpriteFactory.getSprite(type);
            
            if (sprite != null) {
                // Génération de position aléatoire dans les limites du panel
                // S'assurer que l'ennemi est entièrement visible
                int maxX = Math.max(1, PANEL_WIDTH - sprite.getWidth());
                int maxY = Math.max(1, PANEL_HEIGHT - sprite.getHeight());
                
                double x = random.nextInt(maxX);
                double y = random.nextInt(maxY);
                
                // Vitesse aléatoire entre 1 et 3 pixels par frame
                double velocityX = 1 + random.nextDouble() * 2;
                
                Enemy enemy = new Enemy(x, y, velocityX, sprite);
                enemies.add(enemy);
            }
        }
        
        System.out.println("Ennemis générés: " + enemies.size());
    }
    
    public List<Enemy> getEnemies() {
        return enemies;
    }
    
    /**
     * Affiche les statistiques du monde
     */
    public void printStats() {
        System.out.println("\n=== Statistiques GameWorld ===");
        System.out.println("Nombre total d'ennemis: " + enemies.size());
        
        // Compter les ennemis par type
        int alienCount = 0, robotCount = 0, zombieCount = 0;
        for (Enemy enemy : enemies) {
            String type = enemy.getSprite().getType();
            switch (type) {
                case "alien" -> alienCount++;
                case "robot" -> robotCount++;
                case "zombie" -> zombieCount++;
            }
        }
        
        System.out.println("  - Aliens: " + alienCount);
        System.out.println("  - Robots: " + robotCount);
        System.out.println("  - Zombies: " + zombieCount);
        System.out.println("==============================\n");
    }
}
