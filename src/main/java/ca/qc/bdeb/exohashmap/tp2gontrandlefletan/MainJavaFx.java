package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainJavaFx extends Application {
    public static final double WIDTH = 900;
    public static final double HEIGHT = 520;

    private Stage stage;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        this.stage.setTitle("Gontrand le Flétan");
        this.stage.setResizable(false);
        this.stage.getIcons().add(new Image("gontrand.png"));

        this.stage.setScene(sceneJeu());
        this.stage.show();
    }

    private Scene sceneJeu() {
        var root = new Pane();
        var scene = new Scene(root, WIDTH, HEIGHT);

        var canvas = new Canvas(WIDTH, HEIGHT);
        root.getChildren().add(canvas);
        var context = canvas.getGraphicsContext2D();

        Partie partie = new Partie(WIDTH, HEIGHT);

        var timer = new AnimationTimer() {
            private long dernierTemps = System.nanoTime();

            @Override
            public void handle(long temps) {
                double deltaTemps = (temps - dernierTemps) * 1e-9;

                partie.update(deltaTemps);
                partie.draw(context);

                dernierTemps = temps;
            }
        };
        timer.start();

        scene.setOnKeyPressed((e) -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                timer.stop();
                Platform.exit();
            } else {
                Input.setKeyPressed(e.getCode(), true);
            }
        });

        scene.setOnKeyReleased((e) -> {
            Input.setKeyPressed(e.getCode(), false);
        });

        return scene;
    }
}
