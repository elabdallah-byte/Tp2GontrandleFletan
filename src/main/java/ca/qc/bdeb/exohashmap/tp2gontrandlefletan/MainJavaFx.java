package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

//Abdallah El Gherbi et Yaacoub
public class MainJavaFx extends Application {

    public static final double WIDTH = 900;
    public static final double HEIGHT = 520;

    private Stage stage;

    public static void main(String[] args) {
        launch(args);
    }

    // Configure la fenêtre, puis affiche l'écran d'accueil
    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        this.stage.setTitle("Gontrand le Flétan");
        this.stage.setResizable(false);
        this.stage.getIcons().add(new Image("gontrand.png"));

        afficherAccueil();
        this.stage.show();
    }

    // Les trois méthodes suivantes changent de scène.
    // À chaque changement, on vide le clavier pour qu'une touche restée
    // enfoncée dans une autre scène ne soit pas prise en compte.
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

    // Écran d'accueil : le logo avec les boutons Jouer! et Infos par-dessus.
    // Escape ferme le programme.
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
        // Descend les boutons pour qu'ils soient en bas du logo
        boutons.setTranslateY(120);


        StackPane root = new StackPane(logo, boutons);
        root.setStyle("-fx-background-color: #2A7FFF;");

        Scene scene = new Scene(root, WIDTH, HEIGHT);
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                Platform.exit();
            }
        });
        return scene;
    }

    // Écran Infos : titre, poisson au hasard, noms de l'équipe, texte et bouton Retour.
    // Escape retourne à l'accueil.
    private Scene creerSceneInfos() {
        Label titre = new Label("Gontrand le Flétan");
        titre.setFont(Font.font(36));

        // Un des 5 poissons ennemis, différent à chaque affichage
        int numero = 1 + (int) (Math.random() * 5);
        ImageView poisson = new ImageView(new Image("poisson" + numero + ".png"));
        poisson.setFitHeight(110);
        poisson.setPreserveRatio(true);

        // Noms des membres de l'équipe
        Label membre1 = new Label("Par Lahiouel Yaacoub");
        Label membre2 = new Label("El Gherbi, Abdallah");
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

    // Scène de jeu : un seul canvas qui occupe toute la fenêtre.
    // Une nouvelle Partie est créée à chaque appel, donc chaque clic sur Jouer!
    // commence une nouvelle partie.
    private Scene creerSceneJeu() {
        Pane root = new Pane();
        Scene scene = new Scene(root, WIDTH, HEIGHT);

        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        root.getChildren().add(canvas);
        GraphicsContext context = canvas.getGraphicsContext2D();

        Partie partie = new Partie();

        // Le timer est appelé à chaque image : il met à jour la partie puis la dessine
        AnimationTimer timer = new AnimationTimer() {
            private long dernierTemps = System.nanoTime();

            @Override
            public void handle(long temps) {
                // Temps écoulé depuis la dernière image, converti de nanosecondes en secondes
                double deltaTemps = (temps - dernierTemps) * 1e-9;
                dernierTemps = temps;

                partie.update(deltaTemps);
                partie.draw(context);

                // Quand FIN DE PARTIE a été affiché assez longtemps, retour à l'accueil
                if (partie.estTerminee()) {
                    stop();
                    afficherAccueil();
                }
            }
        };
        timer.start();

        // Escape arrête le timer et retourne à l'accueil (sans fermer le programme).
        // Les autres touches sont enregistrées dans Input.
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