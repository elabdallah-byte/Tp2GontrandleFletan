package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;

import java.util.ArrayList;

public class Collisions {
    private Collisions() {}

    // Retire les poissons qui sont sortis de l'écran par la gauche
    public static void retirerPoissonsSortis(ArrayList<PoissonEnnemi> poissons, Camera camera) {
        for (int i = poissons.size() - 1; i >= 0; i--) {
            PoissonEnnemi poisson = poissons.get(i);
            if (poisson.getDroite() < camera.getX()) {
                poissons.remove(i);
            }
        }
    }

    // Retire les poissons touchés par un projectile (le projectile continue son chemin)
    public static void retirerPoissonsTouches(ArrayList<PoissonEnnemi> poissons,
                                              ArrayList<Projectile> projectiles) {
        for (int i = poissons.size() - 1; i >= 0; i--) {
            PoissonEnnemi poisson = poissons.get(i);
            for (int j = 0; j < projectiles.size(); j++) {
                if (poisson.estUneCollision(projectiles.get(j))) {
                    poissons.remove(i);
                    break; // ce poisson n'existe plus, on passe au suivant
                }
            }
        }
    }

    // Vrai si l'objet touche au moins un poisson
    public static boolean toucheUnPoisson(ArrayList<PoissonEnnemi> poissons, ObjetDuJeu objet) {
        for (int i = 0; i < poissons.size(); i++) {
            if (poissons.get(i).estUneCollision(objet)) {
                return true;
            }
        }
        return false;
    }
}