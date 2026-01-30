import java.awt.Graphics;

/**
 * Représente un ennemi avec son état extrinsèque (position, vitesse)
 * Utilise un sprite partagé (état intrinsèque) via le pattern Flyweight
 */
public class Enemy {
    // État extrinsèque (propre à chaque ennemi)
    private double x;
    private final double y;
    private final double velocityX;
    
    // État intrinsèque (partagé via Flyweight)
    private final EnemySprite sprite;
    
    public Enemy(double x, double y, double velocityX, EnemySprite sprite) {
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        this.sprite = sprite;
    }
    
    /**
     * Met à jour la position de l'ennemi
     * Fait revenir l'ennemi à gauche s'il dépasse le bord droit
     */
    public void update(int panelWidth) {
        x += velocityX;
        
        // Si l'ennemi dépasse le bord droit, le ramener à gauche
        if (x > panelWidth) {
            x = -sprite.getWidth();
        }
    }
    
    /**
     * Dessine l'ennemi à sa position actuelle
     */
    public void draw(Graphics g) {
        if (sprite != null && sprite.getImage() != null) {
            g.drawImage(sprite.getImage(), (int) x, (int) y, null);
        }
    }
    
    public double getX() {
        return x;
    }
    
    public double getY() {
        return y;
    }
    
    public EnemySprite getSprite() {
        return sprite;
    }
}
