package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.scene.image.Image;

import javafx.geometry.Point2D;

public class Baril extends ObjetDuJeu{
    public static final Image IMAGE = new Image("baril.png");
    private static final double LARGEUR = 40.0;
    private static final double HAUTEUR = 50.0;

    public Baril(Point2D positionInitiale) {
            super(
                    positionInitiale,
                    new Point2D(40.0, 50.0), // La taille sous forme de Point2D (largeur et hauteur)
                    IMAGE
            );
        }    }

