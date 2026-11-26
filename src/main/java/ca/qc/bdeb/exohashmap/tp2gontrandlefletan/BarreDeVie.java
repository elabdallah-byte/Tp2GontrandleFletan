package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class BarreDeVie {

    private static final double LARGEUR_MAX = 150.0;
    private static final double HAUTEUR = 20.0;

    private int viesMax = 4;
    private int viesActuelles = 4;

    public BarreDeVie(int viesInitiales) {
        this.viesMax = viesInitiales;
        this.viesActuelles = viesInitiales;
    }

    public void setViesActuelles(int vies) {
        this.viesActuelles = vies;
    }

    public void dessiner(GraphicsContext gc, double x, double y, Image imageProjectileActuel,
                         int nbPoissons, int nbProjectiles, double xGontrand, double largeurNiveau) {

        // 1. Calcul proportionnel de la barre de vie
        double largeurActuelle = ((double) viesActuelles / viesMax) * LARGEUR_MAX;

        // Remplissage blanc de la barre selon les vies restantes
        gc.setFill(Color.WHITE);
        gc.fillRect(x, y, largeurActuelle, HAUTEUR);

        // Contour noir fixe de la barre
        gc.setStroke(Color.BLACK);
        gc.strokeRect(x, y, LARGEUR_MAX, HAUTEUR);

        // 2. Affichage de l'image du projectile actuel à côté de la barre
        if (imageProjectileActuel != null) {
            gc.drawImage(imageProjectileActuel, x + LARGEUR_MAX + 10, y - 5, 30, 30);
        }

        // 3. Calcul du pourcentage de progression de Gontrand dans le niveau
        double pourcentage = 0.0;
        if (largeurNiveau > 0) {
            pourcentage = (xGontrand / largeurNiveau) * 100.0;
        }

        // 4. Affichage des textes demandés sous la barre
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));

        double decalageY = y + HAUTEUR + 22.0; // Espace sous la barre

        gc.fillText("NB Poissons: " + nbPoissons, x, decalageY);
        gc.fillText("NB Projectiles: " + nbProjectiles, x, decalageY + 20.0);
        gc.fillText("Position Gontrand: " + String.format("%.2f", pourcentage) + "%", x, decalageY + 40.0);
    }
}