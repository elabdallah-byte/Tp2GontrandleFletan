package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import java.util.ArrayList;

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

    public Decor(Niveau niveau) {

        couleurFond = Color.hsb(190 + Math.random() * 80, 0.84, 1.0);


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
            double xEcran = camera.calculerEcranX(positionsX.get(i));


            if (xEcran + LARGEUR_IMAGE > 0 && xEcran < MainJavaFx.WIDTH) {
                context.drawImage(imagesDecor.get(i), xEcran, y, LARGEUR_IMAGE, HAUTEUR_IMAGE);
            }
        }
    }
}