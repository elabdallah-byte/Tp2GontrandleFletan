package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.image.Image;

public class Hippocampe extends Projectile {
    public static final Image IMAGE = new Image("hippocampe.png");

    private final double amplitude;
    private final double periode;
    private final double yInitial;
    private double temps = 0; // temps depuis le lancement

    public Hippocampe(Point2D centre) {
        super(centre, 20, 36, IMAGE);
        velocite = new Point2D(500, 0);

        // Amplitude entre 30 et 60, signe + ou - au hasard
        double amplitudeHasard = 30 + Math.random() * 30;
        if (Math.random() < 0.5) {
            amplitudeHasard = -amplitudeHasard;
        }
        amplitude = amplitudeHasard;

        periode = 1 + Math.random() * 2; // entre 1 et 3 secondes
        yInitial = position.getY();      // hauteur de départ
    }

    @Override
    public void update(double deltaTemps) {
        temps += deltaTemps;

        double x = position.getX() + velocite.getX() * deltaTemps;  // avance normalement
        double y = amplitude * Math.sin(2 * Math.PI * temps / periode) + yInitial;  // oscille autour de la hauteur de départ

        position = new Point2D(x, y);
    }
}