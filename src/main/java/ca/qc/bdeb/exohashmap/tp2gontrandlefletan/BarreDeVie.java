package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class BarreDeVie {
    private static final double X = 10;
    private static final double Y = 10;
    private static final double LARGEUR = 150;
    private static final double HAUTEUR = 20;

    public static void dessiner(GraphicsContext context, int vies, int viesMax, Image imageProjectile) {
        // Remplie selon les vies (4/4 = 150px, 2/4 = 75px)
        double largeurRemplie = LARGEUR * vies / viesMax;
        context.setFill(Color.WHITE);
        context.fillRect(X, Y, largeurRemplie, HAUTEUR);
        // Contour de la barre complète
        context.setStroke(Color.WHITE);
        context.strokeRect(X, Y, LARGEUR, HAUTEUR);
        // Projectile actuel à droite de la barre
        context.drawImage(imageProjectile, X + LARGEUR + 10, 3);
    }
}