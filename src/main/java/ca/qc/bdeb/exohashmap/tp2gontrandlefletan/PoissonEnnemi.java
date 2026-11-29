package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.image.Image;

public class PoissonEnnemi extends ObjetDuJeu {
    // Charge électrique (en coulombs)
    public static final double CHARGE = -900;

    private static final Image[] IMAGES = {
            new Image("poisson1.png"),
            new Image("poisson2.png"),
            new Image("poisson3.png"),
            new Image("poisson4.png"),
            new Image("poisson5.png")
    };

    public PoissonEnnemi(double x, int niveau) {

        super(Point2D.ZERO, Point2D.ZERO, IMAGES[0]);


        int numeroImage = (int) (Math.random() * IMAGES.length);
        img = IMAGES[numeroImage];


        double hauteur = 50 + Math.random() * 70;
        double largeur = hauteur * 120 / 104;
        taille = new Point2D(largeur, hauteur);


        double y = MainJavaFx.HEIGHT / 5 + Math.random() * MainJavaFx.HEIGHT * 3 / 5;
        position = new Point2D(x, y);


        double vx = -(100 * Math.pow(niveau, 0.33) + 200);


        double vy = Math.random() * 100;
        if (Math.random() < 0.5) {
            vy = -vy;
        }
        velocite = new Point2D(vx, vy);


        acceleration = new Point2D(-500, 0);
    }
}
