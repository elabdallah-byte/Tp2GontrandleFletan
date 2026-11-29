package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.image.Image;

public class Etoile extends Projectile {

    public static final Image IMAGE = new Image("etoile.png");
    public Etoile(Point2D centre) {
        super(centre, 36, 35, IMAGE);
        velocite = new Point2D(800, 0);
    }
}
