import javax.swing.*;

/**
 * Classe principale avec le pattern Flyweight
 * Affiche la mémoire utilisée avant et après la génération des ennemis
 */
public class TD_FlyWeight {
    
    public static void main(String[] args) {
        System.out.println("=== Jeu avec pattern Flyweight ===\n");
        
        // Mesure de la mémoire AVANT la génération
        Runtime runtime = Runtime.getRuntime();
        runtime.gc(); // Forcer le garbage collector
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Mémoire utilisée AVANT génération: " + 
                         formatBytes(memoryBefore));
        
        // Création du monde et génération des ennemis
        GameWorldFlyweight world = new GameWorldFlyweight();
        world.generateEnemies(50);
        
        // Mesure de la mémoire APRÈS la génération
        runtime.gc(); // Forcer le garbage collector
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Mémoire utilisée APRÈS génération: " + 
                         formatBytes(memoryAfter));
        
        long memoryUsed = memoryAfter - memoryBefore;
        System.out.println("Mémoire utilisée pour les ennemis: " + 
                         formatBytes(memoryUsed));
        
        // Affichage des statistiques
        world.printStats();
        EnemySpriteFactory.printStats();
        
        // Création de l'interface graphique
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Jeu Flyweight");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            
            GamePanel panel = new GamePanel(world.getEnemies());
            frame.add(panel);
            frame.setLocationRelativeTo(null); // Centrer la fenêtre
            frame.setVisible(true);
            
            // Timer pour l'animation (30ms = ~33 FPS)
            Timer timer = new Timer(30, e -> {
                panel.updatePositions();
                panel.repaint();
            });
            timer.start();
        });
    }
    
    /**
     * Formate un nombre d'octets en une chaîne lisible
     */
    private static String formatBytes(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        } else if (bytes < 1024 * 1024) {
            return String.format("%.2f KB", bytes / 1024.0);
        } else {
            return String.format("%.2f MB", bytes / (1024.0 * 1024.0));
        }
    }
}
