package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;

public class ChampElectrique {
    private static final double K = 900; // constante du champ électrique

    private ChampElectrique() {}

    // Champ total à une position = somme des champs de tous les poissons
    public static Point2D calculer(ArrayList<PoissonEnnemi> poissons, Point2D position) {
        Point2D champTotal = Point2D.ZERO;

        for (PoissonEnnemi poisson : poissons) {
            // Vecteur qui part du poisson et va vers le point
            Point2D vecteur = position.subtract(poisson.getCentre());

            // Distance minimale de 1 px pour éviter de diviser par zéro
            double distance = vecteur.magnitude();
            if (distance < 1) {
                distance = 1;
            }

            // E = k * q / r². La charge est négative : le champ pointe vers le poisson
            double module = K * PoissonEnnemi.CHARGE / (distance * distance);

            champTotal = champTotal.add(vecteur.normalize().multiply(module));
        }
        return champTotal;
    }

    // Débogage : une flèche tous les 50 px, plus l'accélération des sardines
    public static void dessiner(GraphicsContext context, Camera camera, double largeurNiveau,
                                ArrayList<PoissonEnnemi> poissons, ArrayList<Projectile> projectiles) {
        for (double x = 0; x < largeurNiveau; x += 50) {
            for (double y = 0; y < MainJavaFx.HEIGHT; y += 50) {
                double xEcran = camera.calculerEcranX(x);

                // Seulement les points visibles
                if (xEcran >= 0 && xEcran <= MainJavaFx.WIDTH) {
                    Point2D champ = calculer(poissons, new Point2D(x, y));
                    UtilitairesDessins.dessinerVecteurForce(new Point2D(xEcran, y), champ, context);
                }
            }
        }

        for (Projectile projectile : projectiles) {
            projectile.drawAcceleration(context, camera);
        }
    }
}