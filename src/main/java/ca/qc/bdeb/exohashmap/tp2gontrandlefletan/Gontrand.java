package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
// Le personnage contrôlé par le joueur. Il se déplace avec les flèches du clavier,
// perd des vies quand il touche un poisson ennemi et clignote pendant 2 secondes
// (invisible) après chaque collision.
public class Gontrand extends ObjetDuJeu {
    public static final int VIES_MAX = 4;

    private static final double ACCELERATION = 1000;
    private static final double FREINAGE = 500;
    private static final double VITESSE_MAX = 300;
    private static final double DUREE_INVINCIBLE = 2;
    private static final double DUREE_CLIGNOTEMENT = 0.25;

    private static final Image IMG_NORMAL = new Image("gontrand.png");
    private static final Image IMG_AVANT = new Image("gontrand-avant.png");
    private static final Image IMG_OUTCH = new Image("gontrand-outch.png");

    private int vies = VIES_MAX;

    private double tempsInvincible = DUREE_INVINCIBLE;

    public Gontrand(Point2D position) {
        super(position, new Point2D(102, 90), IMG_NORMAL);
    }

    @Override
    public void update(double deltaTemps) {
        // Le temp d'invisibilité avance seulement tant qu'il n'est pas terminé
        if (estInvincible()) {
            tempsInvincible += deltaTemps;
            // Choix de l'image
            if (estInvincible()) {
                img = IMG_OUTCH;
            } else if (velocite.getX() > 0) {
                img = IMG_AVANT;
            } else {
                img = IMG_NORMAL;
            }
        }
        // Controleurs
        boolean gauche = Input.isKeyPressed(KeyCode.LEFT);
        boolean droite = Input.isKeyPressed(KeyCode.RIGHT);
        boolean haut = Input.isKeyPressed(KeyCode.UP);
        boolean bas = Input.isKeyPressed(KeyCode.DOWN);

        Point2D vitesseAvant = velocite;

        // Les flèches changent l'accéleration (et non la vitesse)
        acceleration = new Point2D(
                calculerAccelerationAxe(gauche, droite, vitesseAvant.getX()),
                calculerAccelerationAxe(haut, bas, vitesseAvant.getY()));
        // Relation vitesse x accéleration
        updatePhysique(deltaTemps);

        velocite = new Point2D(
                corrigerVitesse(vitesseAvant.getX(), velocite.getX(), gauche || droite),
                corrigerVitesse(vitesseAvant.getY(), velocite.getY(), haut || bas));
    }

// Un axe à la fois : touche négative (gauche/haut), touche positive (droite/bas)
    private double calculerAccelerationAxe(boolean negatif, boolean positif, double vitesse) {
        if (negatif && !positif) {
            return -ACCELERATION;
        }
        if (positif && !negatif) {
            return ACCELERATION;
        }

        if (vitesse > 0) {
            return -FREINAGE;
        }
        if (vitesse < 0) {
            return FREINAGE;
        }
        return 0;
    }
// Si aucune touche n'est appuyée et que la vitesse change de signe, on s'arrête pile à 0
    private double corrigerVitesse(double avant, double apres, boolean toucheAppuyee) {
        if (!toucheAppuyee && avant * apres <= 0) {
            return 0;
        }
        return Math.clamp(apres, -VITESSE_MAX, VITESSE_MAX);
    }

// Gontrand reste dans le niveau et ne recule pas plus loin que la caméra
    public void limiterPosition(double minX, double maxX, double maxY) {
        double x = Math.clamp(position.getX(), minX, maxX - taille.getX());
        double y = Math.clamp(position.getY(), 0, maxY - taille.getY());
        position = new Point2D(x, y);
    }

    public void perdreVie() {
        vies--;
        tempsInvincible = 0;
    }

    public boolean estInvincible() {
        return tempsInvincible < DUREE_INVINCIBLE;
    }

    public void replacerAuDebut() {
        position = new Point2D(0, (MainJavaFx.HEIGHT - taille.getY()) / 2);
        velocite = Point2D.ZERO;
        acceleration = Point2D.ZERO;
    }

    @Override
    public void draw(GraphicsContext context, Camera camera) {
        // Quand il est invincible, il clignote : 0.25 s visible, 0.25 s invisible
        int periode = (int) (tempsInvincible / DUREE_CLIGNOTEMENT);
        if (estInvincible() && periode % 2 == 1) {
            return;
        }
        super.draw(context, camera);
    }

    public int getVies() {
        return vies;
    }

    public void restaurerVies() {
        vies = VIES_MAX;
    }
}