package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.image.Image;

// Le baril : il y en a un par niveau. Il oscille de haut en bas.
// Quand Gontrand le touche, il s'ouvre et Gontrand change de projectile.
public class Baril extends ObjetDuJeu {
    private static final Image IMAGE_FERME = new Image("baril.png");
    private static final Image IMAGE_OUVERT = new Image("baril-ouvert.png");
    private static final double PERIODE = 3; // secondes pour une oscillation complète
    private boolean ouvert = false;
    private double temps = 0; // temps depuis le début du niveau

    public Baril(double largeurNiveau) {
        // x au hasard entre 1/5 et 4/5 du niveau
        super(new Point2D(largeurNiveau / 5 + Math.random() * largeurNiveau * 3 / 5, 0),
                new Point2D(70, 83), IMAGE_FERME);
        update(0); // place le y de départ
    }

    // Le temps total est la somme de tous les deltaTemps depuis le début du niveau
    @Override
    public void update(double deltaTemps) {

        // y = (H - h) / 2 * sin(2 * PI * t / periode) + (H - h) / 2
        // (H = hauteur du jeu, h = hauteur du baril)
        temps += deltaTemps;
        double milieu = (MainJavaFx.HEIGHT - taille.getY()) / 2;
        double y = milieu * Math.sin(2 * Math.PI * temps / PERIODE) + milieu;
        position = new Point2D(position.getX(), y); // le x ne change jamais
    }

    // Appelé quand Gontrand touche le baril : il change d'image et ne peut plus servir
    public void ouvrir() {
        ouvert = true;
        img = IMAGE_OUVERT;
    }

    public boolean estOuvert() {
        return ouvert;
    }
}