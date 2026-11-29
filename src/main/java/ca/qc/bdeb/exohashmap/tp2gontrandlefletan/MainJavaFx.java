package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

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

        afficherAccueil();
        this.stage.show();
    }


    private void afficherAccueil() {
        Input.reinitialiser();
        stage.setScene(creerSceneAccueil());
    }

    private void afficherInfos() {
        Input.reinitialiser();
        stage.setScene(creerSceneInfos());
    }

    private void afficherJeu() {
        Input.reinitialiser();
        stage.setScene(creerSceneJeu());
    }

    private Scene creerSceneAccueil() {
        ImageView logo = new ImageView(new Image("logo.png"));
        logo.setFitHeight(HEIGHT);
        logo.setPreserveRatio(true);

        Button boutonJouer = new Button("Jouer!");
        Button boutonInfos = new Button("Infos");
        boutonJouer.setOnAction(e -> afficherJeu());
        boutonInfos.setOnAction(e -> afficherInfos());

        HBox boutons = new HBox(10, boutonJouer, boutonInfos);
        boutons.setAlignment(Pos.CENTER);

        // Le logo est au fond, les boutons sont par-dessus, en bas au centre
        StackPane root = new StackPane(logo, boutons);
        StackPane.setAlignment(boutons, Pos.BOTTOM_CENTER);
        StackPane.setMargin(boutons, new Insets(0, 0, 15, 0));
        root.setStyle("-fx-background-color: #2A7FFF;");

        Scene scene = new Scene(root, WIDTH, HEIGHT);
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                Platform.exit(); // seul l'accueil ferme le programme
            }
        });
        return scene;
    }

    private Scene creerSceneInfos() {
        Label titre = new Label("Gontrand le Flétan");
        titre.setFont(Font.font(36));


        int numero = 1 + (int) (Math.random() * 5);
        ImageView poisson = new ImageView(new Image("poisson" + numero + ".png"));
        poisson.setFitHeight(110);
        poisson.setPreserveRatio(true);

        // TODO : remplace par vos vrais noms
        Label membre1 = new Label("Par Prénom1 Nom1");
        Label membre2 = new Label("et Prénom2 Nom2");
        membre1.setFont(Font.font(22));
        membre2.setFont(Font.font(22));

        Label texte = new Label("Travail remis à Nicolas Hurtubise et Raouf Babari. "
                + "Graphismes adaptés de https://game-icons.net/ et de https://openclipart.org/. "
                + "Développé dans le cadre du cours 420-SF3-RE - Développement d'applications "
                + "dans un environnement graphique, au Collège de Bois-de-Boulogne.");
        texte.setWrapText(true);
        texte.setMaxWidth(600);

        Button boutonRetour = new Button("Retour");
        boutonRetour.setOnAction(e -> afficherAccueil());

        VBox root = new VBox(10, titre, poisson, membre1, membre2, texte, boutonRetour);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #2A7FFF;");

        Scene scene = new Scene(root, WIDTH, HEIGHT);
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                afficherAccueil();
            }
        });
        return scene;
    }

    private Scene creerSceneJeu() {
        Pane root = new Pane();
        Scene scene = new Scene(root, WIDTH, HEIGHT);

        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        root.getChildren().add(canvas);
        GraphicsContext context = canvas.getGraphicsContext2D();


        Partie partie = new Partie();

        AnimationTimer timer = new AnimationTimer() {
            private long dernierTemps = System.nanoTime();

            @Override
            public void handle(long temps) {
                double deltaTemps = (temps - dernierTemps) * 1e-9;
                dernierTemps = temps;

                partie.update(deltaTemps);
                partie.draw(context);


                if (partie.estTerminee()) {
                    stop();
                    afficherAccueil();
                }
            }
        };
        timer.start();

        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                timer.stop();
                afficherAccueil();
            } else {
                Input.setKeyPressed(e.getCode(), true);
            }
        });

        scene.setOnKeyReleased(e -> {
            Input.setKeyPressed(e.getCode(), false);
        });

        return scene;
    }
}