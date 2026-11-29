package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

import java.util.ArrayList;

public class Partie {
    private static final double DELAI_ENTRE_TIRS = 0.5;

    private Niveau niveau;
    private Decor decor;
    private Camera camera;
    private Gontrand gontrand;
    private Baril baril;
    private GenerateurPoissons generateur;
    private ArrayList<PoissonEnnemi> poissons = new ArrayList<>();
    private ArrayList<Projectile> projectiles = new ArrayList<>();

    private int typeProjectile = Projectile.ETOILE;
    private double tempsDepuisTir = DELAI_ENTRE_TIRS;
    private double tempsDansNiveau = 0;
    private boolean debug = false;
    private boolean champVisible = false;
    private boolean pause = false;
    private boolean partiePerdue = false;
    private double tempsFinPartie = 0;

    public Partie() {
        gontrand = new Gontrand(new Point2D(0, (MainJavaFx.HEIGHT - 90) / 2));
        demarrerNiveau(1);
    }

    public void update(double deltaTemps) {
        gererTouches();

        if (pause) {
            return;
        }
        if (partiePerdue) {
            tempsFinPartie += deltaTemps;
            return;
        }

        tempsDansNiveau += deltaTemps;
        tempsDepuisTir += deltaTemps;

        updateGontrandEtCamera(deltaTemps);
        gererTir();
        updateBaril(deltaTemps);
        updatePoissons(deltaTemps);
        updateProjectiles(deltaTemps);
        verifierCollisions();
        verifierFinDeNiveau();
    }

    // Touches de test : P pause, D débogage, F champ électrique,
    // Q/W/E choix du projectile, R vies, T niveau suivant
    private void gererTouches() {
        if (Input.isKeyJustPressed(KeyCode.P)) {
            pause = !pause;
        }
        if (Input.isKeyJustPressed(KeyCode.D)) {
            debug = !debug;
        }
        if (Input.isKeyJustPressed(KeyCode.F)) {
            champVisible = !champVisible;
        }
        if (Input.isKeyJustPressed(KeyCode.Q)) {
            typeProjectile = Projectile.ETOILE;
        }
        if (Input.isKeyJustPressed(KeyCode.W)) {
            typeProjectile = Projectile.HIPPOCAMPES;
        }
        if (Input.isKeyJustPressed(KeyCode.E)) {
            typeProjectile = Projectile.SARDINES;
        }
        if (Input.isKeyJustPressed(KeyCode.R)) {
            gontrand.restaurerVies();
        }
        if (Input.isKeyJustPressed(KeyCode.T)) {
            demarrerNiveau(niveau.getNumero() + 1);
        }
    }

    private void updateGontrandEtCamera(double deltaTemps) {
        gontrand.update(deltaTemps);
        gontrand.limiterPosition(camera.getX(), niveau.getLargeur(), MainJavaFx.HEIGHT);

        // La caméra suit Gontrand, puis on le replace par rapport à la nouvelle caméra
        camera.suivre(gontrand.getGauche(), niveau.getLargeur());
        gontrand.limiterPosition(camera.getX(), niveau.getLargeur(), MainJavaFx.HEIGHT);
    }

    // Un tir maximum toutes les 0.5 s
    private void gererTir() {
        if (Input.isKeyPressed(KeyCode.SPACE) && tempsDepuisTir >= DELAI_ENTRE_TIRS) {
            tempsDepuisTir = 0;
            lancerProjectile();
        }
    }

    // Crée le projectile choisi au centre de Gontrand (3 hippocampes, sinon 1 seul)
    private void lancerProjectile() {
        Point2D centre = gontrand.getCentre();

        if (typeProjectile == Projectile.HIPPOCAMPES) {
            for (int i = 0; i < 3; i++) {
                projectiles.add(new Hippocampe(centre));
            }
        } else if (typeProjectile == Projectile.SARDINES) {
            projectiles.add(new Sardines(centre));
        } else {
            projectiles.add(new Etoile(centre));
        }
    }

    // Au contact de Gontrand, le baril s'ouvre et Gontrand change de projectile
    private void updateBaril(double deltaTemps) {
        baril.update(deltaTemps);

        if (!baril.estOuvert() && gontrand.estUneCollision(baril)) {
            baril.ouvrir();
            changerProjectile();
        }
    }

    // Nouveau projectile au hasard, différent de l'actuel
    private void changerProjectile() {
        int nouveau = typeProjectile;
        while (nouveau == typeProjectile) {
            nouveau = (int) (Math.random() * 3);
        }
        typeProjectile = nouveau;
    }

