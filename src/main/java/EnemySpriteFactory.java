import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Factory Flyweight: Gère la création et le partage des sprites
 * Garantit qu'une seule instance de chaque sprite existe en mémoire
 */
public class EnemySpriteFactory {
    private static final Map<String, EnemySprite> sprites = new HashMap<>();
    
    /**
     * Retourne le sprite correspondant au type donné.
     * Si le sprite n'existe pas encore, il est créé et mis en cache.
     * 
     * @param type Le type d'ennemi (alien, robot, zombie)
     * @return Le sprite partagé correspondant
     */
    public static EnemySprite getSprite(String type) {
        EnemySprite sprite = sprites.get(type);
        
        if (sprite == null) {
            try {
                sprite = new EnemySprite(type);
                sprites.put(type, sprite);
            } catch (IOException e) {
                System.err.println("Erreur lors du chargement du sprite: " + type);
                System.err.println("Détails: " + e.getMessage());
            }
        }
        
        return sprite;
    }
    
    /**
     * Retourne le nombre de sprites différents créés
     */
    public static int getSpriteCount() {
        return sprites.size();
    }
    
    /**
     * Affiche les statistiques des sprites créés
     */
    public static void printStats() {
        System.out.println("\n=== Statistiques Factory Flyweight ===");
        System.out.println("Nombre de sprites uniques créés: " + sprites.size());
        for (String type : sprites.keySet()) {
            System.out.println("  - Type: " + type);
        }
        System.out.println("====================================\n");
    }
}
