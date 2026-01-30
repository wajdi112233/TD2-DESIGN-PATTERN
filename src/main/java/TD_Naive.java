import javax.swing.*;

/**
 * Version naïve SANS pattern Flyweight (pour comparaison)
 * Chaque ennemi possède sa propre copie de l'image
 */
public class TD_Naive {
    
    public static void main(String[] args) {
        System.out.println("=== Jeu SANS pattern Flyweight (version naïve) ===\n");
        
        // Mesure de la mémoire AVANT la génération
        Runtime runtime = Runtime.getRuntime();
        runtime.gc();
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Mémoire utilisée AVANT génération: " + 
                         formatBytes(memoryBefore));
        
        // Création du monde et génération des ennemis
        GameWorldNaive world = new GameWorldNaive();
        world.generateEnemies(50);
        
        // Mesure de la mémoire APRÈS la génération
        runtime.gc();
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Mémoire utilisée APRÈS génération: " + 
                         formatBytes(memoryAfter));
        
        long memoryUsed = memoryAfter - memoryBefore;
        System.out.println("Mémoire utilisée pour les ennemis: " + 
                         formatBytes(memoryUsed));
        System.out.println("\nATTENTION: Chaque ennemi possède sa propre copie de l'image!\n");
        
        // Création de l'interface graphique
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Jeu Naïve (sans Flyweight)");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            
            GamePanelNaive panel = new GamePanelNaive(world.getEnemies());
            frame.add(panel);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            
            Timer timer = new Timer(30, e -> {
                panel.updatePositions();
                panel.repaint();
            });
            timer.start();
        });
    }
    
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