    // Les poissons apparaissent juste à droite de l'écran
    private void updatePoissons(double deltaTemps) {
        double xApparition = camera.getX() + MainJavaFx.WIDTH;
        generateur.update(deltaTemps, niveau, xApparition, poissons);

        for (PoissonEnnemi poisson : poissons) {
            poisson.update(deltaTemps);
        }
    }

    private void updateProjectiles(double deltaTemps) {
        for (Projectile projectile : projectiles) {
            projectile.update(deltaTemps, poissons);
        }
    }

    // Retire les objets inutiles (pour ne pas les garder en mémoire) et gère les vies
    private void verifierCollisions() {
        Collisions.retirerPoissonsTouches(poissons, projectiles);
        Collisions.retirerPoissonsSortis(poissons, camera);
        retirerProjectilesSortis();

        if (!gontrand.estInvincible() && Collisions.toucheUnPoisson(poissons, gontrand)) {
            gontrand.perdreVie();
            if (gontrand.getVies() <= 0) {
                partiePerdue = true;
                tempsFinPartie = 0;
            }
        }
    }

    // Un projectile qui sort de l'écran est retiré du jeu
    private void retirerProjectilesSortis() {
        for (int i = projectiles.size() - 1; i >= 0; i--) {
            if (!camera.estVisible(projectiles.get(i))) {
                projectiles.remove(i);
            }
        }
    }

    // Quand Gontrand touche la droite du niveau, on passe au niveau suivant
    private void verifierFinDeNiveau() {
        if (gontrand.getDroite() >= niveau.getLargeur()) {
            demarrerNiveau(niveau.getNumero() + 1);
        }
    }

    // Recommence un niveau : tout est réinitialisé sauf les vies et le projectile de Gontrand
    private void demarrerNiveau(int numero) {
        niveau = new Niveau(numero);
        decor = new Decor(niveau);
        camera = new Camera();
        baril = new Baril(niveau.getLargeur());
        generateur = new GenerateurPoissons();
        poissons.clear();
        projectiles.clear();
        gontrand.replacerAuDebut();
        tempsDansNiveau = 0;
    }

    // Vrai quand FIN DE PARTIE a été affiché pendant 3 secondes
    public boolean estTerminee() {
        return partiePerdue && tempsFinPartie >= 3;
    }

    public void draw(GraphicsContext context) {
        decor.draw(context, camera);
        baril.draw(context, camera);

        for (PoissonEnnemi poisson : poissons) {
            poisson.draw(context, camera);
        }
        for (Projectile projectile : projectiles) {
            projectile.draw(context, camera);
        }
        gontrand.draw(context, camera);

        BarreDeVie.dessiner(context, gontrand.getVies(), Gontrand.VIES_MAX, getImageProjectile());

        if (tempsDansNiveau < 4) {
            dessinerTexteCentre(context, "NIVEAU " + niveau.getNumero(), Color.WHITE);
        }
        if (debug) {
            dessinerDebug(context);
        }
        if (champVisible) {
            ChampElectrique.dessiner(context, camera, niveau.getLargeur(), poissons, projectiles);
        }
        if (pause) {
            dessinerPause(context);
        }
        if (partiePerdue) {
            dessinerTexteCentre(context, "FIN DE PARTIE", Color.DARKRED);
        }
    }

    private Image getImageProjectile() {
        if (typeProjectile == Projectile.HIPPOCAMPES) {
            return Hippocampe.IMAGE;
        }
        if (typeProjectile == Projectile.SARDINES) {
            return Sardines.IMAGE;
        }
        return Etoile.IMAGE;
    }

    private void dessinerTexteCentre(GraphicsContext context, String texte, Color couleur) {
        context.save();
        context.setFont(Font.font(48));
        context.setFill(couleur);
        context.setTextAlign(TextAlignment.CENTER);
        context.fillText(texte, MainJavaFx.WIDTH / 2, MainJavaFx.HEIGHT / 2);
        context.restore();
    }

    private void dessinerDebug(GraphicsContext context) {
        gontrand.drawDebug(context, camera);
        baril.drawDebug(context, camera);
        for (PoissonEnnemi poisson : poissons) {
            poisson.drawDebug(context, camera);
        }
        for (Projectile projectile : projectiles) {
            projectile.drawDebug(context, camera);
        }
        Debug.dessiner(context, poissons.size(), projectiles.size(), gontrand.getPosition());
    }

    private void dessinerPause(GraphicsContext context) {
        context.setFill(Color.rgb(0, 0, 0, 0.5));
        context.fillRect(0, 0, MainJavaFx.WIDTH, MainJavaFx.HEIGHT);
        dessinerTexteCentre(context, "PAUSE", Color.WHITE);
    }
}