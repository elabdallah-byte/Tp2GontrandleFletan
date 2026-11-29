package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Debug {
    private Debug() {}

    // Ligne jaune à 20 % de l'écran et infos sous la barre de vie
    public static void dessiner(GraphicsContext context, int nbPoissons, int nbProjectiles,
                                Point2D positionGontrand) {
        double xLigne = MainJavaFx.WIDTH / 5;
        context.setStroke(Color.YELLOW);
        context.setLineWidth(1);
        context.strokeLine(xLigne, 0, xLigne, MainJavaFx.HEIGHT);

        // Position de Gontrand en pourcentage du niveau parcouru
        double largeurNiveau = Niveau.NB_ECRANS * MainJavaFx.WIDTH;
        double pourcentage = positionGontrand.getX() / largeurNiveau * 100;

        context.setFill(Color.WHITE);
        context.fillText("NB Poissons: " + nbPoissons, 10, 50);
        context.fillText("NB Projectiles: " + nbProjectiles, 10, 62);
        context.fillText("Position Gontrand: " + String.format("%.1f", pourcentage) + "%", 10, 74);
    }
}