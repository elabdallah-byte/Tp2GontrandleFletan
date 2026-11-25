package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Partie {
    private double largeur;
    private double hauteur;

    public Partie(double largeur, double hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    public void update(double deltaTemps) {

    }

    public void draw(GraphicsContext context) {

        context.setFill(Color.web("#2A7FFF"));
        context.fillRect(0, 0, largeur, hauteur);
    }
}
