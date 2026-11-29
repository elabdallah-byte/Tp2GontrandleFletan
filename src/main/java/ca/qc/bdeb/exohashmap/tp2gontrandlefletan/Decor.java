package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import java.util.ArrayList;
/**
 * L'arrière-plan d'un niveau : une couleur de fond bleue au hasard
 * et des algues et coraux qui défilent avec la caméra.
 */

public class Decor {
    private static final double LARGEUR_IMAGE = 80;
    private static final double HAUTEUR_IMAGE = 119;

    private static final Image[] IMAGES = {
            new Image("decor1.png"),
            new Image("decor2.png"),
            new Image("decor3.png"),
            new Image("decor4.png"),
            new Image("decor5.png"),
            new Image("decor6.png")
    };

    private Color couleurFond;
    private ArrayList<Image> imagesDecor = new ArrayList<>();
    private ArrayList<Double> positionsX = new ArrayList<>();
    // Le fond et les positions sont choisis une seule fois, à la création du niveau
    public Decor(Niveau niveau) {

        couleurFond = Color.hsb(190 + Math.random() * 80, 0.84, 1.0);

        // On place les images de gauche à droite sur toute la largeur du niveau
        double x = 0;
        while (x < niveau.getLargeur()) {
            int numero = (int) (Math.random() * IMAGES.length);
            imagesDecor.add(IMAGES[numero]);
            positionsX.add(x);


            x = x + LARGEUR_IMAGE + 50 + Math.random() * 50;
        }
    }

    public void draw(GraphicsContext context, Camera camera) {

        context.setFill(couleurFond);
        context.fillRect(0, 0, MainJavaFx.WIDTH, MainJavaFx.HEIGHT);

        double y = MainJavaFx.HEIGHT - HAUTEUR_IMAGE + 10;

        for (int i = 0; i < imagesDecor.size(); i++) {
            // Position à l'écran = position dans le monde - position de la caméra
            double xEcran = camera.calculerEcranX(positionsX.get(i));


            // On dessine seulement les images qui sont visibles à l'écran!!!
            if (xEcran + LARGEUR_IMAGE > 0 && xEcran < MainJavaFx.WIDTH) {
                context.drawImage(imagesDecor.get(i), xEcran, y, LARGEUR_IMAGE, HAUTEUR_IMAGE);
            }
        }
    }
}