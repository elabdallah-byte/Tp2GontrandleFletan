package ca.qc.bdeb.exohashmap.tp2gontrandlefletan;
import java.util.ArrayList;

public class Collisions {
    private Collisions() {}


    public static void retirerPoissonsSortis(ArrayList<PoissonEnnemi> poissons, Camera camera) {
        for (int i = poissons.size() - 1; i >= 0; i--) {
            PoissonEnnemi poisson = poissons.get(i);
            if (poisson.getDroite() < camera.getX()) {
                poissons.remove(i);
            }
        }
    }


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

    public static boolean toucheUnPoisson(ArrayList<PoissonEnnemi> poissons, ObjetDuJeu objet) {
        for (int i = 0; i < poissons.size(); i++) {
            if (poissons.get(i).estUneCollision(objet)) {
                return true;
            }
        }
        return false;
    }
}
