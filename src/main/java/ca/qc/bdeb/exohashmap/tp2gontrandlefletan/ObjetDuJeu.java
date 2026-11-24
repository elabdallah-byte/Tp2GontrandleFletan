package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public abstract class ObjetDuJeu {
    protected Point2D position;
    protected Point2D velocite = Point2D.ZERO;
    protected Point2D acceleration = Point2D.ZERO;
    protected Point2D taille;
    protected Image img;

    protected ObjetDuJeu(Point2D position, Point2D taille, Image img) {
        this.position = position;
        this.taille = taille;
        this.img = img;
    }

    protected void updatePhysique(double deltaTemps) {
        velocite = velocite.add(acceleration.multiply(deltaTemps));
        position = position.add(velocite.multiply(deltaTemps));
    }

    public void update(double deltaTemps) {
        updatePhysique(deltaTemps);
    }

    public void draw(GraphicsContext context, Camera camera) {
        context.drawImage(img, camera.calculerEcranX(position.getX()), position.getY(),
                taille.getX(), taille.getY());
    }

    public void drawDebug(GraphicsContext context, Camera camera) {
        context.setStroke(Color.YELLOW);
        context.strokeRect(camera.calculerEcranX(position.getX()), position.getY(),
                taille.getX(), taille.getY());
    }

    public double getHaut()   { return position.getY(); }
    public double getBas()    { return position.getY() + taille.getY(); }
    public double getGauche() { return position.getX(); }
    public double getDroite() { return position.getX() + taille.getX(); }
    public Point2D getCentre() { return position.add(taille.multiply(0.5)); }
    public Point2D getPosition() { return position; }
    public Point2D getTaille() { return taille; }

    public boolean estUneCollision(ObjetDuJeu autre) {
        return !(getDroite() < autre.getGauche()
                || autre.getDroite() < getGauche()
                || getBas() < autre.getHaut()
                || autre.getBas() < getHaut());
    }
}