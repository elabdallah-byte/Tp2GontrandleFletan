package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.ArrayList;

public abstract class Projectile extends ObjetDuJeu {
    public static final int ETOILE = 0;
    public static final int HIPPOCAMPES = 1;
    public static final int SARDINES = 2;

    public Projectile(Point2D centre, double largeur, double hauteur, Image image) {
        super(
                new Point2D(centre.getX() - largeur / 2.0, centre.getY() - hauteur / 2.0),
                new Point2D(largeur, hauteur),
                image
        );
    }

    // Par défaut, un projectile ignore les poissons. Sardines redéfinit cette méthode.
    public void update(double deltaTemps, ArrayList<PoissonEnnemi> poissons) {
        update(deltaTemps);
    }

    // Débogage : seulement Sardines dessine son accélération
    public void drawAcceleration(GraphicsContext context, Camera camera) {
    }
}