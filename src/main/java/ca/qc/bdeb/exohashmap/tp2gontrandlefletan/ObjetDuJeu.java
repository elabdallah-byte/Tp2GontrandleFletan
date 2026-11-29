package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

// Parent de tout ce qui existe dans le monde du jeu (Gontrand, poissons, projectiles, baril).

public abstract class ObjetDuJeu {
    protected Point2D position;                   // coin haut-gauche, en px
    protected Point2D velocite = Point2D.ZERO;    // px/s
    protected Point2D acceleration = Point2D.ZERO; // px/s²
    protected Point2D taille;                     // largeur (x) et hauteur (y), en px
    protected Image img;

    protected ObjetDuJeu(Point2D position, Point2D taille, Image img) {
        this.position = position;
        this.taille = taille;
        this.img = img;
    }

    // la vitesse change selon l'accélération,
    // puis la position change selon la vitesse
    protected void updatePhysique(double deltaTemps) {
        velocite = velocite.add(acceleration.multiply(deltaTemps));
        position = position.add(velocite.multiply(deltaTemps));
    }

    // Par défaut, un objet subit seulement la physique.
    // Les classes filles peuvent la redéfinir pour ajouter leur propre logique.
    public void update(double deltaTemps) {
        updatePhysique(deltaTemps);
    }

    // Dessine l'image à sa position à l'écran (position dans le monde - position de la caméra)
    public void draw(GraphicsContext context, Camera camera) {
        context.drawImage(img, camera.calculerEcranX(position.getX()), position.getY(),
                taille.getX(), taille.getY());
    }

    // Mode débogage : contour jaune du rectangle de collision
    public void drawDebug(GraphicsContext context, Camera camera) {
        context.setStroke(Color.YELLOW);
        context.strokeRect(camera.calculerEcranX(position.getX()), position.getY(),
                taille.getX(), taille.getY());
    }

    // Les côtés du rectangle de l'objet
    public double getHaut()   { return position.getY(); }
    public double getBas()    { return position.getY() + taille.getY(); }
    public double getGauche() { return position.getX(); }
    public double getDroite() { return position.getX() + taille.getX(); }
    public Point2D getCentre() { return position.add(taille.multiply(0.5)); }
    public Point2D getPosition() { return position; }
    public Point2D getTaille() { return taille; }

    // Vrai si les rectangles des deux objets se touchent.
    // Il n'y a PAS de collision si l'un est complètement à gauche, à droite,
    // en haut ou en bas de l'autre : on inverse ce résultat avec le "!".
    public boolean estUneCollision(ObjetDuJeu autre) {
        return !(getDroite() < autre.getGauche()
                || autre.getDroite() < getGauche()
                || getBas() < autre.getHaut()
                || autre.getBas() < getHaut());
    }
}