package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.ArrayList;

public class Sardines extends Projectile {
    public static final Image IMAGE = new Image("sardines.png");

    private static final double CHARGE = 900;
    private static final double MASSE = 1;
    private static final double VITESSE_MAX = 400;

    public Sardines(Point2D centre) {
        super(centre, 35, 29, IMAGE); // vitesse de départ = 0
    }

    @Override
    public void update(double deltaTemps, ArrayList<PoissonEnnemi> poissons) {
        // 1. Champ électrique au centre de la boîte
        Point2D champ = ChampElectrique.calculer(poissons, getCentre());

        // 2. F = E * q, puis a = F / m
        acceleration = champ.multiply(CHARGE / MASSE);

        // 3. Vitesse, limitée à 400 px/s
        velocite = velocite.add(acceleration.multiply(deltaTemps));
        if (velocite.magnitude() > VITESSE_MAX) {
            velocite = velocite.normalize().multiply(VITESSE_MAX);
        }

        // 4. Position
        position = position.add(velocite.multiply(deltaTemps));

        // Rebondit sur le haut et le bas de l'écran
        double y = position.getY();
        if (y < 0) {
            y = 0;
            velocite = new Point2D(velocite.getX(), -velocite.getY());
        }
        if (y + taille.getY() > MainJavaFx.HEIGHT) {
            y = MainJavaFx.HEIGHT - taille.getY();
            velocite = new Point2D(velocite.getX(), -velocite.getY());
        }
        position = new Point2D(position.getX(), y);
    }

    // Débogage : dessine l'accélération de la boîte
    @Override
    public void drawAcceleration(GraphicsContext context, Camera camera) {
        Point2D centre = getCentre();
        Point2D centreEcran = new Point2D(camera.calculerEcranX(centre.getX()), centre.getY());
        UtilitairesDessins.dessinerVecteurForce(centreEcran, acceleration, context);
    }
}