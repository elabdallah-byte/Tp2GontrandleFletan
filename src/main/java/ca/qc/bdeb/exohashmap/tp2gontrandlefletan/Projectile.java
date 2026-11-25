package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;

import java.util.ArrayList;

public class Projectile extends ObjetDuJeu {
    public static final int Etoile = 0;
    public static final int HIPPOCAMPES  = 1;
    public static final int SARDINES  = 2;

    public Projectile(Point2D centre, double largeur, double hauteur, Image image) {
        super(
                new Point2D(centre.getX() - largeur / 2.0, centre.getY() - hauteur / 2.0),
                new Point2D(largeur, hauteur),
                image
        );
    }

}
